package com.tencent.thumbplayer.core.downloadproxy.apiinner;

import android.net.Network;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyLogListener;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadListener;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPOfflineDownloadListener;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPPreLoadListener;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.core.downloadproxy.jni.TPDownloadProxyNative;
import com.tencent.thumbplayer.core.downloadproxy.utils.TPCGIRequester;
import com.tencent.thumbplayer.core.downloadproxy.utils.TPDLProxyLog;
import com.tencent.thumbplayer.core.downloadproxy.utils.TPDLProxyUtils;
import com.tencent.thumbplayer.core.downloadproxy.utils.TVKThreadUtil;
import java.io.FileDescriptor;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public class TPListenerManager {
    private static final String FILE_NAME = "TPListenerManager";
    private static final int MSG_CONFIG_URL = 2011;
    private static final int MSG_CURRENT_CDN_URL = 5;
    private static final int MSG_CURRENT_CDN_URL_INFO = 6;
    private static final int MSG_DID_RELEASE_MEMORY = 2016;
    private static final int MSG_DOWNLOAD_PROTOCOL = 9;
    private static final int MSG_DOWNLOAD_STATUS = 8;
    private static final int MSG_ERROR = 4;
    private static final int MSG_FINISH = 3;
    private static final int MSG_M3U8_REFRESH = 2017;
    private static final int MSG_MULTI_NETWORK_LOW_SPEED = 2020;
    private static final int MSG_MULTI_NETWORK_STATUS = 2021;
    private static final int MSG_NOTIFY_FLV_PRELOAD_STATUS = 2009;
    private static final int MSG_NOTIFY_HTTP_HEADER = 2006;
    private static final int MSG_NOTIFY_LOSE_PACKAGE_CEHCK = 2004;
    private static final int MSG_NOTIFY_M3U8_CONTENT = 2007;
    private static final int MSG_NOTIFY_PLAYER_SWITCH_DEFINITION = 2003;
    private static final int MSG_NOTIFY_SOCKET_FD = 2008;
    private static final int MSG_PLAY_VIDEO_NOT_FOUND = 101;
    private static final int MSG_PREPARE_FINISH = 50;
    private static final int MSG_PROGRESS = 2;
    private static final int MSG_PROXY_CANCEL_READ_DATA = 202;
    private static final int MSG_PROXY_GET_CONTENT_TYPE = 205;
    private static final int MSG_PROXY_GET_DATA_FILE_PATH = 204;
    private static final int MSG_PROXY_GET_DATA_TOTAL_SIZE = 203;
    private static final int MSG_PROXY_GET_M3U8_CONTENT = 206;
    private static final int MSG_PROXY_READ_DATA = 201;
    private static final int MSG_PROXY_START_READ_DATA = 200;
    private static final int MSG_QUIC_DOWNLOAD_STATUS = 3001;
    private static final int MSG_REPORT_QUIC_QUALITY = 3002;
    private static final int MSG_REPORT_URL = 2010;
    private static final int MSG_TAB_TESTID = 2014;
    private static final int MSG_URL_EXPIRED = 7;
    private static final int MSG_WILL_RELEASE_MEMORY = 2015;
    private static final int MSG_WUJI_CONFIG_URL = 2013;
    private static final String THREAD_NAME = "TVKDL-Listener";
    private ITPDownloadListener mITPDownloadListener;
    private Handler mMsgHandler;
    private HandlerThread mMsgHandlerThread;
    private Network mNetwork;
    private Map<Integer, ITPOfflineDownloadListener> mOfflineDownloadListenerMap;
    private Map<Integer, ITPPlayListener> mPlayListenerMap;
    private Map<Integer, ITPPreLoadListener> mPreLoadListenerMap;
    private Runnable updatePlayerInfo;
    private static final Object PLAY_LISTENER_MAP_MUTEX = new Object();
    private static final Object PRELOAD_LISTENER_MAP_MUTEX = new Object();
    private static final Object OFFLINE_LISTENER_MAP_MUTEX = new Object();

    /* renamed from: com.tencent.thumbplayer.core.downloadproxy.apiinner.TPListenerManager$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Map map;
            synchronized (TPListenerManager.PLAY_LISTENER_MAP_MUTEX) {
                map = TPListenerManager.this.mPlayListenerMap;
            }
            try {
                for (Map.Entry entry : map.entrySet()) {
                    int iIntValue = ((Integer) entry.getKey()).intValue();
                    ITPPlayListener iTPPlayListener = (ITPPlayListener) entry.getValue();
                    int currentPosition = (int) (iTPPlayListener.getCurrentPosition() / 1000);
                    int playerBufferLength = (int) (iTPPlayListener.getPlayerBufferLength() / 1000);
                    int advRemainTime = (int) (iTPPlayListener.getAdvRemainTime() / 1000);
                    TPDownloadProxyNative.getInstance().updateTaskInfo(iIntValue, TPDownloadProxyEnum.TASKINFO_PLAY_OFFSET, String.valueOf(iTPPlayListener.getCurrentPlayOffset()));
                    TPDownloadProxyNative.getInstance().updatePlayerPlayMsg(iIntValue, currentPosition, playerBufferLength, advRemainTime);
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    /* renamed from: com.tencent.thumbplayer.core.downloadproxy.apiinner.TPListenerManager$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ Object val$arg1;
        final /* synthetic */ Object val$arg2;
        final /* synthetic */ Object val$arg3;
        final /* synthetic */ Object val$arg4;
        final /* synthetic */ Object val$arg5;
        final /* synthetic */ int val$message;
        final /* synthetic */ int val$taskId;

        public AnonymousClass2(int i16, int i17, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            i = i16;
            i = i17;
            obj = obj;
            obj = obj2;
            obj = obj3;
            obj = obj4;
            obj = obj5;
        }

        @Override // java.lang.Runnable
        public void run() {
            TPListenerManager.this.dispatchCallbackMessage(i, i, obj, obj, obj, obj, obj);
        }
    }

    /* renamed from: com.tencent.thumbplayer.core.downloadproxy.apiinner.TPListenerManager$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ int val$sendPackageCount;

        public AnonymousClass3(int i16) {
            i = i16;
        }

        @Override // java.lang.Runnable
        public void run() {
            TPDownloadProxyNative.getInstance().setUserData(TPDownloadProxyEnum.USER_LOSS_PACKAGE_INFO, TPDLProxyUtils.losePackageCheck(i));
        }
    }

    public static class SingletonHolder {
        private static final TPListenerManager INSTANCE = new TPListenerManager();

        private SingletonHolder() {
        }
    }

    public /* synthetic */ TPListenerManager(AnonymousClass1 anonymousClass1) {
        this();
    }

    public void dispatchCallbackMessage(int i16, int i17, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        ITPPlayListener playlistener = getPlaylistener(i17);
        if (playlistener != null) {
            dispatchPlayMessage(playlistener, i16, i17, obj, obj2, obj3, obj4, obj5);
            return;
        }
        ITPPreLoadListener preLoadListener = getPreLoadListener(i17);
        if (preLoadListener != null) {
            dispatchPreLoadMessage(preLoadListener, i16, i17, obj, obj2, obj3, obj4, obj5);
            return;
        }
        ITPOfflineDownloadListener offlineDownloadListener = getOfflineDownloadListener(i17);
        if (offlineDownloadListener != null) {
            dispatchOfflineDownloadMessage(offlineDownloadListener, i16, i17, obj, obj2, obj3, obj4, obj5);
            return;
        }
        if (this.mITPDownloadListener != null) {
            if (i16 == 2015) {
                this.mITPDownloadListener.willReleaseMemory(TPDLProxyUtils.byteArrayToString((byte[]) obj));
            } else if (i16 == MSG_DID_RELEASE_MEMORY) {
                this.mITPDownloadListener.didReleaseMemory(TPDLProxyUtils.byteArrayToString((byte[]) obj));
            } else {
                if (i16 != 3002) {
                    return;
                }
                this.mITPDownloadListener.onQuicQualityReportUpdate(TPDLProxyUtils.byteArrayToString((byte[]) obj));
            }
        }
    }

    private void dispatchOfflineDownloadMessage(ITPOfflineDownloadListener iTPOfflineDownloadListener, int i16, int i17, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        if (iTPOfflineDownloadListener == null) {
        }
        switch (i16) {
            case 2:
                iTPOfflineDownloadListener.onDownloadProgressUpdate(TPDLProxyUtils.objectToInt(obj, 0), TPDLProxyUtils.objectToInt(obj2, 0), TPDLProxyUtils.objectToLong(obj3, 0L), TPDLProxyUtils.objectToLong(obj4, 0L), TPDLProxyUtils.byteArrayToString((byte[]) obj5));
                break;
            case 3:
                iTPOfflineDownloadListener.onDownloadFinish();
                break;
            case 4:
                iTPOfflineDownloadListener.onDownloadError(((Integer) obj).intValue(), ((Integer) obj2).intValue(), TPDLProxyUtils.byteArrayToString((byte[]) obj3));
                break;
            case 5:
                iTPOfflineDownloadListener.onDownloadCdnUrlUpdate(TPDLProxyUtils.byteArrayToString((byte[]) obj));
                break;
            case 6:
                iTPOfflineDownloadListener.onDownloadCdnUrlInfoUpdate(TPDLProxyUtils.byteArrayToString((byte[]) obj), TPDLProxyUtils.byteArrayToString((byte[]) obj2), TPDLProxyUtils.byteArrayToString((byte[]) obj3), TPDLProxyUtils.byteArrayToString((byte[]) obj4));
                break;
            case 7:
                String strByteArrayToString = TPDLProxyUtils.byteArrayToString((byte[]) obj);
                long jObjectToLong = TPDLProxyUtils.objectToLong(obj2, 0L);
                HashMap map = new HashMap();
                if (!TextUtils.isEmpty(strByteArrayToString)) {
                    map.put("exttag", strByteArrayToString);
                    map.put("randnum", String.valueOf(jObjectToLong));
                }
                iTPOfflineDownloadListener.onDownloadCdnUrlExpired(map);
                break;
            case 8:
                iTPOfflineDownloadListener.onDownloadStatusUpdate(TPDLProxyUtils.objectToInt(obj, 0));
                break;
            case 9:
                iTPOfflineDownloadListener.onDownloadProtocolUpdate(TPDLProxyUtils.byteArrayToString((byte[]) obj), TPDLProxyUtils.byteArrayToString((byte[]) obj2));
                break;
        }
    }

    private void dispatchPlayMessage(ITPPlayListener iTPPlayListener, int i16, int i17, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        if (iTPPlayListener == null) {
            return;
        }
        if (i16 == 2) {
            iTPPlayListener.onDownloadProgressUpdate(TPDLProxyUtils.objectToInt(obj, 0), TPDLProxyUtils.objectToInt(obj2, 0), TPDLProxyUtils.objectToLong(obj3, 0L), TPDLProxyUtils.objectToLong(obj4, 0L), TPDLProxyUtils.byteArrayToString((byte[]) obj5));
            return;
        }
        if (i16 == 3) {
            iTPPlayListener.onDownloadFinish();
            return;
        }
        if (i16 == 101) {
            String strByteArrayToString = TPDLProxyUtils.byteArrayToString((byte[]) obj);
            long jObjectToLong = TPDLProxyUtils.objectToLong(obj2, 0L);
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(strByteArrayToString)) {
                map.put("exttag", strByteArrayToString);
                map.put("randnum", String.valueOf(jObjectToLong));
            }
            iTPPlayListener.onPlayCallback(1, map, null, null, null);
            return;
        }
        if (i16 == 2009) {
            iTPPlayListener.onPlayCallback(5, Integer.valueOf(TPDLProxyUtils.objectToInt(obj, 0)), obj2 == null ? null : (byte[]) obj2, TPDLProxyUtils.byteArrayToString((byte[]) obj3), Integer.valueOf(TPDLProxyUtils.objectToInt(obj4, 0)));
            return;
        }
        if (i16 == 2014) {
            Object objByteArrayToString = TPDLProxyUtils.byteArrayToString((byte[]) obj);
            String strByteArrayToString2 = TPDLProxyUtils.byteArrayToString((byte[]) obj2);
            iTPPlayListener.onPlayCallback(8, objByteArrayToString, strByteArrayToString2, null, null);
            TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "MSG_TAB_TESTID: " + strByteArrayToString2);
            return;
        }
        if (i16 == MSG_M3U8_REFRESH) {
            iTPPlayListener.onPlayCallback(9, null, null, null, null);
            return;
        }
        if (i16 == 3001) {
            iTPPlayListener.onPlayCallback(6, TPDLProxyUtils.byteArrayToString((byte[]) obj), null, null, null);
            return;
        }
        if (i16 == 2003) {
            iTPPlayListener.onPlayCallback(2, TPDLProxyUtils.byteArrayToString((byte[]) obj), TPDLProxyUtils.byteArrayToString((byte[]) obj2), Integer.valueOf(TPDLProxyUtils.objectToInt(obj3, 0)), null);
            return;
        }
        if (i16 == 2004) {
            TVKThreadUtil.getScheduledExecutorServiceInstance().execute(new Runnable() { // from class: com.tencent.thumbplayer.core.downloadproxy.apiinner.TPListenerManager.3
                final /* synthetic */ int val$sendPackageCount;

                public AnonymousClass3(int i162) {
                    i = i162;
                }

                @Override // java.lang.Runnable
                public void run() {
                    TPDownloadProxyNative.getInstance().setUserData(TPDownloadProxyEnum.USER_LOSS_PACKAGE_INFO, TPDLProxyUtils.losePackageCheck(i));
                }
            });
            return;
        }
        if (i16 == 2006) {
            iTPPlayListener.onPlayCallback(3, TPDLProxyUtils.byteArrayToString((byte[]) obj), null, null, null);
        } else if (i16 == 2007) {
            iTPPlayListener.onPlayCallback(4, TPDLProxyUtils.byteArrayToString((byte[]) obj), null, null, null);
        } else if (i16 == MSG_MULTI_NETWORK_LOW_SPEED) {
            String strByteArrayToString3 = TPDLProxyUtils.byteArrayToString((byte[]) obj);
            iTPPlayListener.onPlayCallback(10, strByteArrayToString3, null, null, null);
            TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "MULTI_NETWORK msg: " + i16 + ", info: " + strByteArrayToString3);
        } else if (i16 != MSG_MULTI_NETWORK_STATUS) {
            switch (i16) {
                case 5:
                    iTPPlayListener.onDownloadCdnUrlUpdate(TPDLProxyUtils.byteArrayToString((byte[]) obj));
                    break;
                case 6:
                    iTPPlayListener.onDownloadCdnUrlInfoUpdate(TPDLProxyUtils.byteArrayToString((byte[]) obj), TPDLProxyUtils.byteArrayToString((byte[]) obj2), TPDLProxyUtils.byteArrayToString((byte[]) obj3), TPDLProxyUtils.byteArrayToString((byte[]) obj4));
                    break;
                case 7:
                    String strByteArrayToString4 = TPDLProxyUtils.byteArrayToString((byte[]) obj);
                    long jObjectToLong2 = TPDLProxyUtils.objectToLong(obj2, 0L);
                    HashMap map2 = new HashMap();
                    if (!TextUtils.isEmpty(strByteArrayToString4)) {
                        map2.put("exttag", strByteArrayToString4);
                        map2.put("randnum", String.valueOf(jObjectToLong2));
                    }
                    iTPPlayListener.onDownloadCdnUrlExpired(map2);
                    break;
                case 8:
                    iTPPlayListener.onDownloadStatusUpdate(TPDLProxyUtils.objectToInt(obj, 0));
                    break;
                case 9:
                    iTPPlayListener.onDownloadProtocolUpdate(TPDLProxyUtils.byteArrayToString((byte[]) obj), TPDLProxyUtils.byteArrayToString((byte[]) obj2));
                    break;
            }
        } else {
            String strByteArrayToString5 = TPDLProxyUtils.byteArrayToString((byte[]) obj);
            iTPPlayListener.onPlayCallback(11, strByteArrayToString5, null, null, null);
            TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "MULTI_NETWORK msg: " + i16 + ", info: " + strByteArrayToString5);
        }
    }

    private void dispatchPreLoadMessage(ITPPreLoadListener iTPPreLoadListener, int i16, int i17, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        if (iTPPreLoadListener == null) {
            return;
        }
        if (i16 == 2) {
            iTPPreLoadListener.onPrepareDownloadProgressUpdate(TPDLProxyUtils.objectToInt(obj, 0), TPDLProxyUtils.objectToInt(obj2, 0), TPDLProxyUtils.objectToLong(obj3, 0L), TPDLProxyUtils.objectToLong(obj4, 0L), TPDLProxyUtils.byteArrayToString((byte[]) obj5));
        } else if (i16 == 4) {
            iTPPreLoadListener.onPrepareError(((Integer) obj).intValue(), ((Integer) obj2).intValue(), TPDLProxyUtils.byteArrayToString((byte[]) obj3));
        } else {
            if (i16 != 50) {
                return;
            }
            iTPPreLoadListener.onPrepareOK();
        }
    }

    public static TPListenerManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public ITPOfflineDownloadListener getOfflineDownloadListener(int i16) {
        ITPOfflineDownloadListener iTPOfflineDownloadListener;
        synchronized (OFFLINE_LISTENER_MAP_MUTEX) {
            iTPOfflineDownloadListener = this.mOfflineDownloadListenerMap.get(Integer.valueOf(i16));
        }
        return iTPOfflineDownloadListener;
    }

    public ITPPlayListener getPlaylistener(int i16) {
        ITPPlayListener iTPPlayListener;
        synchronized (PLAY_LISTENER_MAP_MUTEX) {
            iTPPlayListener = this.mPlayListenerMap.get(Integer.valueOf(i16));
        }
        return iTPPlayListener;
    }

    public ITPPreLoadListener getPreLoadListener(int i16) {
        ITPPreLoadListener iTPPreLoadListener;
        synchronized (PRELOAD_LISTENER_MAP_MUTEX) {
            iTPPreLoadListener = this.mPreLoadListenerMap.get(Integer.valueOf(i16));
        }
        return iTPPreLoadListener;
    }

    public synchronized void handleCallbackMessage(int i16, int i17, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        if (2008 != i16) {
            if (i16 != 2010 && i16 != 2011 && i16 != 2013) {
                this.mMsgHandler.post(new Runnable() { // from class: com.tencent.thumbplayer.core.downloadproxy.apiinner.TPListenerManager.2
                    final /* synthetic */ Object val$arg1;
                    final /* synthetic */ Object val$arg2;
                    final /* synthetic */ Object val$arg3;
                    final /* synthetic */ Object val$arg4;
                    final /* synthetic */ Object val$arg5;
                    final /* synthetic */ int val$message;
                    final /* synthetic */ int val$taskId;

                    public AnonymousClass2(int i162, int i172, Object obj6, Object obj22, Object obj32, Object obj42, Object obj52) {
                        i = i162;
                        i = i172;
                        obj = obj6;
                        obj = obj22;
                        obj = obj32;
                        obj = obj42;
                        obj = obj52;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        TPListenerManager.this.dispatchCallbackMessage(i, i, obj, obj, obj, obj, obj);
                    }
                });
                return;
            } else {
                TPCGIRequester.getInstance().addRequestItem(TPDLProxyUtils.byteArrayToString((byte[]) obj6), i162);
                return;
            }
        }
        if (this.mNetwork == null) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "cellular_network, network is null");
            return;
        }
        String strByteArrayToString = TPDLProxyUtils.byteArrayToString((byte[]) obj6);
        int i18 = Integer.parseInt(strByteArrayToString);
        try {
            FileDescriptor fileDescriptor = new FileDescriptor();
            Field declaredField = FileDescriptor.class.getDeclaredField("descriptor");
            declaredField.setAccessible(true);
            declaredField.setInt(fileDescriptor, i18);
            TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "cellular_network, bind begin, sock fd: " + i18);
            this.mNetwork.bindSocket(fileDescriptor);
            TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "cellular_network, bind socket success, sock fd: " + i18);
        } catch (Throwable th6) {
            TPDownloadProxyNative.getInstance().setUserData(TPDownloadProxyEnum.CELLULAR_NETWORK_INTERFACE_ID, "-1");
            TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "cellular_network, bind socket failed: " + th6.toString());
        }
        TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "cellular_network, sock call back end, sock fd: " + i18 + ", str_sock: " + strByteArrayToString);
    }

    public int handleIntCallbackMessage(int i16, int i17, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        ITPPlayListener playlistener = getPlaylistener(i17);
        if (playlistener == null) {
            return 0;
        }
        if (i16 == 200) {
            return playlistener.onStartReadData(i17, TPDLProxyUtils.byteArrayToString((byte[]) obj), TPDLProxyUtils.byteArrayToString((byte[]) obj4), TPDLProxyUtils.objectToLong(obj2, 0L), TPDLProxyUtils.objectToLong(obj3, -1L));
        }
        if (i16 == 202) {
            return playlistener.onStopReadData(i17, TPDLProxyUtils.byteArrayToString((byte[]) obj), TPDLProxyUtils.byteArrayToString((byte[]) obj3), i17);
        }
        if (i16 == 201) {
            return playlistener.onReadData(i17, TPDLProxyUtils.byteArrayToString((byte[]) obj), TPDLProxyUtils.byteArrayToString((byte[]) obj4), TPDLProxyUtils.objectToLong(obj2, 0L), TPDLProxyUtils.objectToInt(obj3, 0));
        }
        return 0;
    }

    public String handleStringCallbackMessage(int i16, int i17, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        ITPPlayListener playlistener = getPlaylistener(i17);
        if (playlistener != null) {
            if (i16 == 205) {
                return playlistener.getContentType(i17, TPDLProxyUtils.byteArrayToString((byte[]) obj), TPDLProxyUtils.byteArrayToString((byte[]) obj2));
            }
            if (i16 == 203) {
                return String.valueOf(playlistener.getDataTotalSize(i17, TPDLProxyUtils.byteArrayToString((byte[]) obj), TPDLProxyUtils.byteArrayToString((byte[]) obj2)));
            }
            if (i16 == 204) {
                return playlistener.getDataFilePath(i17, TPDLProxyUtils.byteArrayToString((byte[]) obj), TPDLProxyUtils.byteArrayToString((byte[]) obj2));
            }
            if (i16 == 206) {
                return playlistener.getM3U8Content(i17, TPDLProxyUtils.byteArrayToString((byte[]) obj), TPDLProxyUtils.byteArrayToString((byte[]) obj2));
            }
        }
        return "";
    }

    public void initHandler() {
        if (this.mMsgHandlerThread == null) {
            HandlerThread handlerThread = new HandlerThread(THREAD_NAME);
            this.mMsgHandlerThread = handlerThread;
            handlerThread.start();
            Handler handler = new Handler(this.mMsgHandlerThread.getLooper());
            this.mMsgHandler = handler;
            handler.postDelayed(this.updatePlayerInfo, 1000L);
        }
    }

    public void removeAllPlayListener() {
        synchronized (PLAY_LISTENER_MAP_MUTEX) {
            this.mPlayListenerMap.clear();
        }
    }

    public void removeAllPreLoadListener() {
        synchronized (PRELOAD_LISTENER_MAP_MUTEX) {
            this.mPreLoadListenerMap.clear();
        }
    }

    public void removeOfflineDownloadListener(int i16) {
        if (i16 > 0) {
            synchronized (OFFLINE_LISTENER_MAP_MUTEX) {
                this.mOfflineDownloadListenerMap.remove(Integer.valueOf(i16));
            }
        }
    }

    public void removePlayListener(int i16) {
        if (i16 > 0) {
            synchronized (PLAY_LISTENER_MAP_MUTEX) {
                this.mPlayListenerMap.remove(Integer.valueOf(i16));
            }
        }
    }

    public void removePreLoadListener(int i16) {
        if (i16 > 0) {
            synchronized (PRELOAD_LISTENER_MAP_MUTEX) {
                this.mPreLoadListenerMap.remove(Integer.valueOf(i16));
            }
        }
    }

    public void setITPDownloadListener(ITPDownloadListener iTPDownloadListener) {
        this.mITPDownloadListener = iTPDownloadListener;
    }

    public void setNetwork(Network network) {
        TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "cellular_network, set network");
        this.mNetwork = network;
    }

    public void setOfflineDownloadListener(int i16, ITPOfflineDownloadListener iTPOfflineDownloadListener) {
        if (i16 <= 0 || iTPOfflineDownloadListener == null) {
            return;
        }
        synchronized (OFFLINE_LISTENER_MAP_MUTEX) {
            this.mOfflineDownloadListenerMap.put(Integer.valueOf(i16), iTPOfflineDownloadListener);
        }
    }

    public void setPlayListener(int i16, ITPPlayListener iTPPlayListener) {
        if (i16 <= 0 || iTPPlayListener == null) {
            return;
        }
        synchronized (PLAY_LISTENER_MAP_MUTEX) {
            this.mPlayListenerMap.put(Integer.valueOf(i16), iTPPlayListener);
        }
    }

    public void setPreLoadListener(int i16, ITPPreLoadListener iTPPreLoadListener) {
        if (i16 <= 0 || iTPPreLoadListener == null) {
            return;
        }
        synchronized (PRELOAD_LISTENER_MAP_MUTEX) {
            this.mPreLoadListenerMap.put(Integer.valueOf(i16), iTPPreLoadListener);
        }
    }

    private TPListenerManager() {
        this.mNetwork = null;
        this.mITPDownloadListener = null;
        this.mPlayListenerMap = new HashMap();
        this.mPreLoadListenerMap = new HashMap();
        this.mOfflineDownloadListenerMap = new HashMap();
        this.updatePlayerInfo = new Runnable() { // from class: com.tencent.thumbplayer.core.downloadproxy.apiinner.TPListenerManager.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Map map;
                synchronized (TPListenerManager.PLAY_LISTENER_MAP_MUTEX) {
                    map = TPListenerManager.this.mPlayListenerMap;
                }
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        int iIntValue = ((Integer) entry.getKey()).intValue();
                        ITPPlayListener iTPPlayListener = (ITPPlayListener) entry.getValue();
                        int currentPosition = (int) (iTPPlayListener.getCurrentPosition() / 1000);
                        int playerBufferLength = (int) (iTPPlayListener.getPlayerBufferLength() / 1000);
                        int advRemainTime = (int) (iTPPlayListener.getAdvRemainTime() / 1000);
                        TPDownloadProxyNative.getInstance().updateTaskInfo(iIntValue, TPDownloadProxyEnum.TASKINFO_PLAY_OFFSET, String.valueOf(iTPPlayListener.getCurrentPlayOffset()));
                        TPDownloadProxyNative.getInstance().updatePlayerPlayMsg(iIntValue, currentPosition, playerBufferLength, advRemainTime);
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        };
    }
}
