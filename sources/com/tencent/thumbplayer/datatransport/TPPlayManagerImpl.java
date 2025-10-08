package com.tencent.thumbplayer.datatransport;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.eclipsesource.mmv8.Platform;
import com.tencent.thumbplayer.adapter.player.TPUrlDataSource;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.api.TPPlayerMsg;
import com.tencent.thumbplayer.api.TPVideoInfo;
import com.tencent.thumbplayer.api.composition.ITPMediaAsset;
import com.tencent.thumbplayer.api.composition.ITPMediaDRMAsset;
import com.tencent.thumbplayer.api.composition.ITPMediaTrack;
import com.tencent.thumbplayer.api.composition.ITPMediaTrackClip;
import com.tencent.thumbplayer.api.proxy.ITPPlayerProxyListener;
import com.tencent.thumbplayer.api.proxy.TPDownloadParamData;
import com.tencent.thumbplayer.composition.TPMediaComposition;
import com.tencent.thumbplayer.composition.TPMediaCompositionTrackClip;
import com.tencent.thumbplayer.composition.TPMediaDRMAsset;
import com.tencent.thumbplayer.composition.TPMediaUrlAsset;
import com.tencent.thumbplayer.config.TPPlayerConfig;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyLogListener;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadParam;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.datatransport.config.TPProxyConfig;
import com.tencent.thumbplayer.utils.TPCommonUtils;
import com.tencent.thumbplayer.utils.TPFutureResult;
import com.tencent.thumbplayer.utils.TPGlobalEventNofication;
import com.tencent.thumbplayer.utils.TPLogUtil;
import com.tencent.thumbplayer.utils.TPNetworkChangeMonitor;
import com.tencent.thumbplayer.utils.TPReadWriteLock;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes14.dex */
public class TPPlayManagerImpl implements ITPPlayManager, TPNetworkChangeMonitor.OnNetStatusChangeListener, TPGlobalEventNofication.OnGlobalEventChangeListener {
    private static final int API_CALL_TIME_OUT_MS = 500;
    private static final int MSG_DOWN_LOAD_CDN_INFO_UPDATE = 4100;
    private static final int MSG_DOWN_LOAD_CDN_URL_EXPERIED = 4103;
    private static final int MSG_DOWN_LOAD_CDN_URL_UPDATE = 4099;
    private static final int MSG_DOWN_LOAD_ERROR = 4098;
    private static final int MSG_DOWN_LOAD_FINISH = 4097;
    private static final int MSG_DOWN_LOAD_LONG_GET_PLAY_INFO = 4105;
    private static final int MSG_DOWN_LOAD_PLAY_BACK = 4104;
    private static final int MSG_DOWN_LOAD_PROGRESS_UPDARE = 4106;
    private static final int MSG_DOWN_LOAD_PROTOCOL_UPDATE = 4102;
    private static final int MSG_DOWN_LOAD_STATUS_UPDATE = 4101;
    private static final int MSG_DOWN_LOAD_STRING_GET_PLAY_INFO = 4107;
    private static final int MSG_GLOBAL_EVENT = 4196;
    private static final int MSG_INDEX = 4096;
    private static final int MSG_NETWORK_STATUS_EVENT = 4197;
    private static final int MSG_PROXY_CANCEL_READ_DATA = 4109;
    private static final int MSG_PROXY_GET_CONTENT_TYPE = 4112;
    private static final int MSG_PROXY_GET_DATA_FILE_PATH = 4111;
    private static final int MSG_PROXY_GET_DATA_TOTAL_SIZE = 4110;
    private static final int MSG_PROXY_START_READ_DATA = 4108;
    private static final String TAG = "TPThumbPlayer[TPPlayManagerImpl.java]";
    private static final int TYPE_NOT_INIT = -1;
    private final Context mContext;
    private ArrayList<TPDownloadParamData> mDownloadPramList;
    private ITPDownloadProxy mDownloadProxy;
    private String mFileID;
    private EventHandler mHandler;
    private final TPReadWriteLock mHandlerLock;
    private InnerProxyListener mInnerProxyListener;
    private String mOriginUrl;
    private int mPlayID;
    private ITPPlayListener mPlayListener;
    private long mSkipEndTimeMs;
    private long mStartTimeMs;
    private HashMap<String, Integer> mTrackProxyUrlPlayIdMap;
    private TPVideoInfo mVideoInfo;
    private final ReentrantReadWriteLock mDownloadProxyRWLock = new ReentrantReadWriteLock();
    private volatile int mLoadProxyState = 0;
    private volatile int mServiceType = -1;
    private ITPPlayerProxyListener mPlayerProxyListener = null;
    private final Deque<TPDefTaskModel> mPendingDefTaskQueue = new LinkedList();
    private boolean mIsRemuxer = false;
    private boolean mIsActive = true;
    private boolean mEnableSuggestedBitrateCallback = false;
    private boolean mEnableAdaptiveSwitch = false;
    private boolean mEnableMultiNetworkCard = false;
    private long mMaxBitrateBps = 100000000;
    private boolean mIsUseResourceLoader = false;

    public static final class DownloadProxyState {
        private static final int STATE_LOAD_FAILED = 1;
        private static final int STATE_LOAD_RELEASE = 3;
        private static final int STATE_LOAD_SUCCEEDED = 2;
        private static final int STATE_NO_LOADED = 0;

        private DownloadProxyState() {
        }
    }

