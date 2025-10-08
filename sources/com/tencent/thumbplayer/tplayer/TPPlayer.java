package com.tencent.thumbplayer.tplayer;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.tencent.thumbplayer.adapter.ITPPlayerAdapter;
import com.tencent.thumbplayer.adapter.TPPlaybackInfo;
import com.tencent.thumbplayer.adapter.TPPlayerAdapterFactory;
import com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener;
import com.tencent.thumbplayer.adapter.player.TPUrlDataSource;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import com.tencent.thumbplayer.api.TPAudioFrameBuffer;
import com.tencent.thumbplayer.api.TPCaptureCallBack;
import com.tencent.thumbplayer.api.TPCaptureParams;
import com.tencent.thumbplayer.api.TPCommonEnum;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.api.TPPlayerDetailInfo;
import com.tencent.thumbplayer.api.TPPlayerMsg;
import com.tencent.thumbplayer.api.TPPostProcessFrameBuffer;
import com.tencent.thumbplayer.api.TPProgramInfo;
import com.tencent.thumbplayer.api.TPRemoteSdpInfo;
import com.tencent.thumbplayer.api.TPSubtitleData;
import com.tencent.thumbplayer.api.TPSubtitleFrameBuffer;
import com.tencent.thumbplayer.api.TPSurface;
import com.tencent.thumbplayer.api.TPTrackInfo;
import com.tencent.thumbplayer.api.TPVideoFrameBuffer;
import com.tencent.thumbplayer.api.TPVideoInfo;
import com.tencent.thumbplayer.api.composition.ITPMediaAsset;
import com.tencent.thumbplayer.api.proxy.ITPPlayerProxy;
import com.tencent.thumbplayer.api.proxy.ITPPlayerProxyListener;
import com.tencent.thumbplayer.api.proxy.TPDownloadParamData;
import com.tencent.thumbplayer.api.report.ITPBusinessReportManager;
import com.tencent.thumbplayer.api.reportv2.ITPExtendReportController;
import com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoaderListener;
import com.tencent.thumbplayer.api.richmedia.ITPRichMediaSynchronizer;
import com.tencent.thumbplayer.common.TPPlayerInfoGetterImpl;
import com.tencent.thumbplayer.config.TPPlayerConfig;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener;
import com.tencent.thumbplayer.datatransport.ITPPlayManager;
import com.tencent.thumbplayer.datatransport.TPDataTransportManagerFactory;
import com.tencent.thumbplayer.datatransport.config.TPProxyConfig;
import com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader;
import com.tencent.thumbplayer.datatransport.resourceloader.TPAssetResourceLoader;
import com.tencent.thumbplayer.event.TPPlayerEventInfo;
import com.tencent.thumbplayer.log.TPBaseLogger;
import com.tencent.thumbplayer.log.TPLoggerContext;
import com.tencent.thumbplayer.tplayer.TPThreadSwitchCommons;
import com.tencent.thumbplayer.tplayer.plugins.ITPPluginManager;
import com.tencent.thumbplayer.tplayer.plugins.TPPluginManager;
import com.tencent.thumbplayer.tplayer.plugins.report.TPLogPlugin;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportManager;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportNonImplPlugin;
import com.tencent.thumbplayer.tplayer.reportv2.TPReportController;
import com.tencent.thumbplayer.utils.TPCommonUtils;
import com.tencent.thumbplayer.utils.TPHashMapBuilder;
import com.tencent.thumbplayer.utils.TPOptionalParamObjectChecker;
import com.tencent.thumbplayer.utils.TPThreadAnnotations;
import com.tencent.thumbplayer.utils.TPThreadPool;
import com.tencent.thumbplayer.utils.TPUrlAnalyzer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes14.dex */
public class TPPlayer implements ITPPlayer {
    private static String LOG_API_CALL_PREFIX = "api call:";
    private static final int MSG_INDEX = 256;
    private static final int MSG_ON_AUDIOPCMOUT = 267;
    private static final int MSG_ON_COMPLETION = 260;
    private static final int MSG_ON_ERROR = 262;
    private static final int MSG_ON_INFO = 261;
    private static final int MSG_ON_PLAYER_STATE_CHANGE = 277;
    private static final int MSG_ON_PLAY_FLOW_EVENT = 1256;
    private static final int MSG_ON_PREPARED = 257;
    private static final int MSG_ON_PROXY_ABTEST_INFO = 281;
    private static final int MSG_ON_PROXY_ALL_DOWNLOAD_FINISH = 271;
    private static final int MSG_ON_PROXY_CDN_URL_EXPIRED = 275;
    private static final int MSG_ON_PROXY_DOWN_LOAD_STATUS_UPDATE = 272;
    private static final int MSG_ON_PROXY_NO_MORE_DATA = 276;
    private static final int MSG_ON_PROXY_PLAYERROR = 268;
    private static final int MSG_ON_PROXY_PLAY_CDN_INFO_UPDATE = 270;
    private static final int MSG_ON_PROXY_PLAY_CDN_URL_UPDATE = 269;
    private static final int MSG_ON_PROXY_PROGRESS_UPDATE = 274;
    private static final int MSG_ON_PROXY_PROTOCOL_UPDATE = 273;
    private static final int MSG_ON_PROXY_SWITCH_DEFINITION = 278;
    private static final int MSG_ON_RPOXY_DETECTED_MULTI_NETWORK_CARD_AND_LOW_SPEED = 283;
    private static final int MSG_ON_RPOXY_M3U8_REFRESH = 282;
    private static final int MSG_ON_RPOXY_MULTI_NETWORK_CARD_STATUS_CHANGE = 284;
    private static final int MSG_ON_SEEK_COMPLETE = 263;
    private static final int MSG_ON_STOP_ASYNC_COMPLETE = 280;
    private static final int MSG_ON_SUBTITLE_DATA = 265;
    private static final int MSG_ON_SUBTITLE_FRAME_BUFFER = 279;
    private static final int MSG_ON_VIDEOFRAMEOUT = 266;
    private static final int MSG_ON_VIDEO_SIZE_CHANGE = 264;
    private static final String TAG = "TPPlayer";
    private static final SparseIntArray mOnInfoMsgTypeToOnDetailMsgType;
    private static AtomicInteger sLifeCycleId = new AtomicInteger(1000);
    private ITPAssetResourceLoader mAssetResourceLoader;
    private long mCurrentDownloadSizeByte;
    private long mDownloadPlayableDurationMs;
    private boolean mEnableSuggestedBitrateCallback;
    private HandlerThread mHandlerThread;
    private TPBaseLogger mLogger;
    private final ITPPlayManager mPlayProxyManager;
    private AtomicInteger mPlayTaskId;
    private final ITPPlayerAdapter mPlayerAdapter;
    private TPPlayerListeners mPlayerListeners;
    private int mProxyStatus;
    private TPReportController mReportController;
    private TPReportManager mReportManager;
    private TPReportNonImplPlugin mReportNonImplPlugin;
    private int mSkipEndTimeMs;
    private int mStartTimeMs;
    private TPContext mTPContext;
    private ITPPluginManager mTPPluginManager;
    private Looper mThreadLooper;
    private long mTotalFileSizeByte;
    private EventHandler mTransformCallbackHandler;
    private long mUniqueIdCounter;
    private Map<Long, Long> mUniqueIdToOpaqueMap;
    private String mUrl;
    private volatile boolean mUseProxy;
    private boolean mUsingDefaultLogContext;
    private ArrayList<String> proxyTrackUrls;

