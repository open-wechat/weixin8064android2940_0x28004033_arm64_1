package com.tencent.thumbplayer.core.downloadproxy.client;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl;
import com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl;
import com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPreLoadListenerAidl;
import com.tencent.thumbplayer.core.downloadproxy.aidl.TPDownloadParamAidl;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyLogListener;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPOfflineDownloadListener;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPPreLoadListener;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDLProxyInitParam;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadParam;
import com.tencent.thumbplayer.core.downloadproxy.utils.TPDLProxyLog;
import com.tencent.thumbplayer.core.downloadproxy.utils.TPDLProxyUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public class TPDownloadProxyClient implements ITPDownloadProxy {
    private static final String FILE_NAME = "TPDownloadProxyClient";
    private ITPDownloadProxyAidl downloadProxyAidl;

    /* renamed from: com.tencent.thumbplayer.core.downloadproxy.client.TPDownloadProxyClient$1 */
    public class AnonymousClass1 extends ITPPlayListenerAidl.Stub {
        final /* synthetic */ ITPPlayListener val$playListener;

        public AnonymousClass1(ITPPlayListener iTPPlayListener) {
            iTPPlayListener = iTPPlayListener;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public long getAdvRemainTime() {
            return iTPPlayListener.getAdvRemainTime();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public String getContentType(int i16, String str, String str2) {
            return iTPPlayListener.getContentType(i16, str, str2);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public int getCurrentPlayClipNo() {
            return iTPPlayListener.getCurrentPlayClipNo();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public long getCurrentPlayOffset() {
            return iTPPlayListener.getCurrentPlayOffset();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public long getCurrentPosition() {
            return iTPPlayListener.getCurrentPosition();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public String getDataFilePath(int i16, String str, String str2) {
            return iTPPlayListener.getDataFilePath(i16, str, str2);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public long getDataTotalSize(int i16, String str, String str2) {
            return iTPPlayListener.getDataTotalSize(i16, str, str2);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public String getM3U8Content(int i16, String str, String str2) {
            return iTPPlayListener.getM3U8Content(i16, str, str2);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public String getPlayInfo(String str) {
            Object playInfo = iTPPlayListener.getPlayInfo(str);
            if (playInfo == null || playInfo.getClass() != String.class) {
                return null;
            }
            if (playInfo.getClass() == String.class) {
                return (String) playInfo;
            }
            if (playInfo.getClass() == Integer.class) {
                return Integer.toString(((Integer) playInfo).intValue());
            }
            return null;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public long getPlayerBufferLength() {
            return iTPPlayListener.getPlayerBufferLength();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public void onDownloadCdnUrlExpired(Map map) {
            iTPPlayListener.onDownloadCdnUrlExpired(map);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public void onDownloadCdnUrlInfoUpdate(String str, String str2, String str3, String str4) {
            iTPPlayListener.onDownloadCdnUrlInfoUpdate(str, str2, str3, str4);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public void onDownloadCdnUrlUpdate(String str) {
            iTPPlayListener.onDownloadCdnUrlUpdate(str);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public void onDownloadError(int i16, int i17, String str) {
            iTPPlayListener.onDownloadError(i16, i17, str);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public void onDownloadFinish() {
            iTPPlayListener.onDownloadFinish();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public void onDownloadProgressUpdate(int i16, int i17, long j16, long j17, String str) {
            iTPPlayListener.onDownloadProgressUpdate(i16, i17, j16, j17, str);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public void onDownloadProtocolUpdate(String str, String str2) {
            iTPPlayListener.onDownloadProtocolUpdate(str, str2);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public void onDownloadStatusUpdate(int i16) {
            iTPPlayListener.onDownloadStatusUpdate(i16);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public int onPlayCallback(int i16, List list) {
            Object objOnPlayCallback = 0;
            if (list != null && !list.isEmpty()) {
                if (list.size() == 1) {
                    objOnPlayCallback = iTPPlayListener.onPlayCallback(i16, list.get(0), null, null, null);
                } else if (list.size() == 2) {
                    objOnPlayCallback = iTPPlayListener.onPlayCallback(i16, list.get(0), list.get(1), null, null);
                } else if (list.size() == 3) {
                    objOnPlayCallback = iTPPlayListener.onPlayCallback(i16, list.get(0), list.get(1), list.get(2), null);
                }
            }
            if (objOnPlayCallback == null || objOnPlayCallback.getClass() != Integer.class) {
                return -1;
            }
            return ((Integer) objOnPlayCallback).intValue();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public int onReadData(int i16, String str, String str2, long j16, long j17) {
            return iTPPlayListener.onReadData(i16, str, str2, j16, j17);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public int onStartReadData(int i16, String str, String str2, long j16, long j17) {
            return iTPPlayListener.onStartReadData(i16, str, str2, j16, j17);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public int onStopReadData(int i16, String str, String str2, int i17) {
            return iTPPlayListener.onStopReadData(i16, str, str2, i17);
        }
    }

    /* renamed from: com.tencent.thumbplayer.core.downloadproxy.client.TPDownloadProxyClient$2 */
    public class AnonymousClass2 extends ITPPlayListenerAidl.Stub {
        final /* synthetic */ ITPPlayListener val$playListener;

        public AnonymousClass2(ITPPlayListener iTPPlayListener) {
            iTPPlayListener = iTPPlayListener;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public long getAdvRemainTime() {
            return iTPPlayListener.getAdvRemainTime();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public String getContentType(int i16, String str, String str2) {
            return null;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public int getCurrentPlayClipNo() {
            return iTPPlayListener.getCurrentPlayClipNo();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public long getCurrentPlayOffset() {
            return iTPPlayListener.getCurrentPlayOffset();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public long getCurrentPosition() {
            return iTPPlayListener.getCurrentPosition();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public String getDataFilePath(int i16, String str, String str2) {
            return null;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public long getDataTotalSize(int i16, String str, String str2) {
            return 0L;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public String getM3U8Content(int i16, String str, String str2) {
            return null;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public String getPlayInfo(String str) {
            Object playInfo = iTPPlayListener.getPlayInfo(str);
            if (playInfo == null || playInfo.getClass() != String.class) {
                return null;
            }
            if (playInfo.getClass() == String.class) {
                return (String) playInfo;
            }
            if (playInfo.getClass() == Integer.class) {
                return Integer.toString(((Integer) playInfo).intValue());
            }
            return null;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public long getPlayerBufferLength() {
            return iTPPlayListener.getPlayerBufferLength();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public void onDownloadCdnUrlExpired(Map map) {
            iTPPlayListener.onDownloadCdnUrlExpired(map);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public void onDownloadCdnUrlInfoUpdate(String str, String str2, String str3, String str4) {
            iTPPlayListener.onDownloadCdnUrlInfoUpdate(str, str2, str3, str4);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public void onDownloadCdnUrlUpdate(String str) {
            iTPPlayListener.onDownloadCdnUrlUpdate(str);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public void onDownloadError(int i16, int i17, String str) {
            iTPPlayListener.onDownloadError(i16, i17, str);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public void onDownloadFinish() {
            iTPPlayListener.onDownloadFinish();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public void onDownloadProgressUpdate(int i16, int i17, long j16, long j17, String str) {
            iTPPlayListener.onDownloadProgressUpdate(i16, i17, j16, j17, str);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public void onDownloadProtocolUpdate(String str, String str2) {
            iTPPlayListener.onDownloadProtocolUpdate(str, str2);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public void onDownloadStatusUpdate(int i16) {
            iTPPlayListener.onDownloadStatusUpdate(i16);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public int onPlayCallback(int i16, List list) {
            Object objOnPlayCallback = 0;
            if (list != null && !list.isEmpty()) {
                if (list.size() == 1) {
                    objOnPlayCallback = iTPPlayListener.onPlayCallback(i16, list.get(0), null, null, null);
                } else if (list.size() == 2) {
                    objOnPlayCallback = iTPPlayListener.onPlayCallback(i16, list.get(0), list.get(1), null, null);
                } else if (list.size() == 3) {
                    objOnPlayCallback = iTPPlayListener.onPlayCallback(i16, list.get(0), list.get(1), list.get(2), null);
                }
            }
            if (objOnPlayCallback == null || objOnPlayCallback.getClass() != Integer.class) {
                return -1;
            }
            return ((Integer) objOnPlayCallback).intValue();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public int onReadData(int i16, String str, String str2, long j16, long j17) {
            return 0;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public int onStartReadData(int i16, String str, String str2, long j16, long j17) {
            return 0;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
        public int onStopReadData(int i16, String str, String str2, int i17) {
            return 0;
        }
    }

    /* renamed from: com.tencent.thumbplayer.core.downloadproxy.client.TPDownloadProxyClient$3 */
    public class AnonymousClass3 extends ITPPreLoadListenerAidl.Stub {
        final /* synthetic */ ITPPreLoadListener val$itpPreLoadListener;

        public AnonymousClass3(ITPPreLoadListener iTPPreLoadListener) {
            iTPPreLoadListener = iTPPreLoadListener;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPreLoadListenerAidl
        public void onPrepareDownloadProgressUpdate(int i16, int i17, long j16, long j17, String str) {
            iTPPreLoadListener.onPrepareDownloadProgressUpdate(i16, i17, j16, j17, str);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPreLoadListenerAidl
        public void onPrepareError(int i16, int i17, String str) {
            iTPPreLoadListener.onPrepareError(i16, i17, str);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPreLoadListenerAidl
        public void onPrepareOK() {
            iTPPreLoadListener.onPrepareOK();
        }
    }

    /* renamed from: com.tencent.thumbplayer.core.downloadproxy.client.TPDownloadProxyClient$4 */
    public class AnonymousClass4 extends ITPPreLoadListenerAidl.Stub {
        final /* synthetic */ ITPPreLoadListener val$itpPreLoadListener;

        public AnonymousClass4(ITPPreLoadListener iTPPreLoadListener) {
            iTPPreLoadListener = iTPPreLoadListener;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPreLoadListenerAidl
        public void onPrepareDownloadProgressUpdate(int i16, int i17, long j16, long j17, String str) {
            iTPPreLoadListener.onPrepareDownloadProgressUpdate(i16, i17, j16, j17, str);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPreLoadListenerAidl
        public void onPrepareError(int i16, int i17, String str) {
            iTPPreLoadListener.onPrepareError(i16, i17, str);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPreLoadListenerAidl
        public void onPrepareOK() {
            iTPPreLoadListener.onPrepareOK();
        }
    }

    public TPDownloadProxyClient(ITPDownloadProxyAidl iTPDownloadProxyAidl) {
        this.downloadProxyAidl = iTPDownloadProxyAidl;
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public int checkResourceStatus(String str, String str2, int i16) {
        try {
            return this.downloadProxyAidl.checkResourceStatus(str, str2, i16);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "checkResourceStatus failed, error:" + th6.toString());
            return -1;
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public int clearCache(String str, String str2, int i16) {
        try {
            return this.downloadProxyAidl.clearCache(str, str2, i16);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "clearCache failed, error:" + th6.toString());
            return -1;
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public int deinit() {
        return 0;
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public String getClipPlayUrl(int i16, int i17, int i18) {
        try {
            return this.downloadProxyAidl.getClipPlayUrl(i16, i17, i18);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getClipPlayUrl failed, error:" + th6.toString());
            return null;
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public String getNativeInfo(int i16) {
        try {
            return this.downloadProxyAidl.getNativeInfo(i16);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getNativeInfo failed, error:" + th6.toString());
            return null;
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public String getPlayErrorCodeStr(int i16) {
        try {
            return this.downloadProxyAidl.getPlayErrorCodeStr(i16);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getPlayErrorCodeStr failed, error:" + th6.toString());
            return null;
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public String getPlayUrl(int i16, int i17) {
        try {
            return this.downloadProxyAidl.getPlayUrl(i16, i17);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getPlayUrl failed, error:" + th6.toString());
            return null;
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public long getResourceSize(String str, String str2) {
        try {
            return this.downloadProxyAidl.getResourceSize(str, str2);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getResourceSize failed, error:" + th6.toString());
            return -1L;
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public int init(Context context, TPDLProxyInitParam tPDLProxyInitParam) {
        String strSerialize = TPDLProxyUtils.serialize(tPDLProxyInitParam);
        if (TextUtils.isEmpty(strSerialize)) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "param is null");
            return -1;
        }
        try {
            return this.downloadProxyAidl.init(strSerialize);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "init failed, error:" + th6.toString());
            return -2;
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public int pauseDownload(int i16) {
        try {
            return this.downloadProxyAidl.pauseDownload(i16);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "pauseDownload failed, error:" + th6.toString());
            return -1;
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public void pushEvent(int i16) {
        try {
            this.downloadProxyAidl.pushEvent(i16);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "pushEvent failed, error:" + th6.toString());
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public int removeStorageCache(String str) {
        return -1;
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public int resumeDownload(int i16) {
        try {
            return this.downloadProxyAidl.resumeDownload(i16);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "resumeDownload failed, error:" + th6.toString());
            return -1;
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public boolean setClipInfo(int i16, int i17, String str, TPDownloadParam tPDownloadParam) {
        try {
            return this.downloadProxyAidl.setClipInfo(i16, i17, str, new TPDownloadParamAidl(tPDownloadParam.getUrlList(), tPDownloadParam.getDlType(), tPDownloadParam.getExtInfoMap()));
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "setClipInfo failed, error:" + th6.toString());
            return false;
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public void setLogListener(ITPDLProxyLogListener iTPDLProxyLogListener) {
        TPDLProxyLog.setLogListener(10303, iTPDLProxyLogListener);
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public void setMaxStorageSizeMB(long j16) {
        try {
            this.downloadProxyAidl.setMaxStorageSizeMB(j16);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "setMaxStorageSizeMB failed, error:" + th6.toString());
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public void setPlayState(int i16, int i17) {
        try {
            this.downloadProxyAidl.setPlayState(i16, i17);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "setPlayState failed, error:" + th6.toString());
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public void setUserData(String str, Object obj) {
        HashMap map = new HashMap();
        map.put(str, obj);
        try {
            this.downloadProxyAidl.setUserData(map);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "setUserData failed, error:" + th6.toString());
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public int startClipOfflineDownload(String str, int i16, ITPOfflineDownloadListener iTPOfflineDownloadListener) {
        return -1;
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public int startClipPlay(String str, int i16, ITPPlayListener iTPPlayListener) {
        try {
            if (iTPPlayListener == null) {
                return this.downloadProxyAidl.startClipPlay(str, i16, null);
            }
            return this.downloadProxyAidl.startClipPlay(str, i16, new ITPPlayListenerAidl.Stub() { // from class: com.tencent.thumbplayer.core.downloadproxy.client.TPDownloadProxyClient.2
                final /* synthetic */ ITPPlayListener val$playListener;

                public AnonymousClass2(ITPPlayListener iTPPlayListener2) {
                    iTPPlayListener = iTPPlayListener2;
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public long getAdvRemainTime() {
                    return iTPPlayListener.getAdvRemainTime();
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public String getContentType(int i162, String str2, String str22) {
                    return null;
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public int getCurrentPlayClipNo() {
                    return iTPPlayListener.getCurrentPlayClipNo();
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public long getCurrentPlayOffset() {
                    return iTPPlayListener.getCurrentPlayOffset();
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public long getCurrentPosition() {
                    return iTPPlayListener.getCurrentPosition();
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public String getDataFilePath(int i162, String str2, String str22) {
                    return null;
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public long getDataTotalSize(int i162, String str2, String str22) {
                    return 0L;
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public String getM3U8Content(int i162, String str2, String str22) {
                    return null;
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public String getPlayInfo(String str2) {
                    Object playInfo = iTPPlayListener.getPlayInfo(str2);
                    if (playInfo == null || playInfo.getClass() != String.class) {
                        return null;
                    }
                    if (playInfo.getClass() == String.class) {
                        return (String) playInfo;
                    }
                    if (playInfo.getClass() == Integer.class) {
                        return Integer.toString(((Integer) playInfo).intValue());
                    }
                    return null;
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public long getPlayerBufferLength() {
                    return iTPPlayListener.getPlayerBufferLength();
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public void onDownloadCdnUrlExpired(Map map) {
                    iTPPlayListener.onDownloadCdnUrlExpired(map);
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public void onDownloadCdnUrlInfoUpdate(String str2, String str22, String str3, String str4) {
                    iTPPlayListener.onDownloadCdnUrlInfoUpdate(str2, str22, str3, str4);
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public void onDownloadCdnUrlUpdate(String str2) {
                    iTPPlayListener.onDownloadCdnUrlUpdate(str2);
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public void onDownloadError(int i162, int i17, String str2) {
                    iTPPlayListener.onDownloadError(i162, i17, str2);
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public void onDownloadFinish() {
                    iTPPlayListener.onDownloadFinish();
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public void onDownloadProgressUpdate(int i162, int i17, long j16, long j17, String str2) {
                    iTPPlayListener.onDownloadProgressUpdate(i162, i17, j16, j17, str2);
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public void onDownloadProtocolUpdate(String str2, String str22) {
                    iTPPlayListener.onDownloadProtocolUpdate(str2, str22);
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public void onDownloadStatusUpdate(int i162) {
                    iTPPlayListener.onDownloadStatusUpdate(i162);
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public int onPlayCallback(int i162, List list) {
                    Object objOnPlayCallback = 0;
                    if (list != null && !list.isEmpty()) {
                        if (list.size() == 1) {
                            objOnPlayCallback = iTPPlayListener.onPlayCallback(i162, list.get(0), null, null, null);
                        } else if (list.size() == 2) {
                            objOnPlayCallback = iTPPlayListener.onPlayCallback(i162, list.get(0), list.get(1), null, null);
                        } else if (list.size() == 3) {
                            objOnPlayCallback = iTPPlayListener.onPlayCallback(i162, list.get(0), list.get(1), list.get(2), null);
                        }
                    }
                    if (objOnPlayCallback == null || objOnPlayCallback.getClass() != Integer.class) {
                        return -1;
                    }
                    return ((Integer) objOnPlayCallback).intValue();
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public int onReadData(int i162, String str2, String str22, long j16, long j17) {
                    return 0;
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public int onStartReadData(int i162, String str2, String str22, long j16, long j17) {
                    return 0;
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                public int onStopReadData(int i162, String str2, String str22, int i17) {
                    return 0;
                }
            });
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "startClipPlay failed, error:" + th6.toString());
            return -1;
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public int startClipPreload(String str, int i16, ITPPreLoadListener iTPPreLoadListener) {
        try {
            return this.downloadProxyAidl.startClipPreload(str, i16, new ITPPreLoadListenerAidl.Stub() { // from class: com.tencent.thumbplayer.core.downloadproxy.client.TPDownloadProxyClient.4
                final /* synthetic */ ITPPreLoadListener val$itpPreLoadListener;

                public AnonymousClass4(ITPPreLoadListener iTPPreLoadListener2) {
                    iTPPreLoadListener = iTPPreLoadListener2;
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPreLoadListenerAidl
                public void onPrepareDownloadProgressUpdate(int i162, int i17, long j16, long j17, String str2) {
                    iTPPreLoadListener.onPrepareDownloadProgressUpdate(i162, i17, j16, j17, str2);
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPreLoadListenerAidl
                public void onPrepareError(int i162, int i17, String str2) {
                    iTPPreLoadListener.onPrepareError(i162, i17, str2);
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPreLoadListenerAidl
                public void onPrepareOK() {
                    iTPPreLoadListener.onPrepareOK();
                }
            });
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "startClipPreload failed, error:" + th6.toString());
            return -1;
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public int startOfflineDownload(String str, TPDownloadParam tPDownloadParam, ITPOfflineDownloadListener iTPOfflineDownloadListener) {
        return -1;
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public int startPlay(String str, TPDownloadParam tPDownloadParam, ITPPlayListener iTPPlayListener) {
        if (this.downloadProxyAidl != null && tPDownloadParam != null) {
            TPDownloadParamAidl tPDownloadParamAidl = new TPDownloadParamAidl(tPDownloadParam.getUrlList(), tPDownloadParam.getDlType(), tPDownloadParam.getExtInfoMap());
            try {
                if (iTPPlayListener == null) {
                    return this.downloadProxyAidl.startPlay(str, tPDownloadParamAidl, null);
                }
                return this.downloadProxyAidl.startPlay(str, tPDownloadParamAidl, new ITPPlayListenerAidl.Stub() { // from class: com.tencent.thumbplayer.core.downloadproxy.client.TPDownloadProxyClient.1
                    final /* synthetic */ ITPPlayListener val$playListener;

                    public AnonymousClass1(ITPPlayListener iTPPlayListener2) {
                        iTPPlayListener = iTPPlayListener2;
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public long getAdvRemainTime() {
                        return iTPPlayListener.getAdvRemainTime();
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public String getContentType(int i16, String str2, String str22) {
                        return iTPPlayListener.getContentType(i16, str2, str22);
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public int getCurrentPlayClipNo() {
                        return iTPPlayListener.getCurrentPlayClipNo();
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public long getCurrentPlayOffset() {
                        return iTPPlayListener.getCurrentPlayOffset();
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public long getCurrentPosition() {
                        return iTPPlayListener.getCurrentPosition();
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public String getDataFilePath(int i16, String str2, String str22) {
                        return iTPPlayListener.getDataFilePath(i16, str2, str22);
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public long getDataTotalSize(int i16, String str2, String str22) {
                        return iTPPlayListener.getDataTotalSize(i16, str2, str22);
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public String getM3U8Content(int i16, String str2, String str22) {
                        return iTPPlayListener.getM3U8Content(i16, str2, str22);
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public String getPlayInfo(String str2) {
                        Object playInfo = iTPPlayListener.getPlayInfo(str2);
                        if (playInfo == null || playInfo.getClass() != String.class) {
                            return null;
                        }
                        if (playInfo.getClass() == String.class) {
                            return (String) playInfo;
                        }
                        if (playInfo.getClass() == Integer.class) {
                            return Integer.toString(((Integer) playInfo).intValue());
                        }
                        return null;
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public long getPlayerBufferLength() {
                        return iTPPlayListener.getPlayerBufferLength();
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public void onDownloadCdnUrlExpired(Map map) {
                        iTPPlayListener.onDownloadCdnUrlExpired(map);
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public void onDownloadCdnUrlInfoUpdate(String str2, String str22, String str3, String str4) {
                        iTPPlayListener.onDownloadCdnUrlInfoUpdate(str2, str22, str3, str4);
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public void onDownloadCdnUrlUpdate(String str2) {
                        iTPPlayListener.onDownloadCdnUrlUpdate(str2);
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public void onDownloadError(int i16, int i17, String str2) {
                        iTPPlayListener.onDownloadError(i16, i17, str2);
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public void onDownloadFinish() {
                        iTPPlayListener.onDownloadFinish();
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public void onDownloadProgressUpdate(int i16, int i17, long j16, long j17, String str2) {
                        iTPPlayListener.onDownloadProgressUpdate(i16, i17, j16, j17, str2);
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public void onDownloadProtocolUpdate(String str2, String str22) {
                        iTPPlayListener.onDownloadProtocolUpdate(str2, str22);
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public void onDownloadStatusUpdate(int i16) {
                        iTPPlayListener.onDownloadStatusUpdate(i16);
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public int onPlayCallback(int i16, List list) {
                        Object objOnPlayCallback = 0;
                        if (list != null && !list.isEmpty()) {
                            if (list.size() == 1) {
                                objOnPlayCallback = iTPPlayListener.onPlayCallback(i16, list.get(0), null, null, null);
                            } else if (list.size() == 2) {
                                objOnPlayCallback = iTPPlayListener.onPlayCallback(i16, list.get(0), list.get(1), null, null);
                            } else if (list.size() == 3) {
                                objOnPlayCallback = iTPPlayListener.onPlayCallback(i16, list.get(0), list.get(1), list.get(2), null);
                            }
                        }
                        if (objOnPlayCallback == null || objOnPlayCallback.getClass() != Integer.class) {
                            return -1;
                        }
                        return ((Integer) objOnPlayCallback).intValue();
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public int onReadData(int i16, String str2, String str22, long j16, long j17) {
                        return iTPPlayListener.onReadData(i16, str2, str22, j16, j17);
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public int onStartReadData(int i16, String str2, String str22, long j16, long j17) {
                        return iTPPlayListener.onStartReadData(i16, str2, str22, j16, j17);
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl
                    public int onStopReadData(int i16, String str2, String str22, int i17) {
                        return iTPPlayListener.onStopReadData(i16, str2, str22, i17);
                    }
                });
            } catch (Throwable th6) {
                TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "startPlay failed, error:" + th6.toString());
            }
        }
        return -1;
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public int startPreload(String str, TPDownloadParam tPDownloadParam, ITPPreLoadListener iTPPreLoadListener) {
        try {
            return this.downloadProxyAidl.startPreload(str, new TPDownloadParamAidl(tPDownloadParam.getUrlList(), tPDownloadParam.getDlType(), tPDownloadParam.getExtInfoMap()), new ITPPreLoadListenerAidl.Stub() { // from class: com.tencent.thumbplayer.core.downloadproxy.client.TPDownloadProxyClient.3
                final /* synthetic */ ITPPreLoadListener val$itpPreLoadListener;

                public AnonymousClass3(ITPPreLoadListener iTPPreLoadListener2) {
                    iTPPreLoadListener = iTPPreLoadListener2;
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPreLoadListenerAidl
                public void onPrepareDownloadProgressUpdate(int i16, int i17, long j16, long j17, String str2) {
                    iTPPreLoadListener.onPrepareDownloadProgressUpdate(i16, i17, j16, j17, str2);
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPreLoadListenerAidl
                public void onPrepareError(int i16, int i17, String str2) {
                    iTPPreLoadListener.onPrepareError(i16, i17, str2);
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPreLoadListenerAidl
                public void onPrepareOK() {
                    iTPPreLoadListener.onPrepareOK();
                }
            });
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "startPreload failed, error:" + th6.toString());
            return -1;
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public void startTask(int i16) {
        try {
            this.downloadProxyAidl.startTask(i16);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "startTask failed, error:" + th6.toString());
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public void stopOfflineDownload(int i16) {
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public void stopPlay(int i16) {
        try {
            this.downloadProxyAidl.stopPlay(i16);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "stopPlay failed, error:" + th6.toString());
        }
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public void stopPreload(int i16) {
        try {
            this.downloadProxyAidl.stopPreload(i16);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "stopPreload failed, error:" + th6.toString());
        }
    }

    public void updateAidl(ITPDownloadProxyAidl iTPDownloadProxyAidl) {
        this.downloadProxyAidl = iTPDownloadProxyAidl;
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public void updateStoragePath(String str) {
    }

    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy
    public void updateTaskInfo(int i16, String str, Object obj) {
        HashMap map = new HashMap();
        map.put(str, obj);
        try {
            this.downloadProxyAidl.updateTaskInfo(i16, map);
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "updateTaskInfo failed, error:" + th6.toString());
        }
    }
}