    public class EventHandler extends Handler {
        public EventHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (TPPlayManagerImpl.this.mPlayListener == null) {
                TPLogUtil.e(TPPlayManagerImpl.TAG, "handleMessage failed, mPlayListener is null and return");
            }
            int i16 = message.what;
            if (i16 == TPPlayManagerImpl.MSG_GLOBAL_EVENT) {
                TPPlayManagerImpl.this.handleGlobalEvent(message.arg1);
                return;
            }
            if (i16 == TPPlayManagerImpl.MSG_NETWORK_STATUS_EVENT) {
                TPPlayManagerImpl.this.handleNetworkStatusEvent(message.arg1);
                return;
            }
            switch (i16) {
                case TPPlayManagerImpl.MSG_DOWN_LOAD_FINISH /* 4097 */:
                    TPPlayManagerImpl.this.mPlayListener.onDownloadFinish();
                    break;
                case TPPlayManagerImpl.MSG_DOWN_LOAD_ERROR /* 4098 */:
                    TPPlayManagerImpl.this.mPlayListener.onDownloadError(message.arg1, message.arg2, (String) message.obj);
                    break;
                case TPPlayManagerImpl.MSG_DOWN_LOAD_CDN_URL_UPDATE /* 4099 */:
                    TPPlayManagerImpl.this.mPlayListener.onDownloadCdnUrlUpdate((String) message.obj);
                    break;
                case TPPlayManagerImpl.MSG_DOWN_LOAD_CDN_INFO_UPDATE /* 4100 */:
                    TPPlayerMsg.TPCDNURLInfo tPCDNURLInfo = (TPPlayerMsg.TPCDNURLInfo) message.obj;
                    TPPlayManagerImpl.this.mPlayListener.onDownloadCdnUrlInfoUpdate(tPCDNURLInfo.url, tPCDNURLInfo.cdnIp, tPCDNURLInfo.uIp, tPCDNURLInfo.errorStr);
                    break;
                case TPPlayManagerImpl.MSG_DOWN_LOAD_STATUS_UPDATE /* 4101 */:
                    TPPlayManagerImpl.this.mPlayListener.onDownloadStatusUpdate(message.arg1);
                    break;
                case TPPlayManagerImpl.MSG_DOWN_LOAD_PROTOCOL_UPDATE /* 4102 */:
                    TPPlayerMsg.TPProtocolInfo tPProtocolInfo = (TPPlayerMsg.TPProtocolInfo) message.obj;
                    TPPlayManagerImpl.this.mPlayListener.onDownloadProtocolUpdate(tPProtocolInfo.protocolName, tPProtocolInfo.protocolVersion);
                    break;
                case TPPlayManagerImpl.MSG_DOWN_LOAD_CDN_URL_EXPERIED /* 4103 */:
                    TPPlayManagerImpl.this.mPlayListener.onDownloadCdnUrlExpired((Map) message.obj);
                    break;
                case TPPlayManagerImpl.MSG_DOWN_LOAD_PLAY_BACK /* 4104 */:
                    TPMessageParams tPMessageParams = (TPMessageParams) message.obj;
                    TPOnPlayCallBackParams tPOnPlayCallBackParams = (TPOnPlayCallBackParams) tPMessageParams.params;
                    tPMessageParams.result.setResult(TPPlayManagerImpl.this.mPlayListener.onPlayCallback(tPOnPlayCallBackParams.messageType, tPOnPlayCallBackParams.ext1, tPOnPlayCallBackParams.ext2, tPOnPlayCallBackParams.ext3, tPOnPlayCallBackParams.ext4));
                    break;
                case TPPlayManagerImpl.MSG_DOWN_LOAD_LONG_GET_PLAY_INFO /* 4105 */:
                    TPMessageParams tPMessageParams2 = (TPMessageParams) message.obj;
                    tPMessageParams2.result.setResult(TPPlayManagerImpl.this.mPlayListener.getPlayInfo(((Long) tPMessageParams2.params).longValue()));
                    break;
                case TPPlayManagerImpl.MSG_DOWN_LOAD_PROGRESS_UPDARE /* 4106 */:
                    TPPlayerMsg.TPDownLoadProgressInfo tPDownLoadProgressInfo = (TPPlayerMsg.TPDownLoadProgressInfo) message.obj;
                    TPPlayManagerImpl.this.mPlayListener.onDownloadProgressUpdate((int) tPDownLoadProgressInfo.playableDurationMS, tPDownLoadProgressInfo.downloadSpeedKBps, tPDownLoadProgressInfo.currentDownloadSize, tPDownLoadProgressInfo.totalFileSize, tPDownLoadProgressInfo.extraInfo);
                    break;
                case TPPlayManagerImpl.MSG_DOWN_LOAD_STRING_GET_PLAY_INFO /* 4107 */:
                    TPMessageParams tPMessageParams3 = (TPMessageParams) message.obj;
                    tPMessageParams3.result.setResult(TPPlayManagerImpl.this.mPlayListener.getPlayInfo((String) tPMessageParams3.params));
                    break;
            }
        }
    }

    public static class TPDefTaskModel {
        long definitionID;
        int proxyTaskID;

        public TPDefTaskModel(long j16, int i16) {
            this.definitionID = j16;
            this.proxyTaskID = i16;
        }
    }

    public static class TPDownloadSeqAndClipIndexMapping {
        int clipIndex;
        int downloadSeq;

        public TPDownloadSeqAndClipIndexMapping(int i16, int i17) {
            this.downloadSeq = i16;
            this.clipIndex = i17;
        }
    }

    public static class TPMessageParams {
        Object params;
        TPFutureResult result;

        private TPMessageParams() {
        }
    }

    public static class TPOnPlayCallBackParams {
        Object ext1;
        Object ext2;
        Object ext3;
        Object ext4;
        int messageType;

        private TPOnPlayCallBackParams() {
        }
    }

    public TPPlayManagerImpl(Context context, Looper looper) {
        this.mContext = context;
        this.mHandler = new EventHandler(looper);
        TPGlobalEventNofication.addEventListener(this);
        TPNetworkChangeMonitor.getInstance().addOnNetStatusChangeListener(this);
        this.mInnerProxyListener = new InnerProxyListener();
        this.mPlayListener = new TPPlayProxyListenerEmptyImpl(TAG);
        this.mTrackProxyUrlPlayIdMap = new HashMap<>();
        this.mDownloadPramList = new ArrayList<>();
        this.mHandlerLock = new TPReadWriteLock();
    }

    private boolean addAudioTrack(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        HashMap map = new HashMap();
        map.put(TPDownloadProxyEnum.DLPARAM_DATA_TRANSFER_MODE, 1);
        return this.mDownloadProxy.setClipInfo(this.mPlayID, 2, str2, new TPDownloadParam(arrayList, 3, map));
    }

    private Map<String, Object> buildTPProxyConfig() {
        HashMap map = new HashMap();
        map.put(TPDownloadProxyEnum.DLPARAM_ADAPTIVE_TYPE, Integer.valueOf((this.mEnableAdaptiveSwitch || this.mEnableSuggestedBitrateCallback) ? 1 : 0));
        map.put(TPDownloadProxyEnum.DLPARAM_MULTI_NETWORK, Integer.valueOf(this.mEnableMultiNetworkCard ? 1 : 0));
        return map;
    }

    private TPDownloadParam convertDownloadParam(String str, TPDownloadParamData tPDownloadParamData, Map<String, String> map, Map<String, Object> map2) {
        return TPProxyUtils.convertProxyDownloadParams(str, tPDownloadParamData, map, map2);
    }

    private List<ITPMediaTrackClip> getAssetClips(ITPMediaAsset iTPMediaAsset) {
        ITPMediaTrack iTPMediaTrack;
        if (iTPMediaAsset instanceof TPMediaComposition) {
            List<ITPMediaTrack> allAVTracks = ((TPMediaComposition) iTPMediaAsset).getAllAVTracks();
            if (TPCommonUtils.isEmpty(allAVTracks) || (iTPMediaTrack = allAVTracks.get(0)) == null || TPCommonUtils.isEmpty(iTPMediaTrack.getAllTrackClips())) {
                return null;
            }
            return iTPMediaTrack.getAllTrackClips();
        }
        if (iTPMediaAsset instanceof ITPMediaTrack) {
            ITPMediaTrack iTPMediaTrack2 = (ITPMediaTrack) iTPMediaAsset;
            if (TPCommonUtils.isEmpty(iTPMediaTrack2.getAllTrackClips())) {
                return null;
            }
            return iTPMediaTrack2.getAllTrackClips();
        }
        if (!(iTPMediaAsset instanceof ITPMediaTrackClip)) {
            return null;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add((ITPMediaTrackClip) iTPMediaAsset);
        return arrayList;
    }

    private TPDownloadParamData getDownloadParamDataWithIndex(ArrayList<TPDownloadParamData> arrayList, int i16) {
        if (TPCommonUtils.isEmpty(arrayList) || i16 >= arrayList.size()) {
            return null;
        }
        return arrayList.get(i16);
    }

    private String getFileId() {
        return this.mFileID;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object getFutureResult(TPFutureResult tPFutureResult) {
        try {
            return tPFutureResult.getResult(500L);
        } catch (Throwable th6) {
            TPLogUtil.e(TAG, "onPlayCallback getResult has exception:" + th6.toString());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleGlobalEvent(int i16) {
        switch (i16) {
            case 100001:
                pushEventByInner(13);
                break;
            case 100002:
                pushEventByInner(14);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleIsActive() {
        try {
            this.mDownloadProxy.setPlayState(this.mPlayID, this.mIsActive ? 101 : 100);
        } catch (Throwable th6) {
            TPLogUtil.e(TAG, th6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleNetworkStatusEvent(int i16) {
        if (i16 == 1) {
            pushEventByInner(1);
            pushEventByInner(10);
        } else if (i16 == 2) {
            pushEventByInner(2);
            pushEventByInner(9);
        } else {
            if (i16 != 3) {
                return;
            }
            pushEventByInner(2);
            pushEventByInner(10);
        }
    }

    private boolean initProxy() {
        if (this.mServiceType == -1) {
            this.mServiceType = TPProxyConfig.getDefaultServiceType();
        }
        ITPProxyManagerAdapter playerProxy = TPProxyGlobalManager.getInstance().getPlayerProxy(this.mServiceType);
        if (playerProxy == null || playerProxy.getDownloadProxy() == null) {
            TPLogUtil.e(TAG, "initProxy failed, serviceType:" + this.mServiceType + ", playProxyManager:" + playerProxy);
            return false;
        }
        ITPDownloadProxy downloadProxy = playerProxy.getDownloadProxy();
        this.mDownloadProxy = downloadProxy;
        downloadProxy.setUserData(TPDownloadProxyEnum.USER_IS_VIP, Boolean.valueOf(TPPlayerConfig.isUserIsVip()));
        if (!TextUtils.isEmpty(TPPlayerConfig.getUserUin())) {
            this.mDownloadProxy.setUserData(TPDownloadProxyEnum.USER_UIN, TPPlayerConfig.getUserUin());
        }
        if (!TextUtils.isEmpty(TPPlayerConfig.getAppVersionName(this.mContext))) {
            this.mDownloadProxy.setUserData(TPDownloadProxyEnum.USER_APP_VERSION, TPPlayerConfig.getAppVersionName(this.mContext));
        }
        if (TPPlayerConfig.getBuildNumber(this.mContext) != -1) {
            this.mDownloadProxy.setUserData(TPDownloadProxyEnum.USER_APP_VERSION_CODE, String.valueOf(TPPlayerConfig.getBuildNumber(this.mContext)));
        }
        this.mDownloadProxy.setUserData(TPDownloadProxyEnum.USER_UPC, TPPlayerConfig.getUserUpc());
        this.mDownloadProxy.setUserData(TPDownloadProxyEnum.USER_UPC_STATE, Integer.valueOf(TPPlayerConfig.getUserUpcState()));
        this.mDownloadProxy.setUserData(TPDownloadProxyEnum.USER_EXTERNAL_NETWORK_IP, TPPlayerConfig.getOutNetIp());
        this.mDownloadProxy.setUserData(TPDownloadProxyEnum.TAB_ABUSERID, TPPlayerConfig.getAbUserId());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void internalMessage(int i16, Object obj) {
        internalMessage(i16, 0, 0, obj, false, false, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isInitDownloadProxyFailed() {
        if (!TPProxyConfig.isProxyEnable()) {
            TPLogUtil.e(TAG, "config set don't use p2p proxy!");
            return true;
        }
        try {
            this.mDownloadProxyRWLock.readLock().lock();
            if (this.mLoadProxyState != 1) {
                if (this.mLoadProxyState != 3) {
                    try {
                        this.mDownloadProxyRWLock.writeLock().lock();
                        if (this.mLoadProxyState == 0) {
                            this.mLoadProxyState = initProxy() ? 2 : 1;
                        }
                        return this.mLoadProxyState == 1;
                    } finally {
                        this.mDownloadProxyRWLock.writeLock().unlock();
                    }
                }
            }
            return true;
        } finally {
            this.mDownloadProxyRWLock.readLock().unlock();
        }
    }

    private String messageToCommand(int i16) {
        switch (i16) {
            case MSG_DOWN_LOAD_FINISH /* 4097 */:
                return "onDownloadFinish";
            case MSG_DOWN_LOAD_ERROR /* 4098 */:
                return "onDownloadError";
            case MSG_DOWN_LOAD_CDN_URL_UPDATE /* 4099 */:
                return "onDownloadCdnUrlUpdate";
            case MSG_DOWN_LOAD_CDN_INFO_UPDATE /* 4100 */:
                return "onDownloadCdnUrlInfoUpdate";
            case MSG_DOWN_LOAD_STATUS_UPDATE /* 4101 */:
                return "onDownloadStatusUpdate";
            case MSG_DOWN_LOAD_PROTOCOL_UPDATE /* 4102 */:
                return "onDownloadProtocolUpdate";
            case MSG_DOWN_LOAD_CDN_URL_EXPERIED /* 4103 */:
                return "onDownloadCdnUrlExpired";
            case MSG_DOWN_LOAD_PLAY_BACK /* 4104 */:
                return "onPlayCallback";
            case MSG_DOWN_LOAD_LONG_GET_PLAY_INFO /* 4105 */:
            case MSG_DOWN_LOAD_STRING_GET_PLAY_INFO /* 4107 */:
                return "getPlayInfo";
            case MSG_DOWN_LOAD_PROGRESS_UPDARE /* 4106 */:
                return "onDownloadProgressUpdate";
            default:
                return Platform.UNKNOWN;
        }
    }

    private void releaseHandler() {
        TPLogUtil.i(TAG, "inner event : release handler");
        this.mHandlerLock.writeLock().lock();
        EventHandler eventHandler = this.mHandler;
        if (eventHandler != null) {
            eventHandler.removeCallbacksAndMessages(null);
            this.mHandler = null;
        }
        this.mHandlerLock.writeLock().unlock();
    }

    private void reset() {
        TPLogUtil.i(TAG, "reset");
        this.mFileID = "";
        this.mOriginUrl = "";
        this.mVideoInfo = null;
        this.mStartTimeMs = 0L;
        this.mSkipEndTimeMs = 0L;
        this.mIsRemuxer = false;
        this.mIsActive = true;
        this.mEnableSuggestedBitrateCallback = false;
        this.mEnableAdaptiveSwitch = false;
        this.mEnableMultiNetworkCard = false;
        if (!TPCommonUtils.isEmpty(this.mDownloadPramList)) {
            this.mDownloadPramList.clear();
        }
        this.mDownloadProxyRWLock.writeLock().lock();
        this.mLoadProxyState = 0;
        this.mServiceType = -1;
        this.mDownloadProxy = null;
        this.mDownloadProxyRWLock.writeLock().unlock();
        this.mMaxBitrateBps = 100000000L;
    }

    private void setPlayUserData() {
        this.mDownloadProxy.setUserData(TPDownloadProxyEnum.DLPARAM_PLAY_START_TIME, Long.valueOf(this.mStartTimeMs));
        this.mDownloadProxy.setUserData(TPDownloadProxyEnum.DLPARAM_PLAY_END_TIME, Long.valueOf(this.mSkipEndTimeMs));
    }

    private int startClipPlay(List<ITPMediaTrackClip> list, String str, ArrayList<TPDownloadParamData> arrayList) {
        if (TPCommonUtils.isEmpty(list)) {
            TPLogUtil.w(TAG, "clipList is empty, return");
            return -1;
        }
        int size = list.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i16 = 1;
        for (int i17 = 0; i17 < size; i17++) {
            ITPMediaTrackClip iTPMediaTrackClip = list.get(i17);
            if ((iTPMediaTrackClip instanceof TPMediaCompositionTrackClip) && TPCommonUtils.isUrl(((TPMediaCompositionTrackClip) iTPMediaTrackClip).getFilePath())) {
                linkedHashMap.put(iTPMediaTrackClip, new TPDownloadSeqAndClipIndexMapping(i16, i17));
                i16++;
            }
        }
        if (TPCommonUtils.isEmpty(linkedHashMap)) {
            TPLogUtil.i(TAG, "all urls is local file url, return");
            return -1;
        }
        int iStartClipPlay = this.mDownloadProxy.startClipPlay(str, linkedHashMap.size(), this.mInnerProxyListener);
        if (iStartClipPlay > 0) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                ITPMediaTrackClip iTPMediaTrackClip2 = (ITPMediaTrackClip) entry.getKey();
                TPDownloadSeqAndClipIndexMapping tPDownloadSeqAndClipIndexMapping = (TPDownloadSeqAndClipIndexMapping) entry.getValue();
                if (iTPMediaTrackClip2 instanceof TPMediaCompositionTrackClip) {
                    TPMediaCompositionTrackClip tPMediaCompositionTrackClip = (TPMediaCompositionTrackClip) iTPMediaTrackClip2;
                    TPDownloadParamData downloadParamDataWithIndex = getDownloadParamDataWithIndex(arrayList, tPDownloadSeqAndClipIndexMapping.clipIndex);
                    if (downloadParamDataWithIndex == null) {
                        TPLogUtil.e(TAG, "fatal err, paramData is null.");
                        return -1;
                    }
                    TPLogUtil.e(TAG, "multi trackClipIndex:" + tPDownloadSeqAndClipIndexMapping.clipIndex + ", download seq:" + tPDownloadSeqAndClipIndexMapping.downloadSeq + ", clip.url:" + tPMediaCompositionTrackClip.getUrl() + ", clip.getFilePath:" + tPMediaCompositionTrackClip.getFilePath() + ", paramData.savePath:" + downloadParamDataWithIndex.getSavePath() + ", paramData.DownloadFileID:" + downloadParamDataWithIndex.getDownloadFileID());
                    if (this.mDownloadProxy.setClipInfo(iStartClipPlay, tPDownloadSeqAndClipIndexMapping.downloadSeq, downloadParamDataWithIndex.getDownloadFileID(), convertDownloadParam(tPMediaCompositionTrackClip.getFilePath(), downloadParamDataWithIndex, tPMediaCompositionTrackClip.getHttpHeader(), buildTPProxyConfig()))) {
                        tPMediaCompositionTrackClip.setFilePath(this.mDownloadProxy.getClipPlayUrl(iStartClipPlay, tPDownloadSeqAndClipIndexMapping.downloadSeq, 1));
                    }
                }
            }
        } else {
            TPLogUtil.e(TAG, "p2p proxy start clip play failed, cause : playId < 0");
        }
        return iStartClipPlay;
    }

    private ITPMediaAsset startDownloadPlayByClipAsset(ITPMediaAsset iTPMediaAsset) {
        List<ITPMediaTrackClip> assetClips = getAssetClips(iTPMediaAsset);
        if (!TPCommonUtils.isEmpty(assetClips)) {
            this.mPlayID = startClipPlay(assetClips, getFileId(), this.mDownloadPramList);
            handleIsActive();
            updateProxyTaskInfo();
        }
        return iTPMediaAsset;
    }

    private ITPMediaAsset startDownloadPlayByDRMAsset(TPMediaDRMAsset tPMediaDRMAsset) {
        tPMediaDRMAsset.setDrmPlayUrl(startDownloadPlay(tPMediaDRMAsset.getDrmPlayUrl(), tPMediaDRMAsset.getHttpHeader()).getSelfPlayerUrl());
        return tPMediaDRMAsset;
    }

    private ITPMediaAsset startDownloadPlayByUrlAsset(TPMediaUrlAsset tPMediaUrlAsset) {
        tPMediaUrlAsset.setStreamUrl(startDownloadPlay(tPMediaUrlAsset.getStreamUrl(), tPMediaUrlAsset.getHttpHeader()).getSelfPlayerUrl());
        return tPMediaUrlAsset;
    }

    private ITPMediaAsset startSwitchDefTaskByClipAsset(ITPMediaAsset iTPMediaAsset, long j16, TPVideoInfo tPVideoInfo) {
        List<ITPMediaTrackClip> assetClips = getAssetClips(iTPMediaAsset);
        if (!TPCommonUtils.isEmpty(assetClips) && tPVideoInfo != null) {
            int iStartClipPlay = startClipPlay(assetClips, tPVideoInfo.getProxyFileID(), tPVideoInfo.getDownloadPraramList());
            if (iStartClipPlay > 0) {
                this.mPendingDefTaskQueue.offer(new TPDefTaskModel(j16, iStartClipPlay));
                TPLogUtil.i(TAG, "p2p proxy switch def sucess, defId:" + j16 + ",playId:" + iStartClipPlay);
                return iTPMediaAsset;
            }
            TPLogUtil.e(TAG, "p2p proxy switch clip def failed, cause : playId < 0");
        }
        return iTPMediaAsset;
    }

    private ITPMediaAsset startSwitchDefTaskByDRMAsset(ITPMediaDRMAsset iTPMediaDRMAsset, long j16, TPVideoInfo tPVideoInfo) {
        iTPMediaDRMAsset.setDrmPlayUrl(startSwitchDefTask(j16, iTPMediaDRMAsset.getDrmPlayUrl(), (tPVideoInfo.getDownloadPraramList() == null || tPVideoInfo.getDownloadPraramList().size() <= 0) ? null : tPVideoInfo.getDownloadPraramList().get(0), iTPMediaDRMAsset.getHttpHeader()).getSelfPlayerUrl());
        return iTPMediaDRMAsset;
    }

    private ITPMediaAsset startSwitchDefTaskByUrlAsset(TPMediaUrlAsset tPMediaUrlAsset, long j16, TPVideoInfo tPVideoInfo) {
        tPMediaUrlAsset.setStreamUrl(startSwitchDefTask(j16, tPMediaUrlAsset.getStreamUrl(), tPVideoInfo, tPMediaUrlAsset.getHttpHeader()).getSelfPlayerUrl());
        return tPMediaUrlAsset;
    }

    private void updateProxyTaskInfo() {
        int i16 = this.mPlayID;
        if (i16 > 0) {
            this.mDownloadProxy.updateTaskInfo(i16, TPDownloadProxyEnum.TASKINFO_ADAPTIVE_DYNAMIC_SWITCH, Integer.valueOf((this.mEnableSuggestedBitrateCallback || this.mEnableAdaptiveSwitch) ? 1 : 0));
            this.mDownloadProxy.updateTaskInfo(this.mPlayID, TPDownloadProxyEnum.TASKINFO_MAX_BITRATE, Long.valueOf(this.mMaxBitrateBps));
            this.mDownloadProxy.updateTaskInfo(this.mPlayID, TPDownloadProxyEnum.DLPARAM_MULTI_NETWORK, Integer.valueOf(this.mEnableMultiNetworkCard ? 1 : 0));
        }
    }

    private void updateVideoInfo(TPVideoInfo tPVideoInfo) {
        if (isInitDownloadProxyFailed()) {
            return;
        }
        this.mVideoInfo = tPVideoInfo;
        if (tPVideoInfo == null || tPVideoInfo.getDownloadPraramList() == null) {
            TPLogUtil.w(TAG, "video or downloadParamList is null, return");
            return;
        }
        if (this.mPlayID <= 0) {
            TPLogUtil.w(TAG, "p2p proxy not start, return");
            return;
        }
        ArrayList<TPDownloadParamData> downloadPraramList = tPVideoInfo.getDownloadPraramList();
        for (int i16 = 0; i16 < downloadPraramList.size(); i16++) {
            TPDownloadParamData tPDownloadParamData = downloadPraramList.get(i16);
            if (!this.mDownloadProxy.setClipInfo(this.mPlayID, tPDownloadParamData.getClipNo(), tPDownloadParamData.getDownloadFileID(), convertDownloadParam(tPDownloadParamData.getUrl(), tPDownloadParamData, null, buildTPProxyConfig()))) {
                TPLogUtil.w(TAG, "setClipInfo failed, playID:" + this.mPlayID + ", clipNo:" + tPDownloadParamData.getClipNo() + ", downloadFileID:" + tPDownloadParamData.getDownloadFileID());
            }
        }
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public String getPlayErrorCodeStr() {
        if (isInitDownloadProxyFailed()) {
            return null;
        }
        try {
            return this.mDownloadProxy.getPlayErrorCodeStr(this.mPlayID);
        } catch (Throwable th6) {
            TPLogUtil.e(TAG, th6);
            return null;
        }
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public ITPPlayerProxyListener getTPPlayerProxyListener() {
        return this.mPlayerProxyListener;
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public boolean hasWaitDefTask() {
        if (isInitDownloadProxyFailed()) {
            return false;
        }
        return !this.mPendingDefTaskQueue.isEmpty();
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public boolean isEnable() {
        return !isInitDownloadProxyFailed();
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public boolean isUseResourceLoader() {
        return this.mIsUseResourceLoader;
    }

    @Override // com.tencent.thumbplayer.utils.TPGlobalEventNofication.OnGlobalEventChangeListener
    public void onEvent(int i16, int i17, int i18, Object obj) {
        TPLogUtil.i(TAG, "onEvent eventId: " + i16 + ", arg1: " + i17 + ", arg2: " + i18 + ", object" + obj);
        internalMessage(MSG_GLOBAL_EVENT, i16, 0, null, false, false, 0L);
    }

    @Override // com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.OnNetStatusChangeListener
    public void onStatusChanged(int i16, int i17, int i18, int i19) {
        TPLogUtil.d(TAG, "onNetworkStatusChanged oldNetStatus: " + i16 + ", netStatus: " + i17);
        internalMessage(MSG_NETWORK_STATUS_EVENT, i17, 0, null, false, false, 0L);
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public void pauseDownload() {
        if (isInitDownloadProxyFailed()) {
            return;
        }
        pauseDownload(this.mPlayID);
        if (!TPCommonUtils.isEmpty(this.mPendingDefTaskQueue)) {
            for (TPDefTaskModel tPDefTaskModel : this.mPendingDefTaskQueue) {
                if (tPDefTaskModel != null) {
                    pauseDownload(tPDefTaskModel.proxyTaskID);
                }
            }
        }
        if (TPCommonUtils.isEmpty(this.mTrackProxyUrlPlayIdMap)) {
            return;
        }
        Iterator<Integer> it = this.mTrackProxyUrlPlayIdMap.values().iterator();
        while (it.hasNext()) {
            pauseDownload(it.next().intValue());
        }
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public void playerSwitchDefComplete(long j16) {
        if (isInitDownloadProxyFailed()) {
            return;
        }
        try {
            if (TPCommonUtils.isEmpty(this.mPendingDefTaskQueue)) {
                return;
            }
            TPDefTaskModel tPDefTaskModelPeek = this.mPendingDefTaskQueue.peek();
            while (tPDefTaskModelPeek != null && tPDefTaskModelPeek.definitionID != j16) {
                TPLogUtil.i(TAG, "stop proxy definitionID:" + tPDefTaskModelPeek.definitionID + ", taskID:" + tPDefTaskModelPeek.proxyTaskID);
                stopDownload(tPDefTaskModelPeek.proxyTaskID);
                this.mPendingDefTaskQueue.removeFirst();
                tPDefTaskModelPeek = this.mPendingDefTaskQueue.peek();
            }
            if (tPDefTaskModelPeek != null) {
                TPLogUtil.i(TAG, "stop proxy task id:" + tPDefTaskModelPeek.proxyTaskID);
                stopDownload(this.mPlayID);
                this.mPlayID = tPDefTaskModelPeek.proxyTaskID;
                handleIsActive();
                updateProxyTaskInfo();
                this.mPendingDefTaskQueue.remove(tPDefTaskModelPeek);
            }
        } catch (Exception e16) {
            TPLogUtil.e(TAG, e16, "playerSwitchDefComplete exception");
        }
    }

    @Override // com.tencent.thumbplayer.api.proxy.ITPPlayerProxy
    public void pushEvent(final int i16) {
        this.mHandlerLock.readLock().lock();
        EventHandler eventHandler = this.mHandler;
        if (eventHandler != null) {
            eventHandler.post(new Runnable() { // from class: com.tencent.thumbplayer.datatransport.TPPlayManagerImpl.2
                @Override // java.lang.Runnable
                public void run() {
                    if (TPPlayManagerImpl.this.isInitDownloadProxyFailed()) {
                        return;
                    }
                    try {
                        TPPlayManagerImpl.this.pushEventByInner(TPProxyEnumUtils.eventID2Inner(i16));
                    } catch (IllegalArgumentException e16) {
                        TPLogUtil.e(TPPlayManagerImpl.TAG, e16);
                    }
                }
            });
            this.mHandlerLock.readLock().unlock();
        } else {
            TPLogUtil.e(TAG, "pushEvent event=" + i16 + " already release");
        }
    }

    public void pushEventByInner(int i16) {
        if (isInitDownloadProxyFailed()) {
            return;
        }
        try {
            this.mDownloadProxy.pushEvent(i16);
        } catch (Throwable th6) {
            TPLogUtil.e(TAG, th6, "p2p proxy pushEvent failed, event:" + i16);
        }
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public void release() {
        stopDownload();
        TPNetworkChangeMonitor.getInstance().removeOnNetStatusChangeListener(this);
        TPGlobalEventNofication.removeEventListener(this);
        releaseHandler();
        this.mPlayerProxyListener = null;
        this.mPlayListener = new TPPlayProxyListenerEmptyImpl(TAG);
        this.mInnerProxyListener = null;
        this.mDownloadProxyRWLock.writeLock().lock();
        this.mLoadProxyState = 3;
        this.mServiceType = -1;
        this.mDownloadProxy = null;
        this.mDownloadProxyRWLock.writeLock().unlock();
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public void resumeDownload() {
        if (isInitDownloadProxyFailed()) {
            return;
        }
        resumeDownload(this.mPlayID);
        if (!TPCommonUtils.isEmpty(this.mPendingDefTaskQueue)) {
            for (TPDefTaskModel tPDefTaskModel : this.mPendingDefTaskQueue) {
                if (tPDefTaskModel != null) {
                    resumeDownload(tPDefTaskModel.proxyTaskID);
                }
            }
        }
        if (TPCommonUtils.isEmpty(this.mTrackProxyUrlPlayIdMap)) {
            return;
        }
        Iterator<Integer> it = this.mTrackProxyUrlPlayIdMap.values().iterator();
        while (it.hasNext()) {
            resumeDownload(it.next().intValue());
        }
    }

    @Override // com.tencent.thumbplayer.api.proxy.ITPPlayerProxy
    public void setIsActive(boolean z16) {
        this.mHandlerLock.readLock().lock();
        if (this.mHandler == null) {
            TPLogUtil.e(TAG, "setIsActive isActive=" + z16);
        } else {
            TPLogUtil.d(TAG, "setIsActive: " + z16);
            this.mIsActive = z16;
            this.mHandler.post(new Runnable() { // from class: com.tencent.thumbplayer.datatransport.TPPlayManagerImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    if (TPPlayManagerImpl.this.isInitDownloadProxyFailed()) {
                        return;
                    }
                    TPPlayManagerImpl.this.handleIsActive();
                }
            });
            this.mHandlerLock.readLock().unlock();
        }
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public void setIsUseResourceLoader(boolean z16) {
        this.mIsUseResourceLoader = z16;
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public void setLogListener(ITPDLProxyLogListener iTPDLProxyLogListener) {
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public void setPlayListener(ITPPlayListener iTPPlayListener) {
        if (iTPPlayListener == null) {
            this.mPlayListener = new TPPlayProxyListenerEmptyImpl(TAG);
        } else {
            this.mPlayListener = iTPPlayListener;
        }
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public void setPlaySpeedRatio(float f16) {
        if (isInitDownloadProxyFailed()) {
            return;
        }
        if (f16 <= 0.0f) {
            TPLogUtil.e(TAG, "set play speed ratio, value invalid:" + f16);
        } else {
            TPLogUtil.i(TAG, "set play speed value to proxy:" + f16);
            this.mDownloadProxy.updateTaskInfo(this.mPlayID, TPDownloadProxyEnum.TASKINFO_SPEED_RATIO, Float.valueOf(f16));
        }
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public void setPlayerOptionalParam(TPOptionalParam tPOptionalParam) {
        if (isInitDownloadProxyFailed() || tPOptionalParam == null) {
            return;
        }
        if (tPOptionalParam.getKey() == 100) {
            this.mStartTimeMs = tPOptionalParam.getParamLong().value;
            return;
        }
        if (tPOptionalParam.getKey() == 500) {
            long j16 = tPOptionalParam.getParamLong().value;
            this.mSkipEndTimeMs = j16;
            if (this.mPlayID > 0) {
                this.mDownloadProxy.setUserData(TPDownloadProxyEnum.DLPARAM_PLAY_END_TIME, Long.valueOf(j16));
                return;
            }
            return;
        }
        if (tPOptionalParam.getKey() == 503) {
            this.mMaxBitrateBps = tPOptionalParam.getParamLong().param1;
            updateProxyTaskInfo();
            return;
        }
        if (tPOptionalParam.getKey() == 508) {
            this.mEnableSuggestedBitrateCallback = tPOptionalParam.getParamBoolean().value;
            updateProxyTaskInfo();
        } else if (tPOptionalParam.getKey() == 504) {
            this.mEnableAdaptiveSwitch = tPOptionalParam.getParamLong().value != 0;
            updateProxyTaskInfo();
        } else if (tPOptionalParam.getKey() == 509) {
            this.mEnableMultiNetworkCard = tPOptionalParam.getParamBoolean().value;
            updateProxyTaskInfo();
        }
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public void setProxyPlayState(int i16) {
        TPLogUtil.d(TAG, "setProxyPlayState: " + i16);
        if (isInitDownloadProxyFailed()) {
            return;
        }
        try {
            this.mDownloadProxy.setPlayState(this.mPlayID, i16);
            if ((i16 == 5 || i16 == 0) && !TPCommonUtils.isEmpty(this.mPendingDefTaskQueue)) {
                for (TPDefTaskModel tPDefTaskModel : this.mPendingDefTaskQueue) {
                    if (tPDefTaskModel != null) {
                        TPLogUtil.i(TAG, "setProxyPlayState definitionID:" + tPDefTaskModel.definitionID + ", taskID:" + tPDefTaskModel.proxyTaskID + ", state:" + i16);
                        this.mDownloadProxy.setPlayState(tPDefTaskModel.proxyTaskID, i16);
                    }
                }
            }
        } catch (Throwable th6) {
            TPLogUtil.e(TAG, th6);
        }
    }

    @Override // com.tencent.thumbplayer.api.proxy.ITPPlayerProxy
    public void setProxyServiceType(int i16) {
        this.mServiceType = i16;
    }

    @Override // com.tencent.thumbplayer.api.proxy.ITPPlayerProxy
    public void setTPPlayerProxyListener(ITPPlayerProxyListener iTPPlayerProxyListener) {
        this.mPlayerProxyListener = iTPPlayerProxyListener;
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public void setVideoInfo(TPVideoInfo tPVideoInfo) {
        if (tPVideoInfo == null) {
            TPLogUtil.e(TAG, "setVideoInfo, param is null ");
            return;
        }
        if (this.mVideoInfo != null) {
            updateVideoInfo(tPVideoInfo);
        }
        this.mVideoInfo = tPVideoInfo;
        TPLogUtil.i(TAG, "setVideoInfo, enter");
        this.mFileID = tPVideoInfo.getProxyFileID();
        if (!TPCommonUtils.isEmpty(this.mDownloadPramList)) {
            this.mDownloadPramList.clear();
        }
        if (tPVideoInfo.getDownloadPraramList() == null || tPVideoInfo.getDownloadPraramList().size() <= 0) {
            return;
        }
        this.mDownloadPramList.addAll(tPVideoInfo.getDownloadPraramList());
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public String startDownLoadTrackUrl(int i16, String str, TPDownloadParamData tPDownloadParamData) {
        String md52;
        TPDownloadParam tPDownloadParamConvertProxyDownloadParams;
        if (TextUtils.isEmpty(str)) {
            TPLogUtil.w(TAG, "return coz url is empty");
            return str;
        }
        if (!TPCommonUtils.isUrl(str)) {
            TPLogUtil.w(TAG, "return coz url is locol url, not need use proxy");
            return str;
        }
        if (isInitDownloadProxyFailed()) {
            TPLogUtil.w(TAG, "return coz download proxy init failed");
            return str;
        }
        int i17 = 2;
        int i18 = 1;
        try {
            if (tPDownloadParamData != null) {
                tPDownloadParamConvertProxyDownloadParams = TPProxyUtils.convertProxyDownloadParams(str, tPDownloadParamData, null, null);
                if (tPDownloadParamData.getTaskType() != 1) {
                    i17 = 1;
                }
                md52 = tPDownloadParamData.getDownloadFileID();
                if (TextUtils.isEmpty(md52)) {
                    md52 = TPCommonUtils.getMd5(str);
                }
                i18 = i17;
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                TPDownloadParam tPDownloadParam = new TPDownloadParam(arrayList, i16 == 2 ? 3 : 0, null);
                md52 = TPCommonUtils.getMd5(str);
                tPDownloadParamConvertProxyDownloadParams = tPDownloadParam;
            }
            int iStartPlay = this.mDownloadProxy.startPlay(md52, tPDownloadParamConvertProxyDownloadParams, this.mInnerProxyListener);
            if (iStartPlay <= 0) {
                TPLogUtil.e(TAG, "p2p proxy start play failed, cause : playId <= 0");
                return str;
            }
            TPLogUtil.i(TAG, "p2p proxy start play, url type" + i18);
            String playUrl = this.mDownloadProxy.getPlayUrl(iStartPlay, i18);
            this.mTrackProxyUrlPlayIdMap.put(playUrl, Integer.valueOf(iStartPlay));
            return playUrl;
        } catch (Throwable th6) {
            TPLogUtil.e(TAG, "p2p proxy start play failed:" + th6);
            return str;
        }
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public TPUrlDataSource startDownloadPlay(String str, Map<String, String> map) {
        TPUrlDataSource tPUrlDataSource = new TPUrlDataSource(str);
        if (!TPCommonUtils.isUrl(str) || isInitDownloadProxyFailed()) {
            return tPUrlDataSource;
        }
        setPlayUserData();
        this.mOriginUrl = str;
        TPDownloadParamData downloadParamDataWithIndex = getDownloadParamDataWithIndex(this.mDownloadPramList, 0);
        if (this.mIsUseResourceLoader && downloadParamDataWithIndex != null && downloadParamDataWithIndex.getDlType() == 1) {
            downloadParamDataWithIndex = new TPDownloadParamData(11);
        }
        TPDownloadParam tPDownloadParamConvertDownloadParam = downloadParamDataWithIndex != null ? convertDownloadParam(str, downloadParamDataWithIndex, map, buildTPProxyConfig()) : null;
        try {
            StringBuilder sb6 = new StringBuilder("single url:");
            sb6.append(str);
            sb6.append(", paramData.savePath:");
            sb6.append(downloadParamDataWithIndex != null ? downloadParamDataWithIndex.getSavePath() : "null");
            sb6.append(", paramData.DownloadFileID:");
            sb6.append(downloadParamDataWithIndex != null ? downloadParamDataWithIndex.getDownloadFileID() : "null");
            TPLogUtil.i(TAG, sb6.toString());
            int iStartPlay = this.mDownloadProxy.startPlay(getFileId(), tPDownloadParamConvertDownloadParam, this.mInnerProxyListener);
            if (iStartPlay > 0) {
                String playUrl = this.mDownloadProxy.getPlayUrl(iStartPlay, 0);
                if (TextUtils.isEmpty(playUrl)) {
                    playUrl = str;
                }
                TPLogUtil.i(TAG, "startDownloadPlay, playId:" + iStartPlay);
                tPUrlDataSource.setSelfPlayerUrl(playUrl);
                String playUrl2 = this.mDownloadProxy.getPlayUrl(iStartPlay, 1);
                if (!TextUtils.isEmpty(playUrl2)) {
                    str = playUrl2;
                }
                tPUrlDataSource.setSystemPlayerUrl(str);
                this.mPlayID = iStartPlay;
                handleIsActive();
                updateProxyTaskInfo();
            } else {
                TPLogUtil.e(TAG, "p2p proxy start play failed, cause : playId <= 0");
            }
        } catch (Throwable th6) {
            TPLogUtil.e(TAG, th6, "p2p proxy start play failed");
        }
        return tPUrlDataSource;
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public ITPMediaAsset startDownloadPlayByAsset(ITPMediaAsset iTPMediaAsset) {
        if (isInitDownloadProxyFailed()) {
            return iTPMediaAsset;
        }
        setPlayUserData();
        return iTPMediaAsset instanceof TPMediaDRMAsset ? startDownloadPlayByDRMAsset((TPMediaDRMAsset) iTPMediaAsset) : iTPMediaAsset instanceof TPMediaUrlAsset ? startDownloadPlayByUrlAsset((TPMediaUrlAsset) iTPMediaAsset) : startDownloadPlayByClipAsset(iTPMediaAsset);
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public void startRemuxer(String str, String str2) {
        if (!TPCommonUtils.isUrl(str) || TextUtils.isEmpty(str2)) {
            TPLogUtil.e(TAG, "startRemuxer, audioTrackUrl:" + str + ", keyId:" + str2);
            return;
        }
        if (isInitDownloadProxyFailed()) {
            TPLogUtil.e(TAG, "startRemuxer, download proxy init failed.");
            return;
        }
        if (this.mIsRemuxer) {
            int i16 = this.mPlayID;
            if (i16 > 0) {
                stopDownload(i16);
            }
            this.mPlayID = 0;
            startDownloadPlay(this.mOriginUrl, null);
            if (!addAudioTrack(str, str2)) {
                TPLogUtil.e(TAG, "startRemuxer, addAudioTrack err.");
                return;
            }
        } else if (!addAudioTrack(str, str2)) {
            TPLogUtil.e(TAG, "startRemuxer, addAudioTrack err.");
            return;
        }
        this.mIsRemuxer = true;
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public TPUrlDataSource startSwitchDefTask(long j16, String str, TPVideoInfo tPVideoInfo, Map<String, String> map) {
        if (tPVideoInfo == null) {
            return new TPUrlDataSource(str);
        }
        return startSwitchDefTask(j16, str, (tPVideoInfo.getDownloadPraramList() == null || tPVideoInfo.getDownloadPraramList().size() <= 0) ? null : tPVideoInfo.getDownloadPraramList().get(0), map);
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public ITPMediaAsset startSwitchDefTaskByAsset(ITPMediaAsset iTPMediaAsset, long j16, TPVideoInfo tPVideoInfo) {
        return (isInitDownloadProxyFailed() || iTPMediaAsset == null || tPVideoInfo == null) ? iTPMediaAsset : iTPMediaAsset instanceof ITPMediaDRMAsset ? startSwitchDefTaskByDRMAsset((ITPMediaDRMAsset) iTPMediaAsset, j16, tPVideoInfo) : iTPMediaAsset instanceof TPMediaUrlAsset ? startSwitchDefTaskByUrlAsset((TPMediaUrlAsset) iTPMediaAsset, j16, tPVideoInfo) : startSwitchDefTaskByClipAsset(iTPMediaAsset, j16, tPVideoInfo);
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public void stopDownLoadTrackUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            TPLogUtil.w(TAG, "return coz url is empty");
            return;
        }
        if (isInitDownloadProxyFailed()) {
            TPLogUtil.w(TAG, "return coz download proxy init failed");
            return;
        }
        if (!this.mTrackProxyUrlPlayIdMap.containsKey(str)) {
            TPLogUtil.w(TAG, "return, coz mTrackProxyUrlPlayIdMap not contain current proxy url:" + str + ", or it is not proxy url");
            return;
        }
        try {
            this.mDownloadProxy.stopPlay(this.mTrackProxyUrlPlayIdMap.get(str).intValue());
        } catch (Exception e16) {
            TPLogUtil.e(TAG, "p2p proxy stop play failed:" + e16);
        }
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public void stopDownload() {
        TPLogUtil.i(TAG, "stopDownload, playId:" + this.mPlayID);
        int i16 = this.mPlayID;
        if (i16 > 0) {
            stopDownload(i16);
        }
        this.mPlayID = 0;
        if (!TPCommonUtils.isEmpty(this.mPendingDefTaskQueue)) {
            for (TPDefTaskModel tPDefTaskModel : this.mPendingDefTaskQueue) {
                if (tPDefTaskModel != null) {
                    stopDownload(tPDefTaskModel.proxyTaskID);
                }
            }
            this.mPendingDefTaskQueue.clear();
        }
        if (!TPCommonUtils.isEmpty(this.mTrackProxyUrlPlayIdMap)) {
            Iterator<Integer> it = this.mTrackProxyUrlPlayIdMap.values().iterator();
            while (it.hasNext()) {
                stopDownload(it.next().intValue());
            }
            this.mTrackProxyUrlPlayIdMap.clear();
        }
        reset();
    }

    @Override // com.tencent.thumbplayer.datatransport.ITPPlayManager
    public void stopRemuxer() {
        if (isInitDownloadProxyFailed()) {
            TPLogUtil.e(TAG, "stopRemuxer, download proxy init failed.");
            return;
        }
        if (this.mIsRemuxer) {
            int i16 = this.mPlayID;
            if (i16 > 0) {
                stopDownload(i16);
            }
            this.mPlayID = 0;
            startDownloadPlay(this.mOriginUrl, null);
        }
        this.mIsRemuxer = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void internalMessage(int i16, int i17, int i18, Object obj, boolean z16, boolean z17, long j16) {
        this.mHandlerLock.readLock().lock();
        EventHandler eventHandler = this.mHandler;
        if (eventHandler == null) {
            TPLogUtil.i(TAG, messageToCommand(i16) + " , send failed , handler null");
            this.mHandlerLock.readLock().unlock();
            return;
        }
        if (z16 && obj == null) {
            TPLogUtil.i(TAG, messageToCommand(i16) + ", send failed , params null");
            this.mHandlerLock.readLock().unlock();
            return;
        }
        if (z17) {
            eventHandler.removeMessages(i16);
        }
        Message messageObtainMessage = this.mHandler.obtainMessage();
        messageObtainMessage.what = i16;
        messageObtainMessage.arg1 = i17;
        messageObtainMessage.arg2 = i18;
        messageObtainMessage.obj = obj;
        this.mHandler.sendMessageDelayed(messageObtainMessage, j16);
        this.mHandlerLock.readLock().unlock();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037 A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:14:0x0026, B:17:0x002d, B:19:0x0037, B:22:0x0045, B:26:0x0057, B:28:0x007c), top: B:32:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007c A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #0 {all -> 0x002b, blocks: (B:14:0x0026, B:17:0x002d, B:19:0x0037, B:22:0x0045, B:26:0x0057, B:28:0x007c), top: B:32:0x0026 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.tencent.thumbplayer.adapter.player.TPUrlDataSource startSwitchDefTask(long r6, java.lang.String r8, com.tencent.thumbplayer.api.proxy.TPDownloadParamData r9, java.util.Map<java.lang.String, java.lang.String> r10) {
        /*
            r5 = this;
            java.lang.String r0 = "p2p proxy switch def sucess, defId:"
            com.tencent.thumbplayer.adapter.player.TPUrlDataSource r1 = new com.tencent.thumbplayer.adapter.player.TPUrlDataSource
            r1.<init>(r8)
            boolean r2 = com.tencent.thumbplayer.utils.TPCommonUtils.isUrl(r8)
            if (r2 != 0) goto Le
            return r1
        Le:
            boolean r2 = r5.isInitDownloadProxyFailed()
            if (r2 == 0) goto L15
            return r1
        L15:
            r2 = 0
            if (r9 == 0) goto L21
            java.util.Map r3 = r5.buildTPProxyConfig()
            com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadParam r10 = r5.convertDownloadParam(r8, r9, r10, r3)
            goto L22
        L21:
            r10 = r2
        L22:
            java.lang.String r3 = "TPThumbPlayer[TPPlayManagerImpl.java]"
            if (r9 == 0) goto L2d
            java.lang.String r2 = r9.getDownloadFileID()     // Catch: java.lang.Throwable -> L2b
            goto L2d
        L2b:
            r6 = move-exception
            goto L82
        L2d:
            com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy r9 = r5.mDownloadProxy     // Catch: java.lang.Throwable -> L2b
            com.tencent.thumbplayer.datatransport.TPPlayManagerImpl$InnerProxyListener r4 = r5.mInnerProxyListener     // Catch: java.lang.Throwable -> L2b
            int r9 = r9.startPlay(r2, r10, r4)     // Catch: java.lang.Throwable -> L2b
            if (r9 <= 0) goto L7c
            com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy r10 = r5.mDownloadProxy     // Catch: java.lang.Throwable -> L2b
            r2 = 1
            java.lang.String r10 = r10.getPlayUrl(r9, r2)     // Catch: java.lang.Throwable -> L2b
            boolean r2 = android.text.TextUtils.isEmpty(r10)     // Catch: java.lang.Throwable -> L2b
            if (r2 == 0) goto L45
            r10 = r8
        L45:
            r1.setSelfPlayerUrl(r10)     // Catch: java.lang.Throwable -> L2b
            com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy r10 = r5.mDownloadProxy     // Catch: java.lang.Throwable -> L2b
            r2 = 0
            java.lang.String r10 = r10.getPlayUrl(r9, r2)     // Catch: java.lang.Throwable -> L2b
            boolean r2 = android.text.TextUtils.isEmpty(r10)     // Catch: java.lang.Throwable -> L2b
            if (r2 == 0) goto L56
            goto L57
        L56:
            r8 = r10
        L57:
            r1.setSystemPlayerUrl(r8)     // Catch: java.lang.Throwable -> L2b
            java.util.Deque<com.tencent.thumbplayer.datatransport.TPPlayManagerImpl$TPDefTaskModel> r8 = r5.mPendingDefTaskQueue     // Catch: java.lang.Throwable -> L2b
            com.tencent.thumbplayer.datatransport.TPPlayManagerImpl$TPDefTaskModel r10 = new com.tencent.thumbplayer.datatransport.TPPlayManagerImpl$TPDefTaskModel     // Catch: java.lang.Throwable -> L2b
            r10.<init>(r6, r9)     // Catch: java.lang.Throwable -> L2b
            r8.offer(r10)     // Catch: java.lang.Throwable -> L2b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2b
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L2b
            r8.append(r6)     // Catch: java.lang.Throwable -> L2b
            java.lang.String r6 = ",playId:"
            r8.append(r6)     // Catch: java.lang.Throwable -> L2b
            r8.append(r9)     // Catch: java.lang.Throwable -> L2b
            java.lang.String r6 = r8.toString()     // Catch: java.lang.Throwable -> L2b
            com.tencent.thumbplayer.utils.TPLogUtil.i(r3, r6)     // Catch: java.lang.Throwable -> L2b
            return r1
        L7c:
            java.lang.String r6 = "p2p proxy switch def failed, cause : playId <= 0"
            com.tencent.thumbplayer.utils.TPLogUtil.e(r3, r6)     // Catch: java.lang.Throwable -> L2b
            goto L87
        L82:
            java.lang.String r7 = "p2p proxy switch def failed"
            com.tencent.thumbplayer.utils.TPLogUtil.e(r3, r6, r7)
        L87:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.thumbplayer.datatransport.TPPlayManagerImpl.startSwitchDefTask(long, java.lang.String, com.tencent.thumbplayer.api.proxy.TPDownloadParamData, java.util.Map):com.tencent.thumbplayer.adapter.player.TPUrlDataSource");
    }

    public class InnerProxyListener implements ITPPlayListener {
        private InnerProxyListener() {
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public long getAdvRemainTime() {
            return TPPlayManagerImpl.this.mPlayListener.getAdvRemainTime();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public String getContentType(int i16, String str, String str2) {
            return TPPlayManagerImpl.this.mPlayListener.getContentType(i16, str, str2);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public int getCurrentPlayClipNo() {
            return TPPlayManagerImpl.this.mPlayListener.getCurrentPlayClipNo();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public long getCurrentPlayOffset() {
            return TPPlayManagerImpl.this.mPlayListener.getCurrentPlayOffset();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public long getCurrentPosition() {
            return TPPlayManagerImpl.this.mPlayListener.getCurrentPosition();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public String getDataFilePath(int i16, String str, String str2) {
            return TPPlayManagerImpl.this.mPlayListener.getDataFilePath(i16, str, str2);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public long getDataTotalSize(int i16, String str, String str2) {
            return TPPlayManagerImpl.this.mPlayListener.getDataTotalSize(i16, str, str2);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public String getM3U8Content(int i16, String str, String str2) {
            return TPPlayManagerImpl.this.mPlayListener.getM3U8Content(i16, str, str2);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public Object getPlayInfo(long j16) {
            TPFutureResult tPFutureResult = new TPFutureResult();
            TPMessageParams tPMessageParams = new TPMessageParams();
            tPMessageParams.params = Long.valueOf(j16);
            tPMessageParams.result = tPFutureResult;
            TPPlayManagerImpl.this.internalMessage(TPPlayManagerImpl.MSG_DOWN_LOAD_LONG_GET_PLAY_INFO, tPMessageParams);
            return TPPlayManagerImpl.this.getFutureResult(tPFutureResult);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public long getPlayerBufferLength() {
            return TPPlayManagerImpl.this.mPlayListener.getPlayerBufferLength();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadCdnUrlExpired(Map<String, String> map) {
            TPPlayManagerImpl.this.internalMessage(TPPlayManagerImpl.MSG_DOWN_LOAD_CDN_URL_EXPERIED, map);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadCdnUrlInfoUpdate(String str, String str2, String str3, String str4) {
            TPPlayerMsg.TPCDNURLInfo tPCDNURLInfo = new TPPlayerMsg.TPCDNURLInfo();
            tPCDNURLInfo.url = str;
            tPCDNURLInfo.cdnIp = str2;
            tPCDNURLInfo.uIp = str3;
            tPCDNURLInfo.errorStr = str4;
            TPPlayManagerImpl.this.internalMessage(TPPlayManagerImpl.MSG_DOWN_LOAD_CDN_INFO_UPDATE, tPCDNURLInfo);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadCdnUrlUpdate(String str) {
            TPPlayManagerImpl.this.internalMessage(TPPlayManagerImpl.MSG_DOWN_LOAD_CDN_URL_UPDATE, str);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadError(int i16, int i17, String str) {
            TPPlayManagerImpl.this.internalMessage(TPPlayManagerImpl.MSG_DOWN_LOAD_ERROR, i16, i17, str, false, false, 0L);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadFinish() {
            TPPlayManagerImpl.this.internalMessage(TPPlayManagerImpl.MSG_DOWN_LOAD_FINISH, null);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadProgressUpdate(int i16, int i17, long j16, long j17, String str) {
            TPPlayerMsg.TPDownLoadProgressInfo tPDownLoadProgressInfo = new TPPlayerMsg.TPDownLoadProgressInfo();
            tPDownLoadProgressInfo.playableDurationMS = i16;
            tPDownLoadProgressInfo.downloadSpeedKBps = i17;
            tPDownLoadProgressInfo.currentDownloadSize = j16;
            tPDownLoadProgressInfo.totalFileSize = j17;
            tPDownLoadProgressInfo.extraInfo = str;
            TPPlayManagerImpl.this.internalMessage(TPPlayManagerImpl.MSG_DOWN_LOAD_PROGRESS_UPDARE, tPDownLoadProgressInfo);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadProtocolUpdate(String str, String str2) {
            TPPlayerMsg.TPProtocolInfo tPProtocolInfo = new TPPlayerMsg.TPProtocolInfo();
            tPProtocolInfo.protocolVersion = str2;
            tPProtocolInfo.protocolName = str;
            TPPlayManagerImpl.this.internalMessage(TPPlayManagerImpl.MSG_DOWN_LOAD_PROTOCOL_UPDATE, tPProtocolInfo);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadStatusUpdate(int i16) {
            TPPlayManagerImpl.this.internalMessage(TPPlayManagerImpl.MSG_DOWN_LOAD_STATUS_UPDATE, i16, 0, null, false, false, 0L);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public Object onPlayCallback(int i16, Object obj, Object obj2, Object obj3, Object obj4) {
            TPOnPlayCallBackParams tPOnPlayCallBackParams = new TPOnPlayCallBackParams();
            tPOnPlayCallBackParams.messageType = i16;
            tPOnPlayCallBackParams.ext1 = obj;
            tPOnPlayCallBackParams.ext2 = obj2;
            tPOnPlayCallBackParams.ext3 = obj3;
            tPOnPlayCallBackParams.ext4 = obj4;
            TPFutureResult tPFutureResult = new TPFutureResult();
            TPMessageParams tPMessageParams = new TPMessageParams();
            tPMessageParams.params = tPOnPlayCallBackParams;
            tPMessageParams.result = tPFutureResult;
            TPPlayManagerImpl.this.internalMessage(TPPlayManagerImpl.MSG_DOWN_LOAD_PLAY_BACK, tPMessageParams);
            return TPPlayManagerImpl.this.getFutureResult(tPFutureResult);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public int onReadData(int i16, String str, String str2, long j16, long j17) {
            return TPPlayManagerImpl.this.mPlayListener.onReadData(i16, str, str2, j16, j17);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public int onStartReadData(int i16, String str, String str2, long j16, long j17) {
            return TPPlayManagerImpl.this.mPlayListener.onStartReadData(i16, str, str2, j16, j17);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public int onStopReadData(int i16, String str, String str2, int i17) {
            return TPPlayManagerImpl.this.mPlayListener.onStopReadData(i16, str, str2, i17);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public Object getPlayInfo(String str) {
            TPFutureResult tPFutureResult = new TPFutureResult();
            TPMessageParams tPMessageParams = new TPMessageParams();
            tPMessageParams.params = str;
            tPMessageParams.result = tPFutureResult;
            TPPlayManagerImpl.this.internalMessage(TPPlayManagerImpl.MSG_DOWN_LOAD_STRING_GET_PLAY_INFO, tPMessageParams);
            return TPPlayManagerImpl.this.getFutureResult(tPFutureResult);
        }
    }

    private void pauseDownload(int i16) {
        try {
            this.mDownloadProxy.pauseDownload(i16);
        } catch (Throwable th6) {
            TPLogUtil.e(TAG, th6, "p2p proxy pause download failed, taskId:" + i16);
        }
    }

    private void resumeDownload(int i16) {
        try {
            this.mDownloadProxy.resumeDownload(this.mPlayID);
        } catch (Throwable th6) {
            TPLogUtil.e(TAG, th6, "p2p proxy resume download failed, taskId:" + i16);
        }
    }

    private void stopDownload(int i16) {
        if (isInitDownloadProxyFailed()) {
            return;
        }
        try {
            this.mDownloadProxy.stopPlay(i16);
        } catch (Throwable th6) {
            TPLogUtil.e(TAG, th6, "p2p proxy stop play failed, taskID:" + i16);
        }
    }
}