    public class InnerPlayerListener implements ITPPlayerBaseListener.IOnPreparedListener, ITPPlayerBaseListener.IOnCompletionListener, ITPPlayerBaseListener.IOnInfoListener, ITPPlayerBaseListener.IOnErrorListener, ITPPlayerBaseListener.IOnSeekCompleteListener, ITPPlayerBaseListener.IOnVideoSizeChangedListener, ITPPlayerBaseListener.IOnVideoFrameOutListener, ITPPlayerBaseListener.IOnAudioPcmOutListener, ITPPlayerBaseListener.IOnSubtitleDataListener, ITPPlayerBaseListener.IOnSubtitleFrameOutListener, ITPPlayerBaseListener.IOnVideoProcessOutListener, ITPPlayerBaseListener.IOnAudioProcessOutListener, ITPPlayerBaseListener.IOnStateChangeListener, ITPPlayerBaseListener.IOnDetailInfoListener, ITPPlayerBaseListener.IOnDemuxerListener, ITPPlayListener {
        public InnerPlayerListener() {
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public long getAdvRemainTime() {
            ITPPlayerProxyListener tPPlayerProxyListener = TPPlayer.this.mPlayProxyManager.getTPPlayerProxyListener();
            if (tPPlayerProxyListener != null) {
                return tPPlayerProxyListener.getAdvRemainTimeMs();
            }
            return -1L;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public String getContentType(int i16, String str, String str2) {
            if (TPPlayer.this.mAssetResourceLoader != null) {
                return TPPlayer.this.mAssetResourceLoader.getContentType(i16, str, str2);
            }
            TPPlayer.this.mLogger.error("mAssetResourceLoader not set");
            return "";
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public int getCurrentPlayClipNo() {
            ITPPlayerAdapter iTPPlayerAdapter = TPPlayer.this.mPlayerAdapter;
            if (iTPPlayerAdapter != null) {
                return iTPPlayerAdapter.getCurrentPlayClipNo();
            }
            return 0;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public long getCurrentPlayOffset() {
            return TPPlayer.this.mPlayerAdapter.getDemuxerOffsetInFile();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public long getCurrentPosition() {
            return TPPlayer.this.getCurrentPositionMs();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public String getDataFilePath(int i16, String str, String str2) {
            if (TPPlayer.this.mAssetResourceLoader != null) {
                return TPPlayer.this.mAssetResourceLoader.getDataFilePath(i16, str, str2);
            }
            TPPlayer.this.mLogger.error("mAssetResourceLoader not set");
            return "";
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public long getDataTotalSize(int i16, String str, String str2) {
            if (TPPlayer.this.mAssetResourceLoader != null) {
                return TPPlayer.this.mAssetResourceLoader.getDataTotalSize(i16, str, str2);
            }
            TPPlayer.this.mLogger.error("mAssetResourceLoader not set");
            return -1L;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public String getM3U8Content(int i16, String str, String str2) {
            if (TPPlayer.this.mAssetResourceLoader != null) {
                return TPPlayer.this.mAssetResourceLoader.getM3U8Content(i16, str, str2);
            }
            TPPlayer.this.mLogger.error("mAssetResourceLoader not set");
            return "";
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public Object getPlayInfo(long j16) {
            return null;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public long getPlayerBufferLength() {
            ITPPlayerAdapter iTPPlayerAdapter = TPPlayer.this.mPlayerAdapter;
            if (iTPPlayerAdapter != null) {
                return Math.max(iTPPlayerAdapter.getPlayableDurationMs() - TPPlayer.this.mPlayerAdapter.getCurrentPositionMs(), 0L);
            }
            return 0L;
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnAudioPcmOutListener
        public void onAudioPcmOut(TPAudioFrameBuffer tPAudioFrameBuffer) {
            TPPlayerListeners tPPlayerListeners = TPPlayer.this.mPlayerListeners;
            if (tPPlayerListeners != null) {
                tPPlayerListeners.onAudioFrameOut(TPPlayer.this, tPAudioFrameBuffer);
            }
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnAudioProcessOutListener
        public TPPostProcessFrameBuffer onAudioProcessFrameOut(TPPostProcessFrameBuffer tPPostProcessFrameBuffer) {
            TPPlayerListeners tPPlayerListeners = TPPlayer.this.mPlayerListeners;
            if (tPPlayerListeners != null) {
                return tPPlayerListeners.onAudioProcessFrameOut(TPPlayer.this, tPPostProcessFrameBuffer);
            }
            return null;
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnCompletionListener
        public void onCompletion() {
            TPPlayer.this.pushEvent(111, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_END_TIME, Long.valueOf(System.currentTimeMillis())).put(TPReportKeys.PlayerStep.PLAYER_REASON, 0).build());
            TPPlayer.this.handlePlayerCallback(260, 0, 0, null);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnDetailInfoListener
        public void onDetailInfo(TPPlayerDetailInfo tPPlayerDetailInfo) {
            TPPlayerListeners tPPlayerListeners = TPPlayer.this.mPlayerListeners;
            if (tPPlayerListeners != null) {
                tPPlayerListeners.onDetailInfo(TPPlayer.this, tPPlayerDetailInfo);
            }
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadCdnUrlExpired(Map<String, String> map) {
            TPPlayer.this.mLogger.info("onDownloadCdnUrlExpired");
            TPPlayer.this.handlePlayerCallback(275, 0, 0, map);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadCdnUrlInfoUpdate(String str, String str2, String str3, String str4) {
            TPPlayer.this.mLogger.info("onDownloadCdnUrlInfoUpdate, url:" + str + ", cdnIp:" + str2 + ", uip:" + str3 + ", errorCodeStr:" + str4);
            TPPlayerMsg.TPCDNURLInfo tPCDNURLInfo = new TPPlayerMsg.TPCDNURLInfo();
            tPCDNURLInfo.url = str;
            tPCDNURLInfo.cdnIp = str2;
            tPCDNURLInfo.uIp = str3;
            TPPlayer.this.pushEvent(201, 0, 0, null, new TPHashMapBuilder().put("url", str).put(TPReportKeys.Common.COMMON_CDN_IP, str2).put(TPReportKeys.Common.COMMON_CDN_UIP, str3).build());
            TPPlayer.this.handlePlayerCallback(270, 0, 0, tPCDNURLInfo);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadCdnUrlUpdate(String str) {
            TPPlayer.this.mLogger.info("onDownloadCdnUrlUpdate, url:" + str);
            TPPlayer.this.handlePlayerCallback(269, 0, 0, str);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadError(int i16, int i17, String str) {
            TPPlayer.this.mLogger.info("onDownloadError, moduleID:" + i16 + ", errorCode:" + i17 + ", extInfo:" + str);
            TPPlayer.this.handleOnError(i16, i17);
            TPPlayer.this.handlePlayerCallback(TPPlayer.MSG_ON_PROXY_PLAYERROR, i16, i17, str);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadFinish() {
            TPPlayer.this.mLogger.info("onDownloadFinish");
            TPPlayer.this.handlePlayerCallback(271, 0, 0, 0);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadProgressUpdate(int i16, int i17, long j16, long j17, String str) {
            TPPlayer.this.mLogger.info("onDownloadProgressUpdate");
            long j18 = i16;
            TPPlayer.this.mDownloadPlayableDurationMs = j18;
            TPPlayer.this.mCurrentDownloadSizeByte = j16;
            TPPlayer.this.mTotalFileSizeByte = j17;
            TPPlayerMsg.TPDownLoadProgressInfo tPDownLoadProgressInfo = new TPPlayerMsg.TPDownLoadProgressInfo();
            tPDownLoadProgressInfo.playableDurationMS = j18;
            tPDownLoadProgressInfo.downloadSpeedKBps = i17;
            tPDownLoadProgressInfo.currentDownloadSize = j16;
            tPDownLoadProgressInfo.totalFileSize = j17;
            tPDownLoadProgressInfo.extraInfo = str;
            TPPlayer.this.pushEvent(200, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.Common.COMMON_NETWORK_SPEED, Integer.valueOf(i17)).put(TPReportKeys.LiveExKeys.LIVE_FX_SPANID, str).build());
            TPPlayer.this.handlePlayerCallback(274, 0, 0, tPDownLoadProgressInfo);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadProtocolUpdate(String str, String str2) {
            TPPlayer.this.mLogger.info("onDownloadProtocolUpdate, protocol:" + str + ", protocolVer:" + str2);
            TPPlayerMsg.TPProtocolInfo tPProtocolInfo = new TPPlayerMsg.TPProtocolInfo();
            tPProtocolInfo.protocolVersion = str2;
            tPProtocolInfo.protocolName = str;
            TPPlayer.this.pushEvent(202, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.Common.COMMON_PROTO, str).put(TPReportKeys.Common.COMMON_PROTOVER, str2).build());
            TPPlayer.this.handlePlayerCallback(273, 0, 0, tPProtocolInfo);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadStatusUpdate(int i16) {
            if (i16 != TPPlayer.this.mProxyStatus) {
                TPPlayer.this.mLogger.info("onDownloadStatusUpdate, status:" + i16);
                TPPlayer.this.mProxyStatus = i16;
            }
            TPPlayer.this.handlePlayerCallback(272, i16, 0, null);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnErrorListener
        public void onError(int i16, int i17, long j16, long j17) throws NumberFormatException {
            String playErrorCodeStr = TPPlayer.this.mPlayProxyManager.getPlayErrorCodeStr();
            TPPlayer.this.mLogger.info("onError playerErrorCodeStr=" + playErrorCodeStr);
            if (!TextUtils.isEmpty(playErrorCodeStr)) {
                try {
                    i17 = Integer.parseInt(playErrorCodeStr);
                    i16 = 4000;
                } catch (Exception e16) {
                    TPPlayer.this.mLogger.printException(e16);
                }
            }
            TPPlayer.this.handleOnError(i16, i17);
            TPPlayer.this.mLogger.info("onError errorTypeReal=" + i16 + ", errorCodeReal=" + i17);
            TPThreadSwitchCommons.TPSwitchCommonParams tPSwitchCommonParams = new TPThreadSwitchCommons.TPSwitchCommonParams();
            tPSwitchCommonParams.arg1 = j16;
            tPSwitchCommonParams.arg2 = j17;
            TPPlayer.this.handlePlayerCallback(TPPlayer.MSG_ON_ERROR, i16, i17, tPSwitchCommonParams);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnInfoListener
        public void onInfo(int i16, long j16, long j17, Object obj) {
            TPPlayer.this.handleOnInfo(i16, j16, j17, obj);
            if (i16 == 1011) {
                TPPlayer.this.handleSelectAudioTrack(obj);
                return;
            }
            if (i16 == 1012) {
                TPPlayer.this.handleAudioTrackProxy(obj);
                return;
            }
            if (i16 == 4) {
                obj = Long.valueOf(TPPlayer.this.getOpaqueFromUniqueId(((Long) obj).longValue(), "async call select track"));
            }
            TPThreadSwitchCommons.TPSwitchCommonParams tPSwitchCommonParams = new TPThreadSwitchCommons.TPSwitchCommonParams();
            tPSwitchCommonParams.arg1 = j16;
            tPSwitchCommonParams.arg2 = j17;
            tPSwitchCommonParams.extraObject = obj;
            TPPlayer.this.handlePlayerCallback(261, i16, 0, tPSwitchCommonParams);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public Object onPlayCallback(int i16, Object obj, Object obj2, Object obj3, Object obj4) {
            if (i16 == 1) {
                TPPlayer.this.mLogger.info("onDownloadNoMoreData");
                TPPlayer.this.handlePlayerCallback(276, 0, 0, obj);
            } else if (i16 != 2) {
                switch (i16) {
                    case 8:
                        TPPlayer.this.mLogger.info("AB test info from download proxy received, key: " + obj + ", value: " + obj2);
                        HashMap map = new HashMap();
                        map.put((String) obj, Integer.valueOf((String) obj2));
                        TPPlayer.this.handlePlayerCallback(TPPlayer.MSG_ON_PROXY_ABTEST_INFO, 0, 0, map);
                        break;
                    case 9:
                        TPPlayer.this.mLogger.info("onDownload Refresh M3U8");
                        TPPlayer.this.handlePlayerCallback(TPPlayer.MSG_ON_RPOXY_M3U8_REFRESH, 0, 0, null);
                        break;
                    case 10:
                        TPPlayer.this.mLogger.info("onDownload multi network card not open, current low speed");
                        TPPlayer.this.handlePlayerCallback(283, 0, 0, null);
                        break;
                    case 11:
                        String str = (String) obj;
                        TPPlayer.this.mLogger.info("onDownload multi network use status change" + str);
                        TPPlayer.this.handlePlayerCallback(284, 0, 0, str);
                        break;
                }
            } else if (obj3 instanceof Integer) {
                Integer num = (Integer) obj3;
                TPPlayer.this.mLogger.info("onDownload suggest bitrate(bps):" + num);
                TPPlayer.this.handlePlayerCallback(TPPlayer.MSG_ON_PROXY_SWITCH_DEFINITION, num.intValue(), 0, null);
            } else {
                TPPlayer.this.mLogger.info("MESSAGE_NOTIFY_PLAYER_SWITCH_DEFINITION, err ext3.");
            }
            return null;
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnPreparedListener
        public void onPrepared() {
            int i16;
            TPPlayer.this.mPlayProxyManager.setProxyPlayState(0);
            TPPlaybackInfo playbackInfo = TPPlayer.this.mPlayerAdapter.getPlaybackInfo();
            String str = playbackInfo.getWidth() + "*" + playbackInfo.getHeight();
            TPTrackInfo[] trackInfo = TPPlayer.this.mPlayerAdapter.getTrackInfo();
            if (trackInfo != null) {
                i16 = 0;
                for (TPTrackInfo tPTrackInfo : trackInfo) {
                    if (tPTrackInfo.trackType == 2) {
                        i16++;
                    }
                }
            } else {
                i16 = 0;
            }
            TPPlayer.this.pushEvent(103, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.Common.COMMON_PLAYER_TYPE, Integer.valueOf(TPPlayer.this.mPlayerAdapter.getPlayerType())).put(TPReportKeys.Common.COMMON_MEDIA_RESOLUTION, str).put(TPReportKeys.Common.COMMON_MEDIA_RATE, Long.valueOf(playbackInfo.getVideoBitRate() / 8000)).put("duration", Long.valueOf(playbackInfo.getDurationMs())).put(TPReportKeys.Common.COMMON_MEDIA_FORMAT, playbackInfo.getContainerFormat()).put(TPReportKeys.PlayerStep.PLAYER_END_TIME, Long.valueOf(System.currentTimeMillis())).put(TPReportKeys.VodExKeys.VOD_EX_MULTI_TRACK, Boolean.valueOf(i16 > 1)).build());
            TPPlayer.this.handlePlayerCallback(257, 0, 0, null);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public int onReadData(int i16, String str, String str2, long j16, long j17) {
            if (TPPlayer.this.mAssetResourceLoader != null) {
                return TPPlayer.this.mAssetResourceLoader.onReadData(i16, str, str2, j16, j17);
            }
            TPPlayer.this.mLogger.error("mAssetResourceLoader not set");
            return -1;
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnDemuxerListener
        public TPRemoteSdpInfo onSdpExchange(String str, int i16) {
            TPPlayerListeners tPPlayerListeners = TPPlayer.this.mPlayerListeners;
            if (tPPlayerListeners != null) {
                return tPPlayerListeners.onSdpExchange(TPPlayer.this, str, i16);
            }
            return null;
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnSeekCompleteListener
        public void onSeekComplete() {
            TPPlayer.this.setProxyStatePlayingOrPause();
            TPPlayer.this.pushEvent(110, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_END_TIME, Long.valueOf(System.currentTimeMillis())).put(TPReportKeys.PlayerStep.PLAYER_SEEK_PRESENT_END_TIME, Long.valueOf(TPPlayer.this.getCurrentPositionMs())).build());
            TPPlayer.this.handlePlayerCallback(263, 0, 0, null);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public int onStartReadData(int i16, String str, String str2, long j16, long j17) {
            if (TPPlayer.this.mAssetResourceLoader != null) {
                return TPPlayer.this.mAssetResourceLoader.onStartReadData(i16, str, str2, j16, j17);
            }
            TPPlayer.this.mLogger.error("mAssetResourceLoader not set");
            return -1;
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnStateChangeListener
        public void onStateChange(int i16, int i17) {
            TPPlayer.this.handlePlayerCallback(277, i16, i17, null);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public int onStopReadData(int i16, String str, String str2, int i17) {
            if (TPPlayer.this.mAssetResourceLoader != null) {
                return TPPlayer.this.mAssetResourceLoader.onStopReadData(i16, str, str2, i17);
            }
            TPPlayer.this.mLogger.error("mAssetResourceLoader not set");
            return -1;
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnSubtitleDataListener
        public void onSubtitleData(TPSubtitleData tPSubtitleData) {
            TPPlayer.this.handlePlayerCallback(TPPlayer.MSG_ON_SUBTITLE_DATA, 0, 0, tPSubtitleData);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnSubtitleFrameOutListener
        public void onSubtitleFrameOut(TPSubtitleFrameBuffer tPSubtitleFrameBuffer) {
            TPPlayer.this.handlePlayerCallback(TPPlayer.MSG_ON_SUBTITLE_FRAME_BUFFER, 0, 0, tPSubtitleFrameBuffer);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnVideoFrameOutListener
        public void onVideoFrameOut(TPVideoFrameBuffer tPVideoFrameBuffer) {
            TPPlayerListeners tPPlayerListeners = TPPlayer.this.mPlayerListeners;
            if (tPPlayerListeners != null) {
                tPPlayerListeners.onVideoFrameOut(TPPlayer.this, tPVideoFrameBuffer);
            }
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnVideoProcessOutListener
        public TPPostProcessFrameBuffer onVideoProcessFrameOut(TPPostProcessFrameBuffer tPPostProcessFrameBuffer) {
            TPPlayerListeners tPPlayerListeners = TPPlayer.this.mPlayerListeners;
            if (tPPlayerListeners != null) {
                return tPPlayerListeners.onVideoProcessFrameOut(TPPlayer.this, tPPostProcessFrameBuffer);
            }
            return null;
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnVideoSizeChangedListener
        public void onVideoSizeChanged(long j16, long j17) {
            TPThreadSwitchCommons.TPSwitchCommonParams tPSwitchCommonParams = new TPThreadSwitchCommons.TPSwitchCommonParams();
            tPSwitchCommonParams.arg1 = j16;
            tPSwitchCommonParams.arg2 = j17;
            TPPlayer.this.handlePlayerCallback(264, 0, 0, tPSwitchCommonParams);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public Object getPlayInfo(String str) {
            return null;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        mOnInfoMsgTypeToOnDetailMsgType = sparseIntArray;
        sparseIntArray.put(106, 1005);
        sparseIntArray.put(105, 1006);
    }

    public TPPlayer(Context context) {
        this(context, null);
    }

    private long assignUniqueIdForOpaque(long j16, String str) {
        this.mUniqueIdToOpaqueMap.put(Long.valueOf(this.mUniqueIdCounter), Long.valueOf(j16));
        this.mLogger.info(str + ", convert opaque(" + j16 + ") => uniqueId(" + this.mUniqueIdCounter + ")");
        long j17 = this.mUniqueIdCounter;
        this.mUniqueIdCounter = 1 + j17;
        return j17;
    }

    private TPDownloadParamData createDownloadParamData(int i16, int i17) {
        TPDownloadParamData tPDownloadParamData = new TPDownloadParamData(0);
        tPDownloadParamData.setStarTimeMS(i16);
        tPDownloadParamData.setEndTimeMS(i17);
        return tPDownloadParamData;
    }

    public long getOpaqueFromUniqueId(long j16, String str) {
        if (!this.mUniqueIdToOpaqueMap.containsKey(Long.valueOf(j16))) {
            this.mLogger.error(str + ", invalid uniqueId");
            return -1L;
        }
        long jLongValue = this.mUniqueIdToOpaqueMap.get(Long.valueOf(j16)).longValue();
        this.mLogger.info(str + ", convert uniqueId(" + j16 + ") => opaque(" + jLongValue + ")");
        return jLongValue;
    }

    private int getUrlProtocolType(String str) {
        if (this.mPlayProxyManager.isUseResourceLoader()) {
            return 5;
        }
        return TPUrlAnalyzer.getUrlProtocolType(str);
    }

    public void handleAudioTrackProxy(Object obj) {
        TPDownloadParamData tPDownloadParamData;
        if (obj instanceof TPPlayerMsg.TPAudioTrackInfo) {
            if (!isUseProxyEnable()) {
                this.mLogger.info("handleAudioTrackProxy, proxy not enable and use orinal url");
                return;
            }
            TPPlayerMsg.TPAudioTrackInfo tPAudioTrackInfo = (TPPlayerMsg.TPAudioTrackInfo) obj;
            Iterator<TPOptionalParam> it = tPAudioTrackInfo.paramData.iterator();
            while (true) {
                if (!it.hasNext()) {
                    tPDownloadParamData = null;
                    break;
                }
                TPOptionalParam next = it.next();
                if (next.getKey() == 0) {
                    tPDownloadParamData = (TPDownloadParamData) next.getParamObject().objectValue;
                    break;
                }
            }
            String strStartDownLoadTrackUrl = this.mPlayProxyManager.startDownLoadTrackUrl(2, tPAudioTrackInfo.audioTrackUrl, tPDownloadParamData);
            this.proxyTrackUrls.add(strStartDownLoadTrackUrl);
            tPAudioTrackInfo.proxyUrl = strStartDownLoadTrackUrl;
        }
    }

    public void handleOnError(int i16, int i17) {
        pushEvent(108, i16, i17, "", new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_END_TIME, Long.valueOf(System.currentTimeMillis())).put(TPReportKeys.PlayerStep.PLAYER_REASON, 3).put("code", i16 + "." + i17).build());
        this.mPlayProxyManager.setProxyPlayState(3);
        this.mPlayProxyManager.pauseDownload();
    }

    public void handleOnInfo(int i16, long j16, long j17, Object obj) {
        if (i16 == 200) {
            this.mPlayProxyManager.setProxyPlayState(4);
            pushEvent(114, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_START_TIME, Long.valueOf(System.currentTimeMillis())).put(TPReportKeys.PlayerStep.PLAYER_FORMAT, 0).put(TPReportKeys.PlayerStep.PLAYER_PRESENT_TIME, Long.valueOf(getCurrentPositionMs())).put("url", this.mUrl).build());
            return;
        }
        if (i16 == 201) {
            setProxyStatePlayingOrPause();
            pushEvent(115, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_END_TIME, Long.valueOf(System.currentTimeMillis())).build());
            return;
        }
        if (i16 == 3) {
            long jLongValue = obj instanceof Long ? ((Long) obj).longValue() : -1L;
            this.mLogger.info("switch definition finish defId:" + jLongValue);
            if (jLongValue > 0) {
                this.mPlayProxyManager.playerSwitchDefComplete(jLongValue);
            }
            pushEvent(121, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, jLongValue + "").build());
            return;
        }
        if (i16 == 106) {
            pushEvent(105, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_END_TIME, Long.valueOf(System.currentTimeMillis())).build());
            return;
        }
        if (i16 == 501) {
            pushEvent(117, 0, 0, null, obj);
            return;
        }
        if (i16 == 107) {
            pushEvent(119, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_START_TIME, Long.valueOf(System.currentTimeMillis())).build());
            return;
        }
        if (i16 == 4) {
            pushEvent(123, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_CALLBACK_OPAQUE, obj).put(TPReportKeys.PlayerStep.PLAYER_END_TIME, Long.valueOf(System.currentTimeMillis())).put("code", String.valueOf(j17)).build());
            return;
        }
        if (i16 == 101) {
            pushEvent(124, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_START_TIME, Long.valueOf(System.currentTimeMillis())).build());
            return;
        }
        if (i16 == 505 && (obj instanceof TPPlayerMsg.TPMediaDrmInfo)) {
            TPPlayerMsg.TPMediaDrmInfo tPMediaDrmInfo = (TPPlayerMsg.TPMediaDrmInfo) obj;
            this.mLogger.info("TPMediaDrmInfo secureDecoder:" + tPMediaDrmInfo.supportSecureDecoder + " secureDecrypt:" + tPMediaDrmInfo.supportSecureDecrypt + " componentName:" + tPMediaDrmInfo.componentName + " drmType:" + tPMediaDrmInfo.drmType);
        }
    }

    private void handlePlayFlowEvent(@TPPlayerDetailInfo.TPPlayerDetailInfoType int i16) {
        EventHandler eventHandler = this.mTransformCallbackHandler;
        if (eventHandler != null) {
            Message messageObtainMessage = eventHandler.obtainMessage();
            messageObtainMessage.what = MSG_ON_PLAY_FLOW_EVENT;
            messageObtainMessage.obj = new TPPlayerDetailInfo(i16);
            this.mTransformCallbackHandler.sendMessage(messageObtainMessage);
        }
    }

    public void handlePlayerCallback(int i16, int i17, int i18, Object obj) {
        EventHandler eventHandler = this.mTransformCallbackHandler;
        if (eventHandler != null) {
            Message messageObtainMessage = eventHandler.obtainMessage();
            messageObtainMessage.what = i16;
            messageObtainMessage.arg1 = i17;
            messageObtainMessage.arg2 = i18;
            messageObtainMessage.obj = obj;
            this.mTransformCallbackHandler.sendMessage(messageObtainMessage);
        }
    }

    private void handlePlayerCallbackDelay(int i16, int i17, int i18, Object obj, long j16) {
        EventHandler eventHandler = this.mTransformCallbackHandler;
        if (eventHandler != null) {
            Message messageObtainMessage = eventHandler.obtainMessage();
            messageObtainMessage.what = i16;
            messageObtainMessage.arg1 = i17;
            messageObtainMessage.arg2 = i18;
            messageObtainMessage.obj = obj;
            this.mTransformCallbackHandler.removeMessages(i16);
            this.mTransformCallbackHandler.sendMessageDelayed(messageObtainMessage, j16);
        }
    }

    public void handleSelectAudioTrack(Object obj) {
        TPDownloadParamData tPDownloadParamData;
        if (obj instanceof TPPlayerMsg.TPAudioTrackInfo) {
            if (!isUseProxyEnable()) {
                this.mLogger.error("handleSelectAudioTrack, proxy is not enable");
                return;
            }
            TPPlayerMsg.TPAudioTrackInfo tPAudioTrackInfo = (TPPlayerMsg.TPAudioTrackInfo) obj;
            this.mLogger.info("handleSelectAudioTrack, audioTrack url:" + tPAudioTrackInfo.audioTrackUrl);
            if (TextUtils.isEmpty(tPAudioTrackInfo.audioTrackUrl)) {
                try {
                    this.mPlayProxyManager.stopRemuxer();
                    return;
                } catch (Exception e16) {
                    this.mLogger.printException(e16);
                    return;
                }
            }
            Iterator<TPOptionalParam> it = tPAudioTrackInfo.paramData.iterator();
            while (true) {
                if (!it.hasNext()) {
                    tPDownloadParamData = null;
                    break;
                }
                TPOptionalParam next = it.next();
                if (next.getKey() == 0) {
                    tPDownloadParamData = (TPDownloadParamData) next.getParamObject().objectValue;
                    break;
                }
            }
            this.mPlayProxyManager.startRemuxer(tPAudioTrackInfo.audioTrackUrl, tPDownloadParamData != null ? tPDownloadParamData.getAudioTrackKeyId() : "");
        }
    }

    private void internalStop() {
        try {
            this.mPlayerAdapter.stop();
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
        pushEvent(107, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_END_TIME, Long.valueOf(System.currentTimeMillis())).put(TPReportKeys.PlayerStep.PLAYER_REASON, 1).build());
        this.mPlayProxyManager.setProxyPlayState(5);
        this.mPlayProxyManager.pauseDownload();
        this.mDownloadPlayableDurationMs = -1L;
        this.mCurrentDownloadSizeByte = -1L;
        this.mTotalFileSizeByte = -1L;
    }

    private boolean isUseProxyEnable() {
        this.mLogger.info("isUseProxyEnable, mPlayProxyManager.isEnable()=" + this.mPlayProxyManager.isEnable() + " TPPlayerConfig.isUseP2P()=" + TPProxyConfig.isProxyEnable() + " mUseProxy=" + this.mUseProxy);
        return this.mPlayProxyManager.isEnable() && TPProxyConfig.isProxyEnable() && this.mUseProxy;
    }

    private void notifyIsUseProxyInfo() {
        TPThreadSwitchCommons.TPSwitchCommonParams tPSwitchCommonParams = new TPThreadSwitchCommons.TPSwitchCommonParams();
        tPSwitchCommonParams.arg1 = isUseProxyEnable() ? 1L : 0L;
        handlePlayerCallback(261, 1009, 0, tPSwitchCommonParams);
    }

    private void onDetailInfo(TPPlayerDetailInfo tPPlayerDetailInfo) {
        TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
        if (tPPlayerListeners != null) {
            tPPlayerListeners.onDetailInfo(this, tPPlayerDetailInfo);
        }
    }

    public void onInfoToOnDetailInfo(int i16) {
        int i17 = mOnInfoMsgTypeToOnDetailMsgType.get(i16, -1);
        if (i17 == -1) {
            return;
        }
        onDetailInfo(i17);
    }

    public void onPlayFlowEvent(Message message) {
        Object obj = message.obj;
        if (obj instanceof TPPlayerDetailInfo) {
            onDetailInfo((TPPlayerDetailInfo) obj);
        }
    }

    private void publishPrepareEvent(String str) {
        TPPlayerEventInfo.PrepareStartEventInfo prepareStartEventInfo = new TPPlayerEventInfo.PrepareStartEventInfo();
        prepareStartEventInfo.setFlowId(str);
        this.mTPContext.getPlayerEventPublisher().publishEvent(prepareStartEventInfo);
    }

    private void publishSetDataSourceEvent(String str, int i16, boolean z16) {
        TPPlayerEventInfo.SetDataSourceEventInfo setDataSourceEventInfo = new TPPlayerEventInfo.SetDataSourceEventInfo();
        setDataSourceEventInfo.setUrl(str);
        setDataSourceEventInfo.setUrlProtocol(i16);
        setDataSourceEventInfo.setIsUseProxy(z16);
        this.mTPContext.getPlayerEventPublisher().publishEvent(setDataSourceEventInfo);
    }

    public void pushEvent(int i16, int i17, int i18, String str, Object obj) {
        try {
            ITPPluginManager iTPPluginManager = this.mTPPluginManager;
            if (iTPPluginManager != null) {
                iTPPluginManager.onEvent(i16, i17, i18, str, obj);
            }
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    private void removePlayerCallback(int i16) {
        EventHandler eventHandler = this.mTransformCallbackHandler;
        if (eventHandler != null) {
            eventHandler.removeMessages(i16);
        }
    }

    public void reopenPlayer() {
        try {
            ITPPlayerAdapter iTPPlayerAdapter = this.mPlayerAdapter;
            if (iTPPlayerAdapter != null) {
                iTPPlayerAdapter.reopenPlayer();
            }
        } catch (Exception e16) {
            this.mLogger.error("reopenPlayer has exception:" + e16.toString());
        }
    }

    public void setProxyStatePlayingOrPause() {
        this.mPlayProxyManager.setProxyPlayState(this.mPlayerAdapter.isPlaying() ? 0 : 5);
    }

    private void setTPPlayerOptionalParam(TPOptionalParam tPOptionalParam) {
        if (tPOptionalParam == null) {
            return;
        }
        if (tPOptionalParam.getKey() == 206) {
            this.mUseProxy = tPOptionalParam.getParamBoolean().value;
            this.mLogger.info("setPlayerOptionalParam, use p2p proxy, OPTION_ID_BEFORE_BOOLEAN_USE_PROXY=" + this.mUseProxy);
            return;
        }
        if (tPOptionalParam.getKey() == 508) {
            this.mEnableSuggestedBitrateCallback = tPOptionalParam.getParamBoolean().value;
        } else if (tPOptionalParam.getKey() == 100) {
            this.mStartTimeMs = (int) tPOptionalParam.getParamLong().value;
        } else if (tPOptionalParam.getKey() == 500) {
            this.mSkipEndTimeMs = (int) tPOptionalParam.getParamLong().value;
        }
    }

    private TPVideoInfo updateStartAndSkipEndTimeMsForDownloadParam(TPVideoInfo tPVideoInfo, int i16, int i17) {
        this.mLogger.info("updateStartAndSkipEndTimeMsForDownloadParam, startTimeMs:" + i16 + ", skipEndTimeMs:" + i17);
        if (tPVideoInfo == null) {
            return new TPVideoInfo.Builder().downloadParam(createDownloadParamData(i16, i17)).build();
        }
        ArrayList<TPDownloadParamData> downloadPraramList = tPVideoInfo.getDownloadPraramList();
        if (downloadPraramList == null || downloadPraramList.isEmpty()) {
            tPVideoInfo.getBuilder().downloadParam(createDownloadParamData(i16, i17)).build();
            return tPVideoInfo;
        }
        Iterator<TPDownloadParamData> it = downloadPraramList.iterator();
        while (it.hasNext()) {
            TPDownloadParamData next = it.next();
            next.setStarTimeMS(i16);
            next.setEndTimeMS(i17);
        }
        return tPVideoInfo;
    }

    private boolean validCallSwitchDef() {
        int currentState = this.mPlayerAdapter.getCurrentState();
        return currentState == 4 || currentState == 5 || currentState == 6 || currentState == 7;
    }

    private boolean validStateCall(int i16) {
        int currentState = this.mPlayerAdapter.getCurrentState();
        return i16 == 2 ? currentState == 1 : i16 != 17 || currentState == 4 || currentState == 5 || currentState == 6 || currentState == 7;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void addAudioTrackSource(String str, String str2) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "addAudioTrackSource, url:" + str + ", name:" + str2);
        addAudioTrackSource(str, str2, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(checkObj = true)
    public void addSubtitleSource(String str, String str2, String str3) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "addSubtitleSource, url:" + str + ", mimeType:" + str2 + ", name:" + str3);
        addSubtitleSource(str, str2, str3, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(needWait = true)
    public void captureVideo(TPCaptureParams tPCaptureParams, TPCaptureCallBack tPCaptureCallBack) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "captureVideo, params:" + tPCaptureParams + ", captureCallBack:" + tPCaptureCallBack);
        try {
            this.mPlayerAdapter.captureVideo(tPCaptureParams, tPCaptureCallBack);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public int configBufferDurationAsync(int i16, long j16, long j17, long j18) {
        return this.mPlayerAdapter.configBufferDurationAsync(i16, j16, j17, j18);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void deselectTrack(int i16, long j16) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "deselectTrack, trackIndex:" + i16 + ", opaque:" + j16);
        try {
            this.mPlayerAdapter.deselectTrack(i16, j16);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void enableTPAssetResourceLoader(ITPAssetResourceLoaderListener iTPAssetResourceLoaderListener, Looper looper) {
        if (iTPAssetResourceLoaderListener == null) {
            this.mPlayProxyManager.setIsUseResourceLoader(false);
            return;
        }
        this.mPlayProxyManager.setIsUseResourceLoader(true);
        ITPAssetResourceLoader iTPAssetResourceLoader = this.mAssetResourceLoader;
        if (iTPAssetResourceLoader != null) {
            iTPAssetResourceLoader.release();
            this.mAssetResourceLoader = null;
        }
        TPAssetResourceLoader tPAssetResourceLoader = new TPAssetResourceLoader(this.mTPContext.getAppContext(), looper);
        this.mAssetResourceLoader = tPAssetResourceLoader;
        tPAssetResourceLoader.setTPAssetResourceLoaderListener(iTPAssetResourceLoaderListener);
        this.mAssetResourceLoader.fillInContentInformation();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public int getAutoExpendBufferCount() {
        return this.mPlayerAdapter.getAutoExpendBufferCount();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getBufferIOMaxReadDurationPosMs() {
        return this.mPlayerAdapter.getBufferIOMaxReadDurationPosMs();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getBufferIOMaxReadFileOffset() {
        return this.mPlayerAdapter.getBufferIOMaxReadFileOffset();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getBufferIOMaxWriteDurationPosMs() {
        return this.mPlayerAdapter.getBufferIOMaxWriteDurationPosMs();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getBufferIOMaxWriteFileOffset() {
        return this.mPlayerAdapter.getBufferIOMaxWriteFileOffset();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public int getBufferPercent() {
        if (this.mPlayerAdapter.getDurationMs() == 0) {
            return 0;
        }
        return (int) (((this.mPlayerAdapter.getPlayableDurationMs() - this.mPlayerAdapter.getCurrentPositionMs()) * 100.0f) / this.mPlayerAdapter.getDurationMs());
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getBufferedDurationMs() {
        return this.mPlayerAdapter.getBufferedDurationMs();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getBufferedSize() {
        return this.mPlayerAdapter.getBufferedSize();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getCurrentPositionMs() {
        return this.mPlayerAdapter.getCurrentPositionMs();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(needWait = true)
    public int getCurrentState() {
        return this.mPlayerAdapter.getCurrentState();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getDurationMs() {
        return this.mPlayerAdapter.getDurationMs();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public ITPExtendReportController getExtendReportController() {
        return this.mReportController;
    }

    public Looper getLooper() {
        return this.mThreadLooper;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getPlayableDurationMs() {
        if (!isUseProxyEnable()) {
            return this.mPlayerAdapter.getPlayableDurationMs();
        }
        long j16 = this.mCurrentDownloadSizeByte;
        if (j16 > 0) {
            long j17 = this.mTotalFileSizeByte;
            if (j17 > 0) {
                return (long) (((j16 * 1.0d) / j17) * this.mPlayerAdapter.getDurationMs());
            }
        }
        return this.mDownloadPlayableDurationMs;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getPlayerBufferedDurationMs() {
        return this.mPlayerAdapter.getPlayableDurationMs();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public ITPPlayerProxy getPlayerProxy() {
        return this.mPlayProxyManager;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(needWait = true)
    public int getPlayerType() {
        this.mLogger.info(LOG_API_CALL_PREFIX + "getPlayerType");
        return this.mPlayerAdapter.getPlayerType();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(needWait = true)
    public TPProgramInfo[] getProgramInfo() {
        this.mLogger.info(LOG_API_CALL_PREFIX + "getProgramInfo");
        return this.mPlayerAdapter.getProgramInfo();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(needWait = true)
    public long getPropertyLong(int i16) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "getPropertyLong, paramId:" + i16);
        try {
            return this.mPlayerAdapter.getPropertyLong(i16);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
            return 0L;
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(needWait = true)
    public String getPropertyString(int i16) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "getPropertyString, paramId:" + i16);
        try {
            return this.mPlayerAdapter.getPropertyString(i16);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
            return "";
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public ITPBusinessReportManager getReportManager() {
        TPReportManager tPReportManager = this.mReportManager;
        return tPReportManager == null ? this.mReportNonImplPlugin : tPReportManager;
    }

    public String getTag() {
        return this.mLogger.getTag();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(needWait = true)
    public TPTrackInfo[] getTrackInfo() {
        this.mLogger.info(LOG_API_CALL_PREFIX + "getTrackInfo");
        return this.mPlayerAdapter.getTrackInfo();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(needWait = true)
    public int getVideoHeight() {
        this.mLogger.info(LOG_API_CALL_PREFIX + "getVideoHeight");
        return this.mPlayerAdapter.getVideoHeight();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(needWait = true)
    public int getVideoWidth() {
        this.mLogger.info(LOG_API_CALL_PREFIX + "getVideoWidth");
        return this.mPlayerAdapter.getVideoWidth();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void pause() {
        this.mLogger.info(LOG_API_CALL_PREFIX + "pause");
        try {
            this.mPlayerAdapter.pause();
            pushEvent(106, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_START_TIME, Long.valueOf(System.currentTimeMillis())).build());
            this.mPlayProxyManager.setProxyPlayState(5);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void pauseDownload() {
        this.mLogger.info(LOG_API_CALL_PREFIX + "pauseDownload");
        try {
            this.mPlayerAdapter.setPlayerOptionalParam(new TPOptionalParam().buildLong(502, 0L));
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
        this.mPlayProxyManager.pauseDownload();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void prepareAsync() {
        String str = UUID.randomUUID().toString() + System.nanoTime() + "_" + TPPlayerConfig.getPlatform();
        handlePlayFlowEvent(1003);
        this.mLogger.info(LOG_API_CALL_PREFIX + "prepareAsync");
        TPReportManager tPReportManager = this.mReportManager;
        boolean zDoReportSampling = tPReportManager != null ? tPReportManager.doReportSampling() : true;
        TPReportController tPReportController = this.mReportController;
        if (tPReportController != null) {
            tPReportController.setReportToBeaconNeeded(zDoReportSampling);
        }
        try {
            this.mPlayProxyManager.resumeDownload();
            this.mPlayerAdapter.prepareAsync();
        } catch (RuntimeException e16) {
            this.mLogger.printException(e16);
        }
        publishPrepareEvent(str);
        try {
            pushEvent(102, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_START_TIME, Long.valueOf(System.currentTimeMillis())).put("url", this.mUrl).put(TPReportKeys.Common.COMMON_P2P, Boolean.valueOf(isUseProxyEnable())).put(TPReportKeys.Common.COMMON_FLOW_ID, str).build());
            notifyIsUseProxyInfo();
        } catch (Exception e17) {
            this.mLogger.printException(e17);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(needWait = true)
    public void release() {
        this.mLogger.info(LOG_API_CALL_PREFIX + "release");
        this.mPlayerAdapter.release();
        pushEvent(112, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_END_TIME, Long.valueOf(System.currentTimeMillis())).put(TPReportKeys.PlayerStep.PLAYER_REASON, 1).build());
        this.mPlayerListeners.clear();
        this.mPlayProxyManager.release();
        this.proxyTrackUrls.clear();
        ITPAssetResourceLoader iTPAssetResourceLoader = this.mAssetResourceLoader;
        if (iTPAssetResourceLoader != null) {
            iTPAssetResourceLoader.release();
            this.mAssetResourceLoader = null;
        }
        this.mDownloadPlayableDurationMs = -1L;
        this.mCurrentDownloadSizeByte = -1L;
        this.mTotalFileSizeByte = -1L;
        TPThreadPool.getInstance().recycle(this.mHandlerThread, this.mTransformCallbackHandler);
        this.mHandlerThread = null;
        this.mTransformCallbackHandler = null;
        this.mTPPluginManager.release();
        TPReportController tPReportController = this.mReportController;
        if (tPReportController != null) {
            tPReportController.release();
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(needWait = true)
    public void reset() {
        this.mLogger.info(LOG_API_CALL_PREFIX + "reset");
        if (this.mUsingDefaultLogContext) {
            this.mLogger.updateTaskId(String.valueOf(this.mPlayTaskId.incrementAndGet()));
            this.mPlayerAdapter.updateLoggerContext(this.mLogger.getTPLoggerContext());
            TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
            if (tPPlayerListeners != null) {
                tPPlayerListeners.updateTag(this.mLogger.getTPLoggerContext().getTag());
            }
        }
        try {
            this.mPlayerAdapter.reset();
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
        pushEvent(113, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_END_TIME, Long.valueOf(System.currentTimeMillis())).put(TPReportKeys.PlayerStep.PLAYER_REASON, 1).build());
        this.mPlayProxyManager.stopDownload();
        this.mProxyStatus = -1;
        this.proxyTrackUrls.clear();
        ITPAssetResourceLoader iTPAssetResourceLoader = this.mAssetResourceLoader;
        if (iTPAssetResourceLoader != null) {
            iTPAssetResourceLoader.reset();
        }
        EventHandler eventHandler = this.mTransformCallbackHandler;
        if (eventHandler != null) {
            eventHandler.removeCallbacksAndMessages(null);
        }
        this.mDownloadPlayableDurationMs = -1L;
        this.mCurrentDownloadSizeByte = -1L;
        this.mTotalFileSizeByte = -1L;
        this.mUseProxy = true;
        this.mEnableSuggestedBitrateCallback = false;
        this.mStartTimeMs = 0;
        this.mSkipEndTimeMs = 0;
        this.mUniqueIdToOpaqueMap.clear();
        this.mUniqueIdCounter = 0L;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void resumeDownload() {
        this.mLogger.info(LOG_API_CALL_PREFIX + "resumeDownload");
        this.mPlayProxyManager.resumeDownload();
        try {
            this.mPlayerAdapter.setPlayerOptionalParam(new TPOptionalParam().buildLong(502, 1L));
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void seekTo(int i16) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "seekTo, positionMs:" + i16);
        try {
            this.mPlayerAdapter.seekTo(i16);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
        this.mPlayProxyManager.setProxyPlayState(1);
        pushEvent(109, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_START_TIME, Long.valueOf(System.currentTimeMillis())).put(TPReportKeys.PlayerStep.PLAYER_FORMAT, 0).put(TPReportKeys.PlayerStep.PLAYER_SEEK_PRESENT_START_TIME, Long.valueOf(getCurrentPositionMs())).build());
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void selectProgram(int i16, long j16) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "selectProgram, programIndex:" + i16 + ", opaque:" + j16);
        try {
            this.mPlayerAdapter.selectProgram(i16, j16);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void selectTrack(int i16, long j16) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "selectTrack, trackIndex:" + i16 + ", opaque:" + j16);
        try {
            long jAssignUniqueIdForOpaque = assignUniqueIdForOpaque(j16, "selectTrack");
            TPTrackInfo[] trackInfo = this.mPlayerAdapter.getTrackInfo();
            if (trackInfo != null && trackInfo.length > i16) {
                pushEvent(122, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_CALLBACK_OPAQUE, Long.valueOf(jAssignUniqueIdForOpaque)).put(TPReportKeys.PlayerStep.PLAYER_SELECT_TRACK_TYPE, Integer.valueOf(trackInfo[i16].getTrackType())).put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, trackInfo[i16].getName()).put(TPReportKeys.PlayerStep.PLAYER_START_TIME, Long.valueOf(System.currentTimeMillis())).build());
            }
            this.mPlayerAdapter.selectTrack(i16, jAssignUniqueIdForOpaque);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(removeRepeat = true)
    public void setAudioGainRatio(float f16) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "setAudioGainRatio, gainRatio:" + f16);
        try {
            this.mPlayerAdapter.setAudioGainRatio(f16);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(removeRepeat = true)
    public void setAudioNormalizeVolumeParams(String str) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "setAudioNormalizeVolumeParams, audioNormalizeVolumeParams:" + str);
        try {
            this.mPlayerAdapter.setAudioNormalizeVolumeParams(str);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void setDataSource(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("error : setDataSource , param is invalid");
        }
        if (this.mPlayerAdapter.getCurrentState() != 1) {
            throw new IllegalStateException("error : setDataSource , state invalid. current state:" + this.mPlayerAdapter.getCurrentState());
        }
        publishSetDataSourceEvent(str, getUrlProtocolType(str), isUseProxyEnable());
        handlePlayFlowEvent(1000);
        this.mLogger.info(LOG_API_CALL_PREFIX + "setDataSource, url:" + str);
        this.mUrl = str;
        TPUrlDataSource tPUrlDataSource = new TPUrlDataSource(str);
        this.mLogger.info("handleSetDataSource originalUrl=" + str);
        if (isUseProxyEnable()) {
            tPUrlDataSource = this.mPlayProxyManager.startDownloadPlay(str, null);
            this.mLogger.info("handleSetDataSource selfPlayerUrl=" + tPUrlDataSource.getSelfPlayerUrl());
            this.mLogger.info("handleSetDataSource systemPlayerUrl=" + tPUrlDataSource.getSystemPlayerUrl());
        }
        this.mPlayerAdapter.setDataSource(tPUrlDataSource);
        handlePlayFlowEvent(1001);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(checkObj = true, removeRepeat = true)
    public void setLoopback(boolean z16) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "setLoopback, isLoopback:" + z16);
        try {
            this.mPlayerAdapter.setLoopback(z16);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnAudioFrameOutputListener(ITPPlayerListener.IOnAudioFrameOutputListener iOnAudioFrameOutputListener) {
        TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
        if (tPPlayerListeners != null) {
            tPPlayerListeners.setOnAudioPcmOutputListener(iOnAudioFrameOutputListener);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnAudioProcessFrameOutputListener(ITPPlayerListener.IOnAudioProcessFrameOutputListener iOnAudioProcessFrameOutputListener) {
        TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
        if (tPPlayerListeners != null) {
            tPPlayerListeners.setOnAudioProcessOutputListener(iOnAudioProcessFrameOutputListener);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnCompletionListener(ITPPlayerListener.IOnCompletionListener iOnCompletionListener) {
        TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
        if (tPPlayerListeners != null) {
            tPPlayerListeners.setOnCompletionListener(iOnCompletionListener);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnDemuxerListener(ITPPlayerListener.IOnDemuxerListener iOnDemuxerListener) {
        TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
        if (tPPlayerListeners != null) {
            tPPlayerListeners.setOnDemuxerListener(iOnDemuxerListener);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnDetailInfoListener(ITPPlayerListener.IOnDetailInfoListener iOnDetailInfoListener) {
        TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
        if (tPPlayerListeners != null) {
            tPPlayerListeners.setOnDetailInfoListener(iOnDetailInfoListener);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnErrorListener(ITPPlayerListener.IOnErrorListener iOnErrorListener) {
        TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
        if (tPPlayerListeners != null) {
            tPPlayerListeners.setOnErrorListener(iOnErrorListener);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnInfoListener(ITPPlayerListener.IOnInfoListener iOnInfoListener) {
        TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
        if (tPPlayerListeners != null) {
            tPPlayerListeners.setOnInfoListener(iOnInfoListener);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnPlayerStateChangeListener(ITPPlayerListener.IOnStateChangeListener iOnStateChangeListener) {
        TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
        if (tPPlayerListeners != null) {
            tPPlayerListeners.setOnPlayerStateChangeListener(iOnStateChangeListener);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnPreparedListener(ITPPlayerListener.IOnPreparedListener iOnPreparedListener) {
        TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
        if (tPPlayerListeners != null) {
            tPPlayerListeners.setOnPreparedListener(iOnPreparedListener);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnSeekCompleteListener(ITPPlayerListener.IOnSeekCompleteListener iOnSeekCompleteListener) {
        TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
        if (tPPlayerListeners != null) {
            tPPlayerListeners.setOnSeekCompleteListener(iOnSeekCompleteListener);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnStopAsyncCompleteListener(ITPPlayerListener.IOnStopAsyncCompleteListener iOnStopAsyncCompleteListener) {
        TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
        if (tPPlayerListeners != null) {
            tPPlayerListeners.setOnStopAsyncCompleteListener(iOnStopAsyncCompleteListener);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnSubtitleDataListener(ITPPlayerListener.IOnSubtitleDataListener iOnSubtitleDataListener) {
        TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
        if (tPPlayerListeners != null) {
            tPPlayerListeners.setOnSubtitleDataListener(iOnSubtitleDataListener);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnSubtitleFrameOutListener(ITPPlayerListener.IOnSubtitleFrameOutListener iOnSubtitleFrameOutListener) {
        TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
        if (tPPlayerListeners != null) {
            tPPlayerListeners.setOnSubtitleFrameOutListener(iOnSubtitleFrameOutListener);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnVideoFrameOutListener(ITPPlayerListener.IOnVideoFrameOutListener iOnVideoFrameOutListener) {
        TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
        if (tPPlayerListeners != null) {
            tPPlayerListeners.setOnVideoFrameOutListener(iOnVideoFrameOutListener);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnVideoProcessFrameOutputListener(ITPPlayerListener.IOnVideoProcessFrameOutputListener iOnVideoProcessFrameOutputListener) {
        TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
        if (tPPlayerListeners != null) {
            tPPlayerListeners.setOnVideoProcessOutputListener(iOnVideoProcessFrameOutputListener);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnVideoSizeChangedListener(ITPPlayerListener.IOnVideoSizeChangedListener iOnVideoSizeChangedListener) {
        TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
        if (tPPlayerListeners != null) {
            tPPlayerListeners.setOnVideoSizeChangedListener(iOnVideoSizeChangedListener);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(removeRepeat = true)
    public void setOutputMute(boolean z16) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "setOutputMute, isOutputMute:" + z16);
        try {
            this.mPlayerAdapter.setOutputMute(z16);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void setPlaySharpenSwitch() {
        this.mLogger.info(LOG_API_CALL_PREFIX + "setPlaySharpenSwitch");
        this.mPlayerAdapter.setPlaySharpenSwitch();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(removeRepeat = true)
    public void setPlaySpeedRatio(float f16) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "setPlaySpeedRatio, speedRatio:" + f16);
        try {
            this.mPlayProxyManager.setPlaySpeedRatio(f16);
            this.mPlayerAdapter.setPlaySpeedRatio(f16);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
        pushEvent(116, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Float.valueOf(f16)).build());
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(checkObj = true)
    public void setPlayerOptionalParam(TPOptionalParam tPOptionalParam) {
        if (tPOptionalParam.getParamType() == 7 && !TPOptionalParamObjectChecker.checkObjectType(tPOptionalParam.getKey(), tPOptionalParam.getParamObject().objectValue)) {
            this.mLogger.warn("set object param failed, optional id:" + tPOptionalParam.getKey());
            return;
        }
        setTPPlayerOptionalParam(tPOptionalParam);
        this.mPlayProxyManager.setPlayerOptionalParam(tPOptionalParam);
        try {
            this.mPlayerAdapter.setPlayerOptionalParam(tPOptionalParam);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void setRichMediaSynchronizer(ITPRichMediaSynchronizer iTPRichMediaSynchronizer) {
        this.mPlayerAdapter.setRichMediaSynchronizer(iTPRichMediaSynchronizer);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void setSurface(Surface surface) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "setSurface, surface:" + surface);
        try {
            this.mPlayerAdapter.setSurface(surface, 0);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "setSurfaceHolder, SurfaceHolder:" + surfaceHolder);
        try {
            this.mPlayerAdapter.setSurfaceHolder(surfaceHolder);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void setTPSurface(TPSurface tPSurface) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "setTPSurface, tpSurface:" + tPSurface);
        try {
            if (tPSurface instanceof TPSurface) {
                this.mPlayerAdapter.setSurface(tPSurface, 0);
            }
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(checkObj = true)
    public void setVideoInfo(TPVideoInfo tPVideoInfo) {
        if (tPVideoInfo != null) {
            try {
                updateStartAndSkipEndTimeMsForDownloadParam(tPVideoInfo, this.mStartTimeMs, this.mSkipEndTimeMs);
                this.mPlayProxyManager.setVideoInfo(tPVideoInfo);
                this.mPlayerAdapter.setVideoInfo(tPVideoInfo);
            } catch (Exception e16) {
                this.mLogger.printException(e16);
            }
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void start() {
        this.mLogger.info(LOG_API_CALL_PREFIX + "start");
        try {
            this.mPlayerAdapter.start();
            pushEvent(104, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_START_TIME, Long.valueOf(System.currentTimeMillis())).build());
            this.mPlayProxyManager.setProxyPlayState(0);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(needWait = true)
    public void stop() {
        this.mLogger.info(LOG_API_CALL_PREFIX + "stop");
        internalStop();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void stopAsync() {
        this.mLogger.info(LOG_API_CALL_PREFIX + "stopAsync");
        internalStop();
        handlePlayerCallback(280, 0, 0, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(checkObj = true, removeRepeat = true)
    public void switchDefinition(String str, long j16, TPVideoInfo tPVideoInfo) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "switchDefinition, defUrl:" + str + ", defID:" + j16);
        switchDefinition(str, j16, tPVideoInfo, 0);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void switchHdrModeWithSurface(Surface surface, int i16) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "switchHdrModeWithSurface, surface:" + surface);
        try {
            this.mPlayerAdapter.switchHdrModeWithSurface(surface, 0, i16);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void updateLoggerContext(TPLoggerContext tPLoggerContext) {
        if (tPLoggerContext != null) {
            this.mUsingDefaultLogContext = false;
            this.mLogger.updateContext(new TPLoggerContext(tPLoggerContext, TAG));
            this.mPlayerAdapter.updateLoggerContext(this.mLogger.getTPLoggerContext());
            TPPlayerListeners tPPlayerListeners = this.mPlayerListeners;
            if (tPPlayerListeners != null) {
                tPPlayerListeners.updateTag(this.mLogger.getTPLoggerContext().getTag());
            }
        }
    }

    public class EventHandler extends Handler {
        private TPPlayer mPlayer;

        public EventHandler(TPPlayer tPPlayer) {
            this.mPlayer = tPPlayer;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            TPPlayer.this.mLogger.debug("mTransformHandler msg : " + message.what);
            TPPlayerListeners tPPlayerListeners = TPPlayer.this.mPlayerListeners;
            if (tPPlayerListeners == null) {
            }
            int i16 = message.what;
            if (i16 == 257) {
                TPPlayer.this.mLogger.info("onPrepared");
                TPPlayer.this.onDetailInfo(1004);
                tPPlayerListeners.onPrepared(this.mPlayer);
                return;
            }
            if (i16 == TPPlayer.MSG_ON_PLAY_FLOW_EVENT) {
                TPPlayer.this.onPlayFlowEvent(message);
                return;
            }
            switch (i16) {
                case 260:
                    tPPlayerListeners.onCompletion(this.mPlayer);
                    break;
                case 261:
                    TPPlayer.this.onInfoToOnDetailInfo(message.arg1);
                    TPThreadSwitchCommons.TPSwitchCommonParams tPSwitchCommonParams = (TPThreadSwitchCommons.TPSwitchCommonParams) message.obj;
                    if (tPSwitchCommonParams != null) {
                        tPPlayerListeners.onInfo(this.mPlayer, message.arg1, tPSwitchCommonParams.arg1, tPSwitchCommonParams.arg2, tPSwitchCommonParams.extraObject);
                        break;
                    }
                    break;
                case TPPlayer.MSG_ON_ERROR /* 262 */:
                    TPThreadSwitchCommons.TPSwitchCommonParams tPSwitchCommonParams2 = (TPThreadSwitchCommons.TPSwitchCommonParams) message.obj;
                    if (tPSwitchCommonParams2 != null) {
                        tPPlayerListeners.onError(this.mPlayer, message.arg1, message.arg2, tPSwitchCommonParams2.arg1, tPSwitchCommonParams2.arg2);
                        break;
                    }
                    break;
                case 263:
                    tPPlayerListeners.onSeekComplete(this.mPlayer);
                    break;
                case 264:
                    TPThreadSwitchCommons.TPSwitchCommonParams tPSwitchCommonParams3 = (TPThreadSwitchCommons.TPSwitchCommonParams) message.obj;
                    if (tPSwitchCommonParams3 != null) {
                        tPPlayerListeners.onVideoSizeChanged(this.mPlayer, tPSwitchCommonParams3.arg1, tPSwitchCommonParams3.arg2);
                        break;
                    }
                    break;
                case TPPlayer.MSG_ON_SUBTITLE_DATA /* 265 */:
                    tPPlayerListeners.onSubtitleData(this.mPlayer, (TPSubtitleData) message.obj);
                    break;
                case TPPlayer.MSG_ON_VIDEOFRAMEOUT /* 266 */:
                    tPPlayerListeners.onVideoFrameOut(this.mPlayer, (TPVideoFrameBuffer) message.obj);
                    break;
                case TPPlayer.MSG_ON_AUDIOPCMOUT /* 267 */:
                    tPPlayerListeners.onAudioFrameOut(this.mPlayer, (TPAudioFrameBuffer) message.obj);
                    break;
                case TPPlayer.MSG_ON_PROXY_PLAYERROR /* 268 */:
                    tPPlayerListeners.onError(this.mPlayer, message.arg1, message.arg2, 0L, 0L);
                    break;
                case 269:
                    tPPlayerListeners.onInfo(this.mPlayer, 1002, message.arg1, message.arg2, message.obj);
                    break;
                case 270:
                    tPPlayerListeners.onInfo(this.mPlayer, 1003, message.arg1, message.arg2, message.obj);
                    break;
                case 271:
                    tPPlayerListeners.onInfo(this.mPlayer, 1001, message.arg1, message.arg2, message.obj);
                    break;
                case 272:
                    tPPlayerListeners.onInfo(this.mPlayer, 1004, message.arg1, message.arg2, message.obj);
                    break;
                case 273:
                    tPPlayerListeners.onInfo(this.mPlayer, 1005, message.arg1, message.arg2, message.obj);
                    break;
                case 274:
                    tPPlayerListeners.onInfo(this.mPlayer, 1006, message.arg1, message.arg2, message.obj);
                    break;
                case 275:
                    tPPlayerListeners.onInfo(this.mPlayer, 1007, message.arg1, message.arg2, message.obj);
                    break;
                case 276:
                    tPPlayerListeners.onInfo(this.mPlayer, 1008, message.arg1, message.arg2, message.obj);
                    break;
                case 277:
                    tPPlayerListeners.onStateChange(message.arg1, message.arg2);
                    break;
                case TPPlayer.MSG_ON_PROXY_SWITCH_DEFINITION /* 278 */:
                    if (TPPlayer.this.mPlayerAdapter != null) {
                        try {
                            TPPlayer.this.mPlayerAdapter.setPlayerOptionalParam(new TPOptionalParam().buildLong(8000, message.arg1));
                        } catch (IllegalStateException e16) {
                            TPPlayer.this.mLogger.printException(e16);
                        }
                    }
                    if (TPPlayer.this.mEnableSuggestedBitrateCallback) {
                        tPPlayerListeners.onInfo(this.mPlayer, 1010, message.arg1, message.arg2, message.obj);
                        break;
                    }
                    break;
                case TPPlayer.MSG_ON_SUBTITLE_FRAME_BUFFER /* 279 */:
                    tPPlayerListeners.onSubtitleFrameOut(this.mPlayer, (TPSubtitleFrameBuffer) message.obj);
                    break;
                case 280:
                    tPPlayerListeners.onStopAsyncComplete(this.mPlayer);
                    break;
                case TPPlayer.MSG_ON_PROXY_ABTEST_INFO /* 281 */:
                    tPPlayerListeners.onInfo(this.mPlayer, 1015, message.arg1, message.arg2, message.obj);
                    break;
                case TPPlayer.MSG_ON_RPOXY_M3U8_REFRESH /* 282 */:
                    TPPlayer.this.reopenPlayer();
                    break;
                case 283:
                    tPPlayerListeners.onInfo(this.mPlayer, 1016, message.arg1, message.arg2, message.obj);
                    break;
                case 284:
                    tPPlayerListeners.onInfo(this.mPlayer, 1017, message.arg1, message.arg2, message.obj);
                    break;
            }
        }

        public EventHandler(TPPlayer tPPlayer, Looper looper) {
            super(looper);
            this.mPlayer = tPPlayer;
        }
    }

    public TPPlayer(Context context, Looper looper) {
        this(context, looper, null);
    }

    public TPPlayer(Context context, Looper looper, Looper looper2) {
        this(context, looper, looper2, null);
    }

    public void onDetailInfo(@TPPlayerDetailInfo.TPPlayerDetailInfoType int i16) {
        onDetailInfo(new TPPlayerDetailInfo(i16));
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void addAudioTrackSource(String str, String str2, TPDownloadParamData tPDownloadParamData) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "addAudioTrackSource, url:" + str + ", name:" + str2 + ", downloadParamData:" + tPDownloadParamData);
        if (!TextUtils.isEmpty(str2) && TPCommonUtils.isUrl(str)) {
            try {
                ArrayList arrayList = new ArrayList();
                TPOptionalParam tPOptionalParam = new TPOptionalParam();
                if (tPDownloadParamData != null) {
                    tPOptionalParam.buildObject(0, tPDownloadParamData);
                }
                arrayList.add(tPOptionalParam);
                this.mPlayerAdapter.addAudioTrackSource(str, (tPDownloadParamData == null || tPDownloadParamData.getUrlCdnidHttpHeaderList() == null || tPDownloadParamData.getUrlCdnidHttpHeaderList().isEmpty()) ? null : tPDownloadParamData.getUrlCdnidHttpHeaderList().get(0), str2, arrayList);
                return;
            } catch (Exception e16) {
                this.mLogger.printException(e16);
                return;
            }
        }
        this.mLogger.error("handleAddAudioSource, illegal argument.");
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(checkObj = true)
    public void addSubtitleSource(String str, String str2, String str3, TPDownloadParamData tPDownloadParamData) {
        String strStartDownLoadTrackUrl;
        this.mLogger.info(LOG_API_CALL_PREFIX + "addSubtitleSource, url:" + str + ", name:" + str3 + ", downloadParamData:" + tPDownloadParamData);
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (isUseProxyEnable() && TPCommonUtils.isUrl(str)) {
                strStartDownLoadTrackUrl = this.mPlayProxyManager.startDownLoadTrackUrl(3, str, tPDownloadParamData);
                this.proxyTrackUrls.add(strStartDownLoadTrackUrl);
            } else {
                strStartDownLoadTrackUrl = str;
            }
            this.mPlayerAdapter.addSubtitleSource(strStartDownLoadTrackUrl, (tPDownloadParamData == null || tPDownloadParamData.getUrlCdnidHttpHeaderList() == null || tPDownloadParamData.getUrlCdnidHttpHeaderList().isEmpty()) ? null : tPDownloadParamData.getUrlCdnidHttpHeaderList().get(0), str2, str3);
            pushEvent(118, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_START_TIME, Long.valueOf(jCurrentTimeMillis)).put(TPReportKeys.PlayerStep.PLAYER_END_TIME, Long.valueOf(System.currentTimeMillis())).put("url", str).put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str3).build());
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(checkObj = true, removeRepeat = true)
    public void switchDefinition(String str, long j16, TPVideoInfo tPVideoInfo, Map<String, String> map) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "switchDefinition, defUrl:" + str + ", defID:" + j16 + ", videoInfo:" + tPVideoInfo + ", httpHeader:" + map);
        try {
            switchDefinition(str, j16, tPVideoInfo, map, 0);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    public TPPlayer(Context context, Looper looper, Looper looper2, TPLoggerContext tPLoggerContext) {
        TPLoggerContext tPLoggerContext2;
        this.mUrl = null;
        this.mUseProxy = true;
        this.mEnableSuggestedBitrateCallback = false;
        this.mProxyStatus = -1;
        this.mPlayTaskId = new AtomicInteger(1000);
        this.mUsingDefaultLogContext = false;
        this.mReportController = null;
        this.mUniqueIdToOpaqueMap = new HashMap();
        this.mUniqueIdCounter = 0L;
        if (tPLoggerContext != null) {
            tPLoggerContext2 = new TPLoggerContext(tPLoggerContext, TAG);
        } else {
            TPLoggerContext tPLoggerContext3 = new TPLoggerContext(TPLoggerContext.PREFIX_THUMB_PLAYER, String.valueOf(sLifeCycleId.incrementAndGet()), String.valueOf(this.mPlayTaskId.incrementAndGet()), TAG);
            this.mUsingDefaultLogContext = true;
            tPLoggerContext2 = tPLoggerContext3;
        }
        TPBaseLogger tPBaseLogger = new TPBaseLogger(tPLoggerContext2);
        this.mLogger = tPBaseLogger;
        tPBaseLogger.info("create TPPlayer");
        this.mTPContext = new TPContext(context.getApplicationContext());
        this.mTPPluginManager = new TPPluginManager();
        pushEvent(100, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_START_TIME, Long.valueOf(System.currentTimeMillis())).build());
        InnerPlayerListener innerPlayerListener = new InnerPlayerListener();
        this.mPlayerListeners = new TPPlayerListeners(this.mLogger.getTag());
        ITPPlayerAdapter iTPPlayerAdapterCreateTPPlayerAdapter = TPPlayerAdapterFactory.createTPPlayerAdapter(tPLoggerContext2, this.mTPContext);
        this.mPlayerAdapter = iTPPlayerAdapterCreateTPPlayerAdapter;
        iTPPlayerAdapterCreateTPPlayerAdapter.setOnPreparedListener(innerPlayerListener);
        iTPPlayerAdapterCreateTPPlayerAdapter.setOnCompletionListener(innerPlayerListener);
        iTPPlayerAdapterCreateTPPlayerAdapter.setOnInfoListener(innerPlayerListener);
        iTPPlayerAdapterCreateTPPlayerAdapter.setOnVideoSizeChangedListener(innerPlayerListener);
        iTPPlayerAdapterCreateTPPlayerAdapter.setOnErrorListener(innerPlayerListener);
        iTPPlayerAdapterCreateTPPlayerAdapter.setOnSeekCompleteListener(innerPlayerListener);
        iTPPlayerAdapterCreateTPPlayerAdapter.setOnVideoSizeChangedListener(innerPlayerListener);
        iTPPlayerAdapterCreateTPPlayerAdapter.setOnSubtitleDataListener(innerPlayerListener);
        iTPPlayerAdapterCreateTPPlayerAdapter.setOnSubtitleFrameOutListener(innerPlayerListener);
        iTPPlayerAdapterCreateTPPlayerAdapter.setOnAudioPcmOutputListener(innerPlayerListener);
        iTPPlayerAdapterCreateTPPlayerAdapter.setOnVideoFrameOutListener(innerPlayerListener);
        iTPPlayerAdapterCreateTPPlayerAdapter.setOnVideoProcessOutputListener(innerPlayerListener);
        iTPPlayerAdapterCreateTPPlayerAdapter.setOnAudioProcessOutputListener(innerPlayerListener);
        iTPPlayerAdapterCreateTPPlayerAdapter.setOnPlayerStateChangeListener(innerPlayerListener);
        iTPPlayerAdapterCreateTPPlayerAdapter.setOnDetailInfoListener(innerPlayerListener);
        iTPPlayerAdapterCreateTPPlayerAdapter.setOnDemuxerListener(innerPlayerListener);
        if (looper == null || looper == Looper.getMainLooper()) {
            HandlerThread handlerThreadObtainHandleThread = TPThreadPool.getInstance().obtainHandleThread("TP-workthread");
            this.mHandlerThread = handlerThreadObtainHandleThread;
            looper = handlerThreadObtainHandleThread.getLooper();
        }
        this.mThreadLooper = looper;
        if (looper2 == null) {
            if (Looper.myLooper() == null) {
                this.mTransformCallbackHandler = new EventHandler(this, this.mThreadLooper);
            } else {
                this.mTransformCallbackHandler = new EventHandler(this);
            }
        } else {
            this.mTransformCallbackHandler = new EventHandler(this, looper2);
        }
        pushEvent(101, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_END_TIME, Long.valueOf(System.currentTimeMillis())).build());
        ITPPlayManager iTPPlayManagerCreateDataTransportManager = TPDataTransportManagerFactory.createDataTransportManager(this.mThreadLooper, this.mTPContext);
        this.mPlayProxyManager = iTPPlayManagerCreateDataTransportManager;
        iTPPlayManagerCreateDataTransportManager.setPlayListener(innerPlayerListener);
        this.mTPPluginManager.addPlugin(new TPLogPlugin());
        this.proxyTrackUrls = new ArrayList<>();
        if (TPPlayerConfig.getNewReportEnable()) {
            TPReportController tPReportController = new TPReportController(this.mTPContext.getAppContext());
            this.mReportController = tPReportController;
            tPReportController.setPlayerInfoGetter(new TPPlayerInfoGetterImpl(iTPPlayerAdapterCreateTPPlayerAdapter));
            this.mReportController.init();
            this.mTPContext.getPlayerEventPublisher().addEventReceiver(this.mReportController);
        }
    }

    private void pushEvent(int i16) {
        pushEvent(i16, 0, 0, "", null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(checkObj = true, removeRepeat = true)
    public void setLoopback(boolean z16, long j16, long j17) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "setLoopback, isLoopback:" + z16 + ", loopStartPositionMs:" + j16 + ", loopEndPositionMs:" + j17);
        try {
            this.mPlayerAdapter.setLoopback(z16, j16, j17);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void setSurface(Surface surface, @TPCommonEnum.TPSurfaceType int i16) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "setSurface, surface:" + surface + ", type:" + i16);
        try {
            this.mPlayerAdapter.setSurface(surface, i16);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(checkObj = true, removeRepeat = true)
    public void switchDefinition(ITPMediaAsset iTPMediaAsset, long j16, TPVideoInfo tPVideoInfo) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "switchDefinition, mediaAsset:" + iTPMediaAsset + ", defID:" + j16 + ", videoInfo:" + tPVideoInfo);
        try {
            switchDefinition(iTPMediaAsset, j16, tPVideoInfo, 0);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void enableTPAssetResourceLoader(ITPAssetResourceLoader iTPAssetResourceLoader) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "enableTPAssetResourceLoader, assetResourceLoader:" + iTPAssetResourceLoader);
        if (iTPAssetResourceLoader != null) {
            this.mPlayProxyManager.setIsUseResourceLoader(true);
            ITPAssetResourceLoader iTPAssetResourceLoader2 = this.mAssetResourceLoader;
            if (iTPAssetResourceLoader2 != null) {
                iTPAssetResourceLoader2.release();
                this.mAssetResourceLoader = null;
            }
            this.mAssetResourceLoader = iTPAssetResourceLoader;
            return;
        }
        this.mPlayProxyManager.setIsUseResourceLoader(false);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(checkObj = true, removeRepeat = true)
    public void switchDefinition(String str, long j16, TPVideoInfo tPVideoInfo, int i16) {
        if (!validCallSwitchDef()) {
            this.mLogger.error("error : switchDefinition , state invalid");
        }
        this.mLogger.info(LOG_API_CALL_PREFIX + "switchDefinition, defUrl:" + str + ", defID:" + j16 + ", mode:" + i16);
        TPVideoInfo tPVideoInfoUpdateStartAndSkipEndTimeMsForDownloadParam = updateStartAndSkipEndTimeMsForDownloadParam(tPVideoInfo, (int) getCurrentPositionMs(), this.mSkipEndTimeMs);
        TPUrlDataSource tPUrlDataSource = new TPUrlDataSource(str);
        if (isUseProxyEnable()) {
            tPUrlDataSource = this.mPlayProxyManager.startSwitchDefTask(j16, str, tPVideoInfoUpdateStartAndSkipEndTimeMsForDownloadParam, null);
            this.mLogger.info("switchDefinition selfPlayerUrl=" + tPUrlDataSource.getSelfPlayerUrl());
            this.mLogger.info("switchDefinition systemPlayerUrl=" + tPUrlDataSource.getSystemPlayerUrl());
        }
        this.mLogger.info("switchDefinition, proxyUrl:" + str + ", defID:" + j16);
        try {
            this.mPlayerAdapter.updateVideoInfo(tPVideoInfoUpdateStartAndSkipEndTimeMsForDownloadParam);
            this.mPlayerAdapter.switchDefinition(tPUrlDataSource, i16, j16);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
        pushEvent(120, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, j16 + "").build());
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void seekTo(int i16, int i17) {
        this.mLogger.info(LOG_API_CALL_PREFIX + "seekTo, positionMs:" + i16 + ", mode:" + i17);
        try {
            if (i17 > 0) {
                this.mPlayerAdapter.seekTo(i16, i17);
            } else {
                this.mPlayerAdapter.seekTo(i16);
            }
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
        this.mPlayProxyManager.setProxyPlayState(1);
        pushEvent(109, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.PlayerStep.PLAYER_START_TIME, Long.valueOf(System.currentTimeMillis())).put(TPReportKeys.PlayerStep.PLAYER_FORMAT, 0).put(TPReportKeys.PlayerStep.PLAYER_SEEK_PRESENT_START_TIME, Long.valueOf(getCurrentPositionMs())).build());
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void setDataSource(String str, Map<String, String> map) {
        if (!TextUtils.isEmpty(str)) {
            if (this.mPlayerAdapter.getCurrentState() == 1) {
                publishSetDataSourceEvent(str, getUrlProtocolType(str), isUseProxyEnable());
                handlePlayFlowEvent(1000);
                this.mLogger.info(LOG_API_CALL_PREFIX + "setDataSource, url:" + str + ", httpHeader:" + map);
                this.mUrl = str;
                TPUrlDataSource tPUrlDataSource = new TPUrlDataSource(str);
                TPBaseLogger tPBaseLogger = this.mLogger;
                StringBuilder sb6 = new StringBuilder("handleSetDataSource originalUrl=");
                sb6.append(str);
                tPBaseLogger.info(sb6.toString());
                if (isUseProxyEnable()) {
                    tPUrlDataSource = this.mPlayProxyManager.startDownloadPlay(str, map);
                    this.mLogger.info("handleSetDataSource selfPlayerUrl=" + tPUrlDataSource.getSelfPlayerUrl());
                    this.mLogger.info("handleSetDataSource systemPlayerUrl=" + tPUrlDataSource.getSystemPlayerUrl());
                }
                this.mPlayerAdapter.setDataSource(tPUrlDataSource, map);
                handlePlayFlowEvent(1001);
                return;
            }
            throw new IllegalStateException("error : setDataSource , state invalid. current state:" + this.mPlayerAdapter.getCurrentState());
        }
        throw new IllegalArgumentException("error : setDataSource , param is invalid");
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(checkObj = true, removeRepeat = true)
    public void switchDefinition(String str, long j16, TPVideoInfo tPVideoInfo, Map<String, String> map, int i16) {
        if (validCallSwitchDef()) {
            this.mLogger.info(LOG_API_CALL_PREFIX + "switchDefinition, defUrl:" + str + ", defID:" + j16 + ", httpHeader:" + map + ", mode:" + i16);
            TPVideoInfo tPVideoInfoUpdateStartAndSkipEndTimeMsForDownloadParam = updateStartAndSkipEndTimeMsForDownloadParam(tPVideoInfo, (int) getCurrentPositionMs(), this.mSkipEndTimeMs);
            TPUrlDataSource tPUrlDataSource = new TPUrlDataSource(str);
            if (isUseProxyEnable()) {
                tPUrlDataSource = this.mPlayProxyManager.startSwitchDefTask(j16, str, tPVideoInfoUpdateStartAndSkipEndTimeMsForDownloadParam, map);
                this.mLogger.info("switchDefinition selfPlayerUrl=" + tPUrlDataSource.getSelfPlayerUrl());
                this.mLogger.info("switchDefinition systemPlayerUrl=" + tPUrlDataSource.getSystemPlayerUrl());
            }
            TPUrlDataSource tPUrlDataSource2 = tPUrlDataSource;
            this.mLogger.info("switchDefinition, proxyUrl:" + str + ", defID:" + j16 + ", httpHeader:" + map);
            try {
                this.mPlayerAdapter.updateVideoInfo(tPVideoInfoUpdateStartAndSkipEndTimeMsForDownloadParam);
                this.mPlayerAdapter.switchDefinition(tPUrlDataSource2, map, i16, j16);
            } catch (Exception e16) {
                this.mLogger.printException(e16);
            }
            pushEvent(120, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, j16 + "").build());
            return;
        }
        throw new IllegalStateException("error : switchDefinition , state invalid");
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void setDataSource(ParcelFileDescriptor parcelFileDescriptor) {
        if (parcelFileDescriptor != null) {
            if (this.mPlayerAdapter.getCurrentState() == 1) {
                publishSetDataSourceEvent("", 4, false);
                this.mLogger.info(LOG_API_CALL_PREFIX + "setDataSource, ParcelFileDescriptor");
                try {
                    this.mPlayerAdapter.setDataSource(parcelFileDescriptor);
                    return;
                } catch (IOException e16) {
                    this.mLogger.printException(e16);
                    return;
                } catch (SecurityException e17) {
                    this.mLogger.printException(e17);
                    return;
                }
            }
            throw new IllegalStateException("error : setDataSource , state invalid. current state:" + this.mPlayerAdapter.getCurrentState());
        }
        throw new IllegalArgumentException("error : setDataSource , param is null");
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch
    public void setDataSource(AssetFileDescriptor assetFileDescriptor) {
        if (assetFileDescriptor != null) {
            if (this.mPlayerAdapter.getCurrentState() == 1) {
                publishSetDataSourceEvent("", 4, false);
                this.mLogger.info(LOG_API_CALL_PREFIX + "setDataSource, AssetFileDescriptor");
                try {
                    this.mPlayerAdapter.setDataSource(assetFileDescriptor);
                    return;
                } catch (IOException e16) {
                    this.mLogger.printException(e16);
                    return;
                } catch (SecurityException e17) {
                    this.mLogger.printException(e17);
                    return;
                }
            }
            throw new IllegalStateException("error : setDataSource , state invalid. current state:" + this.mPlayerAdapter.getCurrentState());
        }
        throw new IllegalArgumentException("error : setDataSource , param is null");
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @TPThreadAnnotations.ThreadSwitch(checkObj = true, removeRepeat = true)
    public void switchDefinition(ITPMediaAsset iTPMediaAsset, long j16, TPVideoInfo tPVideoInfo, int i16) {
        if (validCallSwitchDef()) {
            this.mLogger.info(LOG_API_CALL_PREFIX + "switchDefinition, mediaAsset:" + iTPMediaAsset + ", defID:" + j16 + ", videoInfo:" + tPVideoInfo + ", mode:" + i16);
            TPVideoInfo tPVideoInfoUpdateStartAndSkipEndTimeMsForDownloadParam = updateStartAndSkipEndTimeMsForDownloadParam(tPVideoInfo, (int) getCurrentPositionMs(), this.mSkipEndTimeMs);
            if (isUseProxyEnable()) {
                iTPMediaAsset = this.mPlayProxyManager.startSwitchDefTaskByAsset(iTPMediaAsset, j16, tPVideoInfoUpdateStartAndSkipEndTimeMsForDownloadParam);
            }
            if (iTPMediaAsset != null) {
                this.mLogger.info("handleSwitchDef, proxyMediaAsset:" + iTPMediaAsset + ", defID:" + j16);
                try {
                    this.mPlayerAdapter.updateVideoInfo(tPVideoInfoUpdateStartAndSkipEndTimeMsForDownloadParam);
                    this.mPlayerAdapter.switchDefinition(iTPMediaAsset, 0, j16);
                } catch (Exception e16) {
                    this.mLogger.printException(e16);
                }
                pushEvent(120, 0, 0, null, new TPHashMapBuilder().put(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, j16 + "").build());
                return;
            }
            return;
        }
        throw new IllegalStateException("error : switchDefinition , state invalid");
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0021, code lost:
    
        if (r0.getDrmAllProperties().isEmpty() == false) goto L48;
     */
    @Override // com.tencent.thumbplayer.api.ITPPlayer
    @com.tencent.thumbplayer.utils.TPThreadAnnotations.ThreadSwitch
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setDataSource(com.tencent.thumbplayer.api.composition.ITPMediaAsset r4) {
        /*
            r3 = this;
            if (r4 == 0) goto Lc1
            boolean r0 = r4 instanceof com.tencent.thumbplayer.api.composition.ITPMediaDRMAsset
            if (r0 == 0) goto L2c
            java.lang.String r0 = r4.getUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L24
            r0 = r4
            com.tencent.thumbplayer.api.composition.ITPMediaDRMAsset r0 = (com.tencent.thumbplayer.api.composition.ITPMediaDRMAsset) r0
            java.util.Map r1 = r0.getDrmAllProperties()
            if (r1 == 0) goto L24
            java.util.Map r0 = r0.getDrmAllProperties()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L24
            goto L2c
        L24:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "error : setDataSource , drm asset url is null or drm property is null"
            r4.<init>(r0)
            throw r4
        L2c:
            com.tencent.thumbplayer.adapter.ITPPlayerAdapter r0 = r3.mPlayerAdapter
            int r0 = r0.getCurrentState()
            r1 = 1
            if (r0 != r1) goto La7
            java.lang.String r0 = r4.getUrl()
            java.lang.String r1 = r4.getUrl()
            int r1 = r3.getUrlProtocolType(r1)
            boolean r2 = r3.isUseProxyEnable()
            r3.publishSetDataSourceEvent(r0, r1, r2)
            r0 = 1000(0x3e8, float:1.401E-42)
            r3.handlePlayFlowEvent(r0)
            com.tencent.thumbplayer.log.TPBaseLogger r0 = r3.mLogger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = com.tencent.thumbplayer.tplayer.TPPlayer.LOG_API_CALL_PREFIX
            r1.append(r2)
            java.lang.String r2 = "setDataSource, ITPMediaAsset"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.info(r1)
            java.lang.String r0 = r4.getUrl()
            r3.mUrl = r0
            boolean r0 = r3.isUseProxyEnable()
            if (r0 == 0) goto L77
            com.tencent.thumbplayer.datatransport.ITPPlayManager r0 = r3.mPlayProxyManager
            com.tencent.thumbplayer.api.composition.ITPMediaAsset r4 = r0.startDownloadPlayByAsset(r4)
        L77:
            com.tencent.thumbplayer.log.TPBaseLogger r0 = r3.mLogger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "handleSetDataSource mediaAsset="
            r1.<init>(r2)
            java.lang.String r2 = r4.getUrl()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.info(r1)
            com.tencent.thumbplayer.adapter.ITPPlayerAdapter r0 = r3.mPlayerAdapter     // Catch: java.lang.SecurityException -> L94 java.io.IOException -> L9b
            r0.setDataSource(r4)     // Catch: java.lang.SecurityException -> L94 java.io.IOException -> L9b
            goto La1
        L94:
            r4 = move-exception
            com.tencent.thumbplayer.log.TPBaseLogger r0 = r3.mLogger
            r0.printException(r4)
            goto La1
        L9b:
            r4 = move-exception
            com.tencent.thumbplayer.log.TPBaseLogger r0 = r3.mLogger
            r0.printException(r4)
        La1:
            r4 = 1001(0x3e9, float:1.403E-42)
            r3.handlePlayFlowEvent(r4)
            return
        La7:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "error : setDataSource , state invalid. current state:"
            r0.<init>(r1)
            com.tencent.thumbplayer.adapter.ITPPlayerAdapter r1 = r3.mPlayerAdapter
            int r1 = r1.getCurrentState()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        Lc1:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "error : setDataSource , param is null"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.thumbplayer.tplayer.TPPlayer.setDataSource(com.tencent.thumbplayer.api.composition.ITPMediaAsset):void");
    }
}
