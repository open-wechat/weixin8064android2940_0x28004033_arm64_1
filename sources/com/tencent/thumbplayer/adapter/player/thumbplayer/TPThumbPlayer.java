package com.tencent.thumbplayer.adapter.player.thumbplayer;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.tencent.thumbplayer.adapter.TPPlayerBaseListeners;
import com.tencent.thumbplayer.adapter.player.ITPCapture;
import com.tencent.thumbplayer.adapter.player.ITPPlayerBase;
import com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener;
import com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayerUtils;
import com.tencent.thumbplayer.adapter.strategy.utils.TPNativeKeyMap;
import com.tencent.thumbplayer.adapter.strategy.utils.TPNativeKeyMapUtil;
import com.tencent.thumbplayer.api.TPAudioAttributes;
import com.tencent.thumbplayer.api.TPCaptureCallBack;
import com.tencent.thumbplayer.api.TPCaptureParams;
import com.tencent.thumbplayer.api.TPCommonEnum;
import com.tencent.thumbplayer.api.TPHlsTag;
import com.tencent.thumbplayer.api.TPJitterBufferConfig;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.api.TPPlayerMsg;
import com.tencent.thumbplayer.api.TPPostProcessFrameBuffer;
import com.tencent.thumbplayer.api.TPProgramInfo;
import com.tencent.thumbplayer.api.TPSubtitleData;
import com.tencent.thumbplayer.api.TPSubtitleRenderModel;
import com.tencent.thumbplayer.api.TPTrackInfo;
import com.tencent.thumbplayer.api.composition.ITPMediaAsset;
import com.tencent.thumbplayer.caputure.TPThumbCapture;
import com.tencent.thumbplayer.config.TPPlayerConfig;
import com.tencent.thumbplayer.core.common.TPAudioFrame;
import com.tencent.thumbplayer.core.common.TPDetailInfo;
import com.tencent.thumbplayer.core.common.TPGeneralError;
import com.tencent.thumbplayer.core.common.TPMediaTrackHlsTag;
import com.tencent.thumbplayer.core.common.TPMediaTrackInfo;
import com.tencent.thumbplayer.core.common.TPPostProcessFrame;
import com.tencent.thumbplayer.core.common.TPSubtitleFrame;
import com.tencent.thumbplayer.core.common.TPVideoFrame;
import com.tencent.thumbplayer.core.demuxer.ITPNativeDemuxerCallback;
import com.tencent.thumbplayer.core.demuxer.TPNativeRemoteSdpInfo;
import com.tencent.thumbplayer.core.imagegenerator.TPImageGeneratorParams;
import com.tencent.thumbplayer.core.player.ITPNativePlayerAudioFrameCallback;
import com.tencent.thumbplayer.core.player.ITPNativePlayerEventRecordCallback;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import com.tencent.thumbplayer.core.player.ITPNativePlayerPostProcessFrameCallback;
import com.tencent.thumbplayer.core.player.ITPNativePlayerSubtitleFrameCallback;
import com.tencent.thumbplayer.core.player.ITPNativePlayerVideoFrameCallback;
import com.tencent.thumbplayer.core.player.TPDynamicStatisticParams;
import com.tencent.thumbplayer.core.player.TPGeneralPlayFlowParams;
import com.tencent.thumbplayer.core.player.TPNativePlayer;
import com.tencent.thumbplayer.core.player.TPNativePlayerInitConfig;
import com.tencent.thumbplayer.core.player.TPNativePlayerProgramInfo;
import com.tencent.thumbplayer.log.TPBaseLogger;
import com.tencent.thumbplayer.log.TPLoggerContext;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListMap;

/* loaded from: classes15.dex */
public class TPThumbPlayer implements ITPPlayerBase {
    private static final int EVENT_MSG_ASYNC_CALL = 1;
    private static final int EVENT_MSG_ON_DETAIL_INFO = 5;
    private static final int EVENT_MSG_ON_ERROR = 4;
    private static final int EVENT_MSG_ON_INFO_LONG = 2;
    private static final int EVENT_MSG_ON_INFO_OBJECT = 3;
    private static final String TAG = "TPThumbPlayer";
    static final Set<Integer> sVerboseObjectInfoTypes = new HashSet<Integer>() { // from class: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer.9
        public AnonymousClass9() {
            add(503);
        }
    };
    private EventHandler mEventHandler;
    private ITPCapture mImageGenerator;
    private TPBaseLogger mLogger;
    private TPNativePlayerInitConfig mNativeInitConfig;
    private TPNativePlayer mPlayer;
    private TPPlayerBaseListeners mPlayerListenerReps;
    private TPSubtitleData mSubtitleData = new TPSubtitleData();
    private ITPNativePlayerMessageCallback mNativeMessageCallback = new ITPNativePlayerMessageCallback() { // from class: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer.2
        public AnonymousClass2() {
        }

        private void sendMessage(int i16, Object obj) {
            if (TPThumbPlayer.this.mEventHandler != null) {
                Message.obtain(TPThumbPlayer.this.mEventHandler, i16, obj).sendToTarget();
            }
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback
        public void onASyncCallResult(int i16, long j16, int i17, int i18) {
            TPThumbPlayer.this.mLogger.info("onASyncCallResult, callType:" + i16 + ", opaque:" + j16 + ", errorType:" + i17 + ", errorCode:" + i18);
            OnASyncCallResultInfo onASyncCallResultInfo = new OnASyncCallResultInfo();
            onASyncCallResultInfo.callType = i16;
            onASyncCallResultInfo.opaque = j16;
            onASyncCallResultInfo.errorType = i17;
            onASyncCallResultInfo.errorCode = i18;
            sendMessage(1, onASyncCallResultInfo);
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback
        public void onDetailInfo(TPDetailInfo tPDetailInfo) {
            TPThumbPlayer.this.mLogger.info("onDetailInfo, type:" + tPDetailInfo.type + ", time:" + tPDetailInfo.timeSince1970Us);
            sendMessage(5, tPDetailInfo);
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback
        public void onError(int i16, int i17) {
            TPThumbPlayer.this.mLogger.info("onError, msgType:" + i16 + ", errorCode:" + i17);
            OnErrorInfo onErrorInfo = new OnErrorInfo();
            onErrorInfo.msgType = i16;
            onErrorInfo.errorCode = i17;
            sendMessage(4, onErrorInfo);
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback
        public void onInfoLong(int i16, long j16, long j17) {
            TPThumbPlayer.this.mLogger.info("onInfoLong, infoType:" + i16 + ", lParam1:" + j16 + ", lParam2:" + j17);
            if (i16 == 253) {
                TPDrmCapability.addDRMBlacklist(TPNativeKeyMapUtil.toTPIntValue(TPNativeKeyMap.MapDrmType.class, (int) j16));
                return;
            }
            OnInfoLongInfo onInfoLongInfo = new OnInfoLongInfo();
            onInfoLongInfo.infoType = i16;
            onInfoLongInfo.lParam1 = j16;
            onInfoLongInfo.lParam2 = j17;
            sendMessage(2, onInfoLongInfo);
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback
        public void onInfoObject(int i16, Object obj) {
            if (!TPThumbPlayer.this.isObjectInfoTypeVerbose(i16)) {
                TPThumbPlayer.this.mLogger.info("onInfoObject, infoType:" + i16 + ", objParam:" + obj);
            }
            OnInfoObjectInfo onInfoObjectInfo = new OnInfoObjectInfo();
            onInfoObjectInfo.infoType = i16;
            onInfoObjectInfo.objParam = obj;
            sendMessage(3, onInfoObjectInfo);
        }
    };
    private ITPNativePlayerAudioFrameCallback mNativeAudioFrameCallback = new ITPNativePlayerAudioFrameCallback() { // from class: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer.3
        public AnonymousClass3() {
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerAudioFrameCallback
        public void onAudioFrame(TPAudioFrame tPAudioFrame, int i16) {
            TPThumbPlayer.this.mPlayerListenerReps.onAudioPcmOut(TPThumbPlayerUtils.convert2TPAudioFrameBuffer(tPAudioFrame));
        }
    };
    private ITPNativePlayerVideoFrameCallback mNativeVideoFrameCallback = new ITPNativePlayerVideoFrameCallback() { // from class: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer.4
        public AnonymousClass4() {
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerVideoFrameCallback
        public void onVideoFrame(TPVideoFrame tPVideoFrame, int i16) {
            TPThumbPlayer.this.mPlayerListenerReps.onVideoFrameOut(TPThumbPlayerUtils.convert2TPVideoFrameBuffer(tPVideoFrame));
        }
    };
    private ITPNativePlayerSubtitleFrameCallback mNativeSubtitleFrameCallback = new ITPNativePlayerSubtitleFrameCallback() { // from class: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer.5
        public AnonymousClass5() {
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerSubtitleFrameCallback
        public void onSubtitleFrame(TPSubtitleFrame tPSubtitleFrame, int i16) {
            TPThumbPlayer.this.mPlayerListenerReps.onSubtitleFrameOut(TPThumbPlayerUtils.convert2TPSubtitleFrameBuffer(tPSubtitleFrame));
        }
    };
    private ITPNativePlayerPostProcessFrameCallback mNativePostProcessFrameCallback = new ITPNativePlayerPostProcessFrameCallback() { // from class: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer.6
        public AnonymousClass6() {
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerPostProcessFrameCallback
        public TPPostProcessFrame onPostProcessFrame(TPPostProcessFrame tPPostProcessFrame, int i16) {
            TPPostProcessFrameBuffer tPPostProcessFrameBufferConvert2TPPostProcessFrameBuffer = TPThumbPlayerUtils.convert2TPPostProcessFrameBuffer(tPPostProcessFrame);
            tPPostProcessFrameBufferConvert2TPPostProcessFrameBuffer.eventFlag = i16;
            int i17 = tPPostProcessFrame.mediaType;
            if (i17 == 0) {
                return TPThumbPlayerUtils.convert2TPPostProcessFrame(TPThumbPlayer.this.mPlayerListenerReps.onVideoProcessFrameOut(tPPostProcessFrameBufferConvert2TPPostProcessFrameBuffer));
            }
            if (i17 == 1) {
                return TPThumbPlayerUtils.convert2TPPostProcessFrame(TPThumbPlayer.this.mPlayerListenerReps.onAudioProcessFrameOut(tPPostProcessFrameBufferConvert2TPPostProcessFrameBuffer));
            }
            return null;
        }
    };
    private ITPNativeDemuxerCallback mNativeDemuxerCallback = new ITPNativeDemuxerCallback() { // from class: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer.7
        public AnonymousClass7() {
        }

        @Override // com.tencent.thumbplayer.core.demuxer.ITPNativeDemuxerCallback
        public TPNativeRemoteSdpInfo onSdpExchange(String str, int i16) {
            return TPThumbPlayerUtils.convert2TPNativeRemoteSdpInfo(TPThumbPlayer.this.mPlayerListenerReps.onSdpExchange(str, i16));
        }
    };
    private ITPNativePlayerEventRecordCallback mNativeEventRecordCallback = new ITPNativePlayerEventRecordCallback() { // from class: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer.8
        public AnonymousClass8() {
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerEventRecordCallback
        public void onDrmInfo(TPGeneralPlayFlowParams.TPPlayerDrmParams tPPlayerDrmParams) {
            if (tPPlayerDrmParams == null) {
                TPThumbPlayer.this.mLogger.error("Native DrmInfo is null!");
                return;
            }
            TPThumbPlayer.this.mLogger.info("onDrmInfo");
            TPThumbPlayer.this.mPlayerListenerReps.onDrmInfo(TPThumbPlayerUtils.convert2TPDrmInfo(tPPlayerDrmParams));
        }
    };

    /* renamed from: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer$1 */
    /* loaded from: classes14.dex */
    public class AnonymousClass1 extends TPBaseLogger {
        public AnonymousClass1(TPLoggerContext tPLoggerContext, String str) {
            super(tPLoggerContext, str);
        }

        @Override // com.tencent.thumbplayer.log.TPBaseLogger, com.tencent.thumbplayer.log.ITPLogger
        public void error(String str) {
            super.error("tp@" + TPThumbPlayer.this.hashCode() + " " + str);
        }

        @Override // com.tencent.thumbplayer.log.TPBaseLogger, com.tencent.thumbplayer.log.ITPLogger
        public void info(String str) {
            super.info("tp@" + TPThumbPlayer.this.hashCode() + " " + str);
        }

        @Override // com.tencent.thumbplayer.log.TPBaseLogger, com.tencent.thumbplayer.log.ITPLogger
        public void warn(String str) {
            super.warn("tp@" + TPThumbPlayer.this.hashCode() + " " + str);
        }
    }

    /* renamed from: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer$2 */
    public class AnonymousClass2 implements ITPNativePlayerMessageCallback {
        public AnonymousClass2() {
        }

        private void sendMessage(int i16, Object obj) {
            if (TPThumbPlayer.this.mEventHandler != null) {
                Message.obtain(TPThumbPlayer.this.mEventHandler, i16, obj).sendToTarget();
            }
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback
        public void onASyncCallResult(int i16, long j16, int i17, int i18) {
            TPThumbPlayer.this.mLogger.info("onASyncCallResult, callType:" + i16 + ", opaque:" + j16 + ", errorType:" + i17 + ", errorCode:" + i18);
            OnASyncCallResultInfo onASyncCallResultInfo = new OnASyncCallResultInfo();
            onASyncCallResultInfo.callType = i16;
            onASyncCallResultInfo.opaque = j16;
            onASyncCallResultInfo.errorType = i17;
            onASyncCallResultInfo.errorCode = i18;
            sendMessage(1, onASyncCallResultInfo);
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback
        public void onDetailInfo(TPDetailInfo tPDetailInfo) {
            TPThumbPlayer.this.mLogger.info("onDetailInfo, type:" + tPDetailInfo.type + ", time:" + tPDetailInfo.timeSince1970Us);
            sendMessage(5, tPDetailInfo);
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback
        public void onError(int i16, int i17) {
            TPThumbPlayer.this.mLogger.info("onError, msgType:" + i16 + ", errorCode:" + i17);
            OnErrorInfo onErrorInfo = new OnErrorInfo();
            onErrorInfo.msgType = i16;
            onErrorInfo.errorCode = i17;
            sendMessage(4, onErrorInfo);
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback
        public void onInfoLong(int i16, long j16, long j17) {
            TPThumbPlayer.this.mLogger.info("onInfoLong, infoType:" + i16 + ", lParam1:" + j16 + ", lParam2:" + j17);
            if (i16 == 253) {
                TPDrmCapability.addDRMBlacklist(TPNativeKeyMapUtil.toTPIntValue(TPNativeKeyMap.MapDrmType.class, (int) j16));
                return;
            }
            OnInfoLongInfo onInfoLongInfo = new OnInfoLongInfo();
            onInfoLongInfo.infoType = i16;
            onInfoLongInfo.lParam1 = j16;
            onInfoLongInfo.lParam2 = j17;
            sendMessage(2, onInfoLongInfo);
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback
        public void onInfoObject(int i16, Object obj) {
            if (!TPThumbPlayer.this.isObjectInfoTypeVerbose(i16)) {
                TPThumbPlayer.this.mLogger.info("onInfoObject, infoType:" + i16 + ", objParam:" + obj);
            }
            OnInfoObjectInfo onInfoObjectInfo = new OnInfoObjectInfo();
            onInfoObjectInfo.infoType = i16;
            onInfoObjectInfo.objParam = obj;
            sendMessage(3, onInfoObjectInfo);
        }
    }

    /* renamed from: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer$3 */
    public class AnonymousClass3 implements ITPNativePlayerAudioFrameCallback {
        public AnonymousClass3() {
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerAudioFrameCallback
        public void onAudioFrame(TPAudioFrame tPAudioFrame, int i16) {
            TPThumbPlayer.this.mPlayerListenerReps.onAudioPcmOut(TPThumbPlayerUtils.convert2TPAudioFrameBuffer(tPAudioFrame));
        }
    }

    /* renamed from: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer$4 */
    public class AnonymousClass4 implements ITPNativePlayerVideoFrameCallback {
        public AnonymousClass4() {
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerVideoFrameCallback
        public void onVideoFrame(TPVideoFrame tPVideoFrame, int i16) {
            TPThumbPlayer.this.mPlayerListenerReps.onVideoFrameOut(TPThumbPlayerUtils.convert2TPVideoFrameBuffer(tPVideoFrame));
        }
    }

    /* renamed from: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer$5 */
    public class AnonymousClass5 implements ITPNativePlayerSubtitleFrameCallback {
        public AnonymousClass5() {
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerSubtitleFrameCallback
        public void onSubtitleFrame(TPSubtitleFrame tPSubtitleFrame, int i16) {
            TPThumbPlayer.this.mPlayerListenerReps.onSubtitleFrameOut(TPThumbPlayerUtils.convert2TPSubtitleFrameBuffer(tPSubtitleFrame));
        }
    }

    /* renamed from: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer$6 */
    public class AnonymousClass6 implements ITPNativePlayerPostProcessFrameCallback {
        public AnonymousClass6() {
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerPostProcessFrameCallback
        public TPPostProcessFrame onPostProcessFrame(TPPostProcessFrame tPPostProcessFrame, int i16) {
            TPPostProcessFrameBuffer tPPostProcessFrameBufferConvert2TPPostProcessFrameBuffer = TPThumbPlayerUtils.convert2TPPostProcessFrameBuffer(tPPostProcessFrame);
            tPPostProcessFrameBufferConvert2TPPostProcessFrameBuffer.eventFlag = i16;
            int i17 = tPPostProcessFrame.mediaType;
            if (i17 == 0) {
                return TPThumbPlayerUtils.convert2TPPostProcessFrame(TPThumbPlayer.this.mPlayerListenerReps.onVideoProcessFrameOut(tPPostProcessFrameBufferConvert2TPPostProcessFrameBuffer));
            }
            if (i17 == 1) {
                return TPThumbPlayerUtils.convert2TPPostProcessFrame(TPThumbPlayer.this.mPlayerListenerReps.onAudioProcessFrameOut(tPPostProcessFrameBufferConvert2TPPostProcessFrameBuffer));
            }
            return null;
        }
    }

    /* renamed from: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer$7 */
    public class AnonymousClass7 implements ITPNativeDemuxerCallback {
        public AnonymousClass7() {
        }

        @Override // com.tencent.thumbplayer.core.demuxer.ITPNativeDemuxerCallback
        public TPNativeRemoteSdpInfo onSdpExchange(String str, int i16) {
            return TPThumbPlayerUtils.convert2TPNativeRemoteSdpInfo(TPThumbPlayer.this.mPlayerListenerReps.onSdpExchange(str, i16));
        }
    }

    /* renamed from: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer$8 */
    public class AnonymousClass8 implements ITPNativePlayerEventRecordCallback {
        public AnonymousClass8() {
        }

        @Override // com.tencent.thumbplayer.core.player.ITPNativePlayerEventRecordCallback
        public void onDrmInfo(TPGeneralPlayFlowParams.TPPlayerDrmParams tPPlayerDrmParams) {
            if (tPPlayerDrmParams == null) {
                TPThumbPlayer.this.mLogger.error("Native DrmInfo is null!");
                return;
            }
            TPThumbPlayer.this.mLogger.info("onDrmInfo");
            TPThumbPlayer.this.mPlayerListenerReps.onDrmInfo(TPThumbPlayerUtils.convert2TPDrmInfo(tPPlayerDrmParams));
        }
    }

    /* renamed from: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer$9 */
    /* loaded from: classes11.dex */
    public class AnonymousClass9 extends HashSet<Integer> {
        public AnonymousClass9() {
            add(503);
        }
    }

    public class EventHandler extends Handler {
        private WeakReference<TPThumbPlayer> mWeakRef;

        public EventHandler(Looper looper, TPThumbPlayer tPThumbPlayer) {
            super(looper);
            this.mWeakRef = new WeakReference<>(tPThumbPlayer);
        }

        private void handleOnAsyncCallResult(OnASyncCallResultInfo onASyncCallResultInfo) {
            int i16 = onASyncCallResultInfo.callType;
            if (i16 == 1) {
                TPThumbPlayer.this.handleOnPrepared();
            } else if (i16 != 2) {
                TPThumbPlayer.this.handleCommonASyncCallResult(onASyncCallResultInfo);
            } else {
                TPThumbPlayer.this.handleOnSeekComplete();
            }
        }

        private void handleOnDetailInfo(TPDetailInfo tPDetailInfo) {
            TPThumbPlayer.this.mPlayerListenerReps.onDetailInfo(TPThumbPlayerUtils.convert2TPPlayerDetailInfo(tPDetailInfo));
        }

        private void handleOnError(@TPCommonEnum.NativeErrorType int i16, int i17) {
            TPThumbPlayer.this.mPlayerListenerReps.onError(TPNativeKeyMapUtil.toTPIntValue(TPNativeKeyMap.MapErrorType.class, i16), i17, 0L, 0L);
        }

        private void handleOnInfoLong(OnInfoLongInfo onInfoLongInfo) {
            int i16 = onInfoLongInfo.infoType;
            if (i16 == 154) {
                TPThumbPlayer.this.handleOnComplete();
            } else if (i16 != 250) {
                TPThumbPlayer.this.handleOnInfoLongNoConvertToListener(i16, onInfoLongInfo);
            } else {
                TPThumbPlayer.this.handleOnVideoSizeChanged(onInfoLongInfo.lParam1, onInfoLongInfo.lParam2);
            }
        }

        private void handleOnInfoObject(OnInfoObjectInfo onInfoObjectInfo) {
            int i16 = onInfoObjectInfo.infoType;
            if (i16 != 502) {
                TPThumbPlayer.this.handleOnInfoObjectNoConvertToListener(i16, onInfoObjectInfo);
            } else if (onInfoObjectInfo.objParam instanceof String) {
                TPThumbPlayer.this.mSubtitleData.subtitleData = (String) onInfoObjectInfo.objParam;
                TPThumbPlayer.this.mPlayerListenerReps.onSubtitleData(TPThumbPlayer.this.mSubtitleData);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.mWeakRef.get() == null) {
                TPThumbPlayer.this.mLogger.error("mWeakRef is null");
                return;
            }
            int i16 = message.what;
            if (i16 == 1) {
                handleOnAsyncCallResult((OnASyncCallResultInfo) message.obj);
                return;
            }
            if (i16 == 2) {
                handleOnInfoLong((OnInfoLongInfo) message.obj);
                return;
            }
            if (i16 == 3) {
                handleOnInfoObject((OnInfoObjectInfo) message.obj);
                return;
            }
            if (i16 == 4) {
                OnErrorInfo onErrorInfo = (OnErrorInfo) message.obj;
                handleOnError(onErrorInfo.msgType, onErrorInfo.errorCode);
            } else {
                if (i16 == 5) {
                    handleOnDetailInfo((TPDetailInfo) message.obj);
                    return;
                }
                TPThumbPlayer.this.mLogger.warn("message :" + message.what + "  not recognition");
            }
        }
    }

    public static class OnASyncCallResultInfo {

        @TPCommonEnum.NativeMsgInfo
        int callType;
        int errorCode;
        int errorType;
        long opaque;
    }

    public static class OnErrorInfo {
        int errorCode;
        int msgType;
    }

    public static class OnInfoLongInfo {
        int infoType;
        long lParam1;
        long lParam2;
    }

    public static class OnInfoObjectInfo {
        int infoType;
        Object objParam;
    }

    public TPThumbPlayer(Context context, TPLoggerContext tPLoggerContext) {
        this.mLogger = new TPBaseLogger(tPLoggerContext, TAG) { // from class: com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayer.1
            public AnonymousClass1(TPLoggerContext tPLoggerContext2, String str) {
                super(tPLoggerContext2, str);
            }

            @Override // com.tencent.thumbplayer.log.TPBaseLogger, com.tencent.thumbplayer.log.ITPLogger
            public void error(String str) {
                super.error("tp@" + TPThumbPlayer.this.hashCode() + " " + str);
            }

            @Override // com.tencent.thumbplayer.log.TPBaseLogger, com.tencent.thumbplayer.log.ITPLogger
            public void info(String str) {
                super.info("tp@" + TPThumbPlayer.this.hashCode() + " " + str);
            }

            @Override // com.tencent.thumbplayer.log.TPBaseLogger, com.tencent.thumbplayer.log.ITPLogger
            public void warn(String str) {
                super.warn("tp@" + TPThumbPlayer.this.hashCode() + " " + str);
            }
        };
        TPNativePlayer tPNativePlayer = new TPNativePlayer(context);
        this.mPlayer = tPNativePlayer;
        tPNativePlayer.setMessageCallback(this.mNativeMessageCallback);
        this.mPlayer.setAudioFrameCallback(this.mNativeAudioFrameCallback);
        this.mPlayer.setVideoFrameCallback(this.mNativeVideoFrameCallback);
        this.mPlayer.setSubtitleFrameCallback(this.mNativeSubtitleFrameCallback);
        this.mPlayer.setPostProcessFrameCallback(this.mNativePostProcessFrameCallback);
        this.mPlayer.setDemuxerCallback(this.mNativeDemuxerCallback);
        this.mPlayer.setEventRecordCallback(this.mNativeEventRecordCallback);
        this.mNativeInitConfig = new TPNativePlayerInitConfig();
        this.mPlayerListenerReps = new TPPlayerBaseListeners(this.mLogger.getTag());
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            this.mEventHandler = new EventHandler(looperMyLooper, this);
        } else {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                this.mEventHandler = new EventHandler(mainLooper, this);
            } else {
                this.mEventHandler = null;
            }
        }
        ConcurrentSkipListMap<Integer, TPThumbPlayerTracker> concurrentSkipListMap = TPThumbPlayerTracker.stackMap;
        if (concurrentSkipListMap.size() > 100) {
            concurrentSkipListMap.remove(concurrentSkipListMap.firstEntry().getKey());
        }
        String stack = tPLoggerContext2.getStack();
        String commentScene = tPLoggerContext2.getCommentScene();
        int iHashCode = hashCode();
        concurrentSkipListMap.put(Integer.valueOf(iHashCode), new TPThumbPlayerTracker(iHashCode, this, commentScene, stack));
        TPBaseLogger tPBaseLogger = this.mLogger;
        StringBuilder sb6 = new StringBuilder("enableStackTrace add:");
        sb6.append(iHashCode);
        sb6.append(" size:");
        sb6.append(concurrentSkipListMap.size());
        sb6.append(" scene:");
        sb6.append(commentScene);
        sb6.append(" stack:");
        sb6.append(TPPlayerConfig.enableStackTrace ? stack : "disabled");
        tPBaseLogger.warn(sb6.toString());
    }

    public void handleCommonASyncCallResult(OnASyncCallResultInfo onASyncCallResultInfo) {
        this.mPlayerListenerReps.onInfo(TPNativeKeyMapUtil.toTPIntValue(TPNativeKeyMap.MapMsgInfo.class, onASyncCallResultInfo.callType), onASyncCallResultInfo.errorType, onASyncCallResultInfo.errorCode, Long.valueOf(onASyncCallResultInfo.opaque));
    }

    public void handleOnComplete() {
        this.mPlayerListenerReps.onCompletion();
    }

    public void handleOnInfoLongNoConvertToListener(@TPCommonEnum.NativeErrorType int i16, OnInfoLongInfo onInfoLongInfo) {
        int tPIntValue;
        long j16;
        int tPIntValue2 = TPNativeKeyMapUtil.toTPIntValue(TPNativeKeyMap.MapMsgInfo.class, i16);
        if (tPIntValue2 < 0) {
            this.mLogger.warn("msgType:" + i16 + ", cannot convert to thumbPlayer Info");
            return;
        }
        long j17 = onInfoLongInfo.lParam1;
        long j18 = onInfoLongInfo.lParam2;
        if (tPIntValue2 == 203) {
            tPIntValue = TPNativeKeyMapUtil.toTPIntValue(TPNativeKeyMap.MapAudioDecoderType.class, (int) j17);
        } else {
            if (tPIntValue2 != 204) {
                this.mLogger.warn("unhandled thumbPlayerInfo=" + tPIntValue2);
                j16 = j17;
                this.mPlayerListenerReps.onInfo(tPIntValue2, j16, j18, null);
            }
            tPIntValue = TPNativeKeyMapUtil.toTPIntValue(TPNativeKeyMap.MapVideoDecoderType.class, (int) j17);
        }
        j16 = tPIntValue;
        this.mPlayerListenerReps.onInfo(tPIntValue2, j16, j18, null);
    }

    public void handleOnInfoObjectNoConvertToListener(@TPCommonEnum.NativeMsgInfo int i16, OnInfoObjectInfo onInfoObjectInfo) {
        Object obj;
        Object objConvert2TPVideoCropInfo;
        Object obj2;
        int tPIntValue = TPNativeKeyMapUtil.toTPIntValue(TPNativeKeyMap.MapMsgInfo.class, i16);
        if (tPIntValue < 0 || (obj = onInfoObjectInfo.objParam) == null) {
            this.mLogger.warn("msgType:" + i16 + ", cannot convert to thumbPlayer Info");
            return;
        }
        if (tPIntValue != 500) {
            if (tPIntValue == 602) {
                if (obj != null) {
                    objConvert2TPVideoCropInfo = TPThumbPlayerUtils.convert2TPBufferDurationInfo((ITPNativePlayerMessageCallback.BufferDurationInfo) obj);
                }
                obj2 = obj;
            } else if (tPIntValue == 502) {
                objConvert2TPVideoCropInfo = TPThumbPlayerUtils.convert2TPMediaCodecInfo((ITPNativePlayerMessageCallback.MediaCodecInfo) obj);
            } else if (tPIntValue == 503) {
                if (obj != null) {
                    objConvert2TPVideoCropInfo = TPThumbPlayerUtils.convert2TPVideoSeiInfo((ITPNativePlayerMessageCallback.VideoSeiInfo) obj);
                }
                obj2 = obj;
            } else if (tPIntValue != 505) {
                if (tPIntValue == 506) {
                    obj = (String) obj;
                    this.mLogger.info("TP_PLAYER_INFO_OBJECT_SUBTITLE_NOTE:" + obj);
                }
                obj2 = obj;
            } else {
                objConvert2TPVideoCropInfo = TPThumbPlayerUtils.convert2TPMediaDrmInfo((ITPNativePlayerMessageCallback.MediaDrmInfo) obj);
            }
            this.mPlayerListenerReps.onInfo(tPIntValue, 0L, 0L, obj2);
        }
        objConvert2TPVideoCropInfo = TPThumbPlayerUtils.convert2TPVideoCropInfo((ITPNativePlayerMessageCallback.VideoCropInfo) obj);
        obj2 = objConvert2TPVideoCropInfo;
        this.mPlayerListenerReps.onInfo(tPIntValue, 0L, 0L, obj2);
    }

    public void handleOnPrepared() {
        this.mPlayerListenerReps.onPrepared();
    }

    public void handleOnSeekComplete() {
        this.mPlayerListenerReps.onSeekComplete();
    }

    public void handleOnVideoSizeChanged(long j16, long j17) {
        this.mPlayerListenerReps.onVideoSizeChanged(j16, j17);
    }

    public boolean isObjectInfoTypeVerbose(int i16) {
        return sVerboseObjectInfoTypes.contains(Integer.valueOf(i16));
    }

    private TPProgramInfo programInfoConvert(TPNativePlayerProgramInfo tPNativePlayerProgramInfo) {
        if (tPNativePlayerProgramInfo == null) {
            return null;
        }
        TPProgramInfo tPProgramInfo = new TPProgramInfo();
        tPProgramInfo.url = tPNativePlayerProgramInfo.url;
        tPProgramInfo.bandwidth = tPNativePlayerProgramInfo.bandwidth;
        tPProgramInfo.resolution = tPNativePlayerProgramInfo.resolution;
        tPProgramInfo.programId = tPNativePlayerProgramInfo.programId;
        tPProgramInfo.actived = tPNativePlayerProgramInfo.actived;
        return tPProgramInfo;
    }

    private void setPlayerInitConfigWithParamBoolean(@TPCommonEnum.TPOptionalId int i16, TPOptionalParam.OptionalParamBoolean optionalParamBoolean) {
        TPThumbPlayerUtils.OptionIdMapping optionIdMappingConvertToNativeOptionalId = TPNativeKeyMapUtil.convertToNativeOptionalId(i16);
        if (optionIdMappingConvertToNativeOptionalId.isIllegal()) {
            this.mLogger.error("player optionalIdMapping boolean is invalid, not found in array, id: " + i16);
            return;
        }
        if (optionIdMappingConvertToNativeOptionalId.getOptionalIDType() == 3) {
            this.mNativeInitConfig.setBool(optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID(), optionalParamBoolean.value);
            return;
        }
        this.mLogger.error("optionID type:" + optionIdMappingConvertToNativeOptionalId.getOptionalIDType() + " is not implement");
    }

    private void setPlayerInitConfigWithParamFloat(@TPCommonEnum.TPOptionalId int i16, TPOptionalParam.OptionalParamFloat optionalParamFloat) {
        TPThumbPlayerUtils.OptionIdMapping optionIdMappingConvertToNativeOptionalId = TPNativeKeyMapUtil.convertToNativeOptionalId(i16);
        if (optionIdMappingConvertToNativeOptionalId.isIllegal()) {
            this.mLogger.error("player optionalIdMapping float is invalid, not found in array, id: " + i16);
            return;
        }
        if (7 == optionIdMappingConvertToNativeOptionalId.getOptionalIDType()) {
            this.mNativeInitConfig.setFloat(optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID(), optionalParamFloat.value);
            return;
        }
        this.mLogger.error("optionID:" + optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID() + " is not float");
    }

    private void setPlayerInitConfigWithParamInt(@TPCommonEnum.TPOptionalId int i16, TPOptionalParam.OptionalParamInt optionalParamInt) {
        TPThumbPlayerUtils.OptionIdMapping optionIdMappingConvertToNativeOptionalId = TPNativeKeyMapUtil.convertToNativeOptionalId(i16);
        if (optionIdMappingConvertToNativeOptionalId == null) {
            this.mLogger.error("player optionalIdMapping int is invalid, not found in array, id: " + i16);
            return;
        }
        if (4 == optionIdMappingConvertToNativeOptionalId.getOptionalIDType()) {
            this.mNativeInitConfig.setInt(optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID(), optionalParamInt.value);
            return;
        }
        this.mLogger.error("optionID:" + optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID() + " is not int");
    }

    private void setPlayerInitConfigWithParamLong(@TPCommonEnum.TPOptionalId int i16, TPOptionalParam.OptionalParamLong optionalParamLong) {
        TPThumbPlayerUtils.OptionIdMapping optionIdMappingConvertToNativeOptionalId = TPNativeKeyMapUtil.convertToNativeOptionalId(i16);
        if (optionIdMappingConvertToNativeOptionalId.isIllegal()) {
            this.mLogger.error("player optionalIdMapping long is invalid, not found in array, id: " + i16);
            return;
        }
        int optionalIDType = optionIdMappingConvertToNativeOptionalId.getOptionalIDType();
        if (optionalIDType == 1) {
            this.mNativeInitConfig.setLong(optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID(), optionalParamLong.value);
            return;
        }
        if (optionalIDType == 3) {
            this.mNativeInitConfig.setBool(optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID(), optionalParamLong.value > 0);
            return;
        }
        if (optionalIDType == 4) {
            this.mNativeInitConfig.setInt(optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID(), (int) optionalParamLong.value);
            return;
        }
        this.mLogger.error("optionID type:" + optionIdMappingConvertToNativeOptionalId.getOptionalIDType() + " is not implement");
    }

    private void setPlayerInitConfigWithParamObject(@TPCommonEnum.TPOptionalId int i16, TPOptionalParam.OptionalParamObject optionalParamObject) {
        TPThumbPlayerUtils.OptionIdMapping optionIdMappingConvertToNativeOptionalId = TPNativeKeyMapUtil.convertToNativeOptionalId(i16);
        if (optionIdMappingConvertToNativeOptionalId == null) {
            this.mLogger.error("convertToNativeOptionalId failed, key: " + i16);
            return;
        }
        if (optionIdMappingConvertToNativeOptionalId.isIllegal()) {
            this.mLogger.error("player optionalIdMapping object is invalid, not found in array, id: " + i16);
            return;
        }
        int nativePlayerOptionalID = optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID();
        if (nativePlayerOptionalID == 126) {
            this.mNativeInitConfig.setObject(optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID(), TPThumbPlayerUtils.convert2TPNativeBufferConfig((TPJitterBufferConfig) optionalParamObject.objectValue));
        } else {
            if (nativePlayerOptionalID == 414) {
                this.mNativeInitConfig.setObject(optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID(), TPThumbPlayerUtils.convertToTPNativeAudioAttributes((TPAudioAttributes) optionalParamObject.objectValue));
                return;
            }
            this.mLogger.error("optionID type:" + optionIdMappingConvertToNativeOptionalId.getOptionalIDType() + " is not implement");
        }
    }

    private void setPlayerInitConfigWithParamQueueInt(@TPCommonEnum.TPOptionalId int i16, TPOptionalParam.OptionalParamQueueInt optionalParamQueueInt) {
        TPThumbPlayerUtils.OptionIdMapping optionIdMappingConvertToNativeOptionalId = TPNativeKeyMapUtil.convertToNativeOptionalId(i16);
        if (optionIdMappingConvertToNativeOptionalId.isIllegal()) {
            this.mLogger.error("player optionalIdMapping queue_int is invalid, not found in array, id: " + i16);
            return;
        }
        int[] iArr = optionalParamQueueInt.queueValue;
        if (iArr == null || iArr.length == 0) {
            this.mLogger.error("queueint params is empty in" + i16);
            return;
        }
        if (optionIdMappingConvertToNativeOptionalId.getOptionalIDType() == 5) {
            for (int i17 = 0; i17 < optionalParamQueueInt.queueValue.length; i17++) {
                this.mNativeInitConfig.addQueueInt(optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID(), optionalParamQueueInt.queueValue[i17]);
            }
            return;
        }
        this.mLogger.error("optionID type:" + optionIdMappingConvertToNativeOptionalId.getOptionalIDType() + " is not implement");
    }

    private void setPlayerInitConfigWithParamQueueString(@TPCommonEnum.TPOptionalId int i16, TPOptionalParam.OptionalParamQueueString optionalParamQueueString) {
        TPThumbPlayerUtils.OptionIdMapping optionIdMappingConvertToNativeOptionalId = TPNativeKeyMapUtil.convertToNativeOptionalId(i16);
        if (optionIdMappingConvertToNativeOptionalId.isIllegal()) {
            this.mLogger.error("player optionalIdMapping queue_string is invalid, not found in array, id: " + i16);
            return;
        }
        String[] strArr = optionalParamQueueString.queueValue;
        if (strArr == null || strArr.length == 0) {
            this.mLogger.error("queue String params is empty in" + i16);
            return;
        }
        if (optionIdMappingConvertToNativeOptionalId.getOptionalIDType() == 6) {
            for (int i17 = 0; i17 < optionalParamQueueString.queueValue.length; i17++) {
                this.mNativeInitConfig.addQueueString(optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID(), optionalParamQueueString.queueValue[i17]);
            }
            return;
        }
        this.mLogger.error("optionID type:" + optionIdMappingConvertToNativeOptionalId.getOptionalIDType() + " is not implement");
    }

    private void setPlayerInitConfigWithParamString(@TPCommonEnum.TPOptionalId int i16, TPOptionalParam.OptionalParamString optionalParamString) {
        TPThumbPlayerUtils.OptionIdMapping optionIdMappingConvertToNativeOptionalId = TPNativeKeyMapUtil.convertToNativeOptionalId(i16);
        if (optionIdMappingConvertToNativeOptionalId == null) {
            this.mLogger.error("player optionalIdMapping int is invalid, not found in array, id: " + i16);
            return;
        }
        if (2 == optionIdMappingConvertToNativeOptionalId.getOptionalIDType()) {
            this.mNativeInitConfig.setString(optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID(), optionalParamString.value);
            return;
        }
        this.mLogger.error("optionID:" + optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID() + " is not string");
    }

    private void setPlayerOptionWithParamBoolean(@TPCommonEnum.TPOptionalId int i16, TPOptionalParam.OptionalParamBoolean optionalParamBoolean) {
        TPThumbPlayerUtils.OptionIdMapping optionIdMappingConvertToNativeOptionalId = TPNativeKeyMapUtil.convertToNativeOptionalId(i16);
        if (optionIdMappingConvertToNativeOptionalId.isIllegal()) {
            this.mLogger.error("player optionalIdMapping string is invalid, not found in array, id: " + i16);
            return;
        }
        if (optionIdMappingConvertToNativeOptionalId.getOptionalIDType() == 3) {
            this.mPlayer.setOptionLong(optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID(), optionalParamBoolean.value ? 1L : 0L, 0L);
            return;
        }
        this.mLogger.error("optionID type:" + optionIdMappingConvertToNativeOptionalId.getOptionalIDType() + " is not implement");
    }

    private void setPlayerOptionWithParamLong(@TPCommonEnum.TPOptionalId int i16, TPOptionalParam.OptionalParamLong optionalParamLong) {
        TPThumbPlayerUtils.OptionIdMapping optionIdMappingConvertToNativeOptionalId = TPNativeKeyMapUtil.convertToNativeOptionalId(i16);
        if (optionIdMappingConvertToNativeOptionalId.isIllegal()) {
            this.mLogger.error("player optionalIdMapping long is invalid, not found in array, id: " + i16);
            return;
        }
        int optionalIDType = optionIdMappingConvertToNativeOptionalId.getOptionalIDType();
        if (optionalIDType == 1 || optionalIDType == 3 || optionalIDType == 4) {
            this.mPlayer.setOptionLong(optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID(), optionalParamLong.value, optionalParamLong.param1);
            return;
        }
        this.mLogger.error("optionID type:" + optionIdMappingConvertToNativeOptionalId.getOptionalIDType() + " is not implement");
    }

    private void setPlayerOptionWithParamObject(int i16, TPOptionalParam.OptionalParamObject optionalParamObject) {
        TPThumbPlayerUtils.OptionIdMapping optionIdMappingConvertToNativeOptionalId = TPNativeKeyMapUtil.convertToNativeOptionalId(i16);
        if (optionIdMappingConvertToNativeOptionalId == null) {
            this.mLogger.error("player optionaIdMapping object is invalid, not found in array, id: " + i16);
            return;
        }
        if (optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID() == 1001) {
            this.mPlayer.setOptionObject(optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID(), TPThumbPlayerUtils.convert2TPNativeSubtitleRenderParams((TPSubtitleRenderModel) optionalParamObject.objectValue));
            return;
        }
        this.mLogger.error("optionID type:" + optionIdMappingConvertToNativeOptionalId.getOptionalIDType() + " is not implement");
    }

    private void setPlayerOptionWithParamString(@TPCommonEnum.TPOptionalId int i16, TPOptionalParam.OptionalParamString optionalParamString) {
        TPThumbPlayerUtils.OptionIdMapping optionIdMappingConvertToNativeOptionalId = TPNativeKeyMapUtil.convertToNativeOptionalId(i16);
        if (optionIdMappingConvertToNativeOptionalId.isIllegal()) {
            this.mLogger.error("player optionalIdMapping string is invalid, not found in array, id: " + i16);
            return;
        }
        if (optionIdMappingConvertToNativeOptionalId.getOptionalIDType() == 2) {
            this.mPlayer.setOptionObject(optionIdMappingConvertToNativeOptionalId.getNativePlayerOptionalID(), optionalParamString.value);
            return;
        }
        this.mLogger.error("optionID type:" + optionIdMappingConvertToNativeOptionalId.getOptionalIDType() + " is not implement");
    }

    private void throwExceptionIfPlayerReleased() {
        if (this.mPlayer == null) {
            throw new IllegalStateException("player has release");
        }
    }

    private TPTrackInfo trackInfoConvert(TPMediaTrackInfo tPMediaTrackInfo) {
        TPTrackInfo tPTrackInfo = new TPTrackInfo();
        tPTrackInfo.name = tPMediaTrackInfo.trackName;
        tPTrackInfo.trackType = tPMediaTrackInfo.trackType;
        int i16 = tPMediaTrackInfo.contianerType;
        tPTrackInfo.containerType = i16;
        if (i16 == 1) {
            TPHlsTag tPHlsTag = tPTrackInfo.hlsTag;
            TPMediaTrackHlsTag tPMediaTrackHlsTag = tPMediaTrackInfo.hlsTag;
            tPHlsTag.name = tPMediaTrackHlsTag.name;
            tPHlsTag.bandwidth = tPMediaTrackHlsTag.bandwidth;
            tPHlsTag.resolution = tPMediaTrackHlsTag.resolution;
            tPHlsTag.framerate = tPMediaTrackHlsTag.framerate;
            tPHlsTag.codecs = tPMediaTrackHlsTag.codecs;
            tPHlsTag.groupId = tPMediaTrackHlsTag.groupId;
            tPHlsTag.language = tPMediaTrackHlsTag.language;
        } else if (i16 == 2) {
            tPTrackInfo.dashFormat = TPThumbPlayerUtils.convert2TPDashFormat(tPMediaTrackInfo.dashFormat);
        }
        tPTrackInfo.isExclusive = tPMediaTrackInfo.isExclusive;
        tPTrackInfo.isSelected = tPMediaTrackInfo.isSelected;
        tPTrackInfo.isInternal = tPMediaTrackInfo.isInternal;
        return tPTrackInfo;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void addAudioTrackSource(String str, String str2, List<TPOptionalParam> list) {
        addAudioTrackSource(str, null, str2, list);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void addSubtitleSource(String str, String str2, String str3) {
        addSubtitleSource(str, null, str2, str3);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void captureVideo(TPCaptureParams tPCaptureParams, TPCaptureCallBack tPCaptureCallBack) {
        this.mLogger.info("captureVideo, params" + tPCaptureParams);
        if (this.mImageGenerator == null) {
            tPCaptureCallBack.onCaptureVideoFailed(TPGeneralError.UNMATCHED_STATE);
            return;
        }
        TPImageGeneratorParams tPImageGeneratorParams = new TPImageGeneratorParams();
        tPImageGeneratorParams.width = tPCaptureParams.width;
        tPImageGeneratorParams.height = tPCaptureParams.height;
        tPImageGeneratorParams.format = tPCaptureParams.format;
        tPImageGeneratorParams.requestedTimeMsToleranceAfter = tPCaptureParams.requestedTimeMsToleranceAfter;
        tPImageGeneratorParams.requestedTimeMsToleranceBefore = tPCaptureParams.requestedTimeMsToleranceBefore;
        this.mImageGenerator.generateImageAsyncAtTime(getCurrentPositionMs(), tPImageGeneratorParams, tPCaptureCallBack);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public int configBufferDurationAsync(int i16, long j16, long j17, long j18) {
        this.mLogger.info("configBufferDurationAsync");
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer != null) {
            return tPNativePlayer.configBufferDurationAsync(i16, j16, j17, j18);
        }
        this.mLogger.info("player has released, return 0");
        return 0;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void deselectTrack(int i16, long j16) {
        this.mLogger.info("selectTrack");
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer == null) {
            this.mLogger.warn("player has released, return");
        } else {
            tPNativePlayer.deselectTrackAsync(i16, j16);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public int getAutoExpendBufferCount() {
        this.mLogger.info("getAutoExpendBufferCount");
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer != null) {
            return tPNativePlayer.getAutoExpendBufferCount();
        }
        this.mLogger.info("player has released, return 0");
        return 0;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferIOMaxReadDurationPosMs() {
        this.mLogger.info("getBufferIOMaxReadDurationPosMs");
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer != null) {
            return tPNativePlayer.getBufferIOMaxReadDurationPosMs();
        }
        this.mLogger.info("player has released, return 0");
        return 0L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferIOMaxReadFileOffset() {
        this.mLogger.info("getBufferIOMaxReadFileOffset");
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer != null) {
            return tPNativePlayer.getBufferIOMaxReadFileOffset();
        }
        this.mLogger.info("player has released, return 0");
        return 0L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferIOMaxWriteDurationPosMs() {
        this.mLogger.info("getBufferIOMaxWriteDurationPosMs");
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer != null) {
            return tPNativePlayer.getBufferIOMaxWriteDurationPosMs();
        }
        this.mLogger.info("player has released, return 0");
        return 0L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferIOMaxWriteFileOffset() {
        this.mLogger.info("getBufferIOMaxWriteFileOffset");
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer != null) {
            return tPNativePlayer.getBufferIOMaxWriteFileOffset();
        }
        this.mLogger.info("player has released, return 0");
        return 0L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferedDurationMs() {
        this.mLogger.info("getBufferedDuration");
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer != null) {
            return tPNativePlayer.getBufferedDurationMs();
        }
        this.mLogger.info("player has released, return 0");
        return 0L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferedSize() {
        this.mLogger.info("getBufferedSize");
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer != null) {
            return tPNativePlayer.getBufferedSize();
        }
        this.mLogger.info("player has released, return 0");
        return 0L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getCurrentPositionMs() {
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer != null) {
            return tPNativePlayer.getCurrentPositionMs();
        }
        this.mLogger.info("player has released, return 0");
        return 0L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getDemuxerOffsetInFile() {
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer != null) {
            return tPNativePlayer.getDemuxerOffsetInFile();
        }
        this.mLogger.info("player has released, return -1");
        return -1L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getDurationMs() {
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer != null) {
            return tPNativePlayer.getDurationMs();
        }
        this.mLogger.info("player has released, return 0");
        return 0L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public TPDynamicStatisticParams getDynamicStatisticParams(boolean z16) {
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer == null) {
            return null;
        }
        return tPNativePlayer.getDynamicStatisticParams(z16);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public TPGeneralPlayFlowParams getGeneralPlayFlowParams() {
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer == null) {
            return null;
        }
        return tPNativePlayer.getGeneralPlayFlowParams();
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getPlayableDurationMs() {
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer != null) {
            return tPNativePlayer.getBufferedDurationMs() + this.mPlayer.getCurrentPositionMs();
        }
        this.mLogger.info("player has released, return 0");
        return 0L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public TPProgramInfo[] getProgramInfo() {
        this.mLogger.info("getProgramInfo");
        TPNativePlayer tPNativePlayer = this.mPlayer;
        TPProgramInfo[] tPProgramInfoArr = null;
        if (tPNativePlayer == null) {
            this.mLogger.info("player has released, return 0");
            return null;
        }
        TPNativePlayerProgramInfo[] programInfo = tPNativePlayer.getProgramInfo();
        if (programInfo != null && programInfo.length >= 1) {
            tPProgramInfoArr = new TPProgramInfo[programInfo.length];
            for (int i16 = 0; i16 < programInfo.length; i16++) {
                tPProgramInfoArr[i16] = programInfoConvert(programInfo[i16]);
            }
        }
        return tPProgramInfoArr;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getPropertyLong(int i16) {
        this.mLogger.info("getPropertyLong:" + i16);
        throwExceptionIfPlayerReleased();
        int nativeIntValue = TPNativeKeyMapUtil.toNativeIntValue(TPNativeKeyMap.MapPropertyId.class, i16);
        if (nativeIntValue >= 0) {
            return this.mPlayer.getPropertyLong(nativeIntValue);
        }
        this.mLogger.warn("paramId not found, return -1");
        return -1L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public String getPropertyString(int i16) {
        this.mLogger.info("getPropertyString:" + i16);
        throwExceptionIfPlayerReleased();
        try {
            int nativeIntValue = TPNativeKeyMapUtil.toNativeIntValue(TPNativeKeyMap.MapPropertyId.class, i16);
            if (nativeIntValue >= 0) {
                return this.mPlayer.getPropertyString(nativeIntValue);
            }
            this.mLogger.warn("getPropertyString, tpToNativeValue(TPNativeKeyMap.MapPropertyId.class," + i16 + "), return" + nativeIntValue);
            return "";
        } catch (IllegalArgumentException unused) {
            this.mLogger.warn("paramId not found, return");
            return "";
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public TPTrackInfo[] getTrackInfo() {
        this.mLogger.info("getTrackInfo");
        TPNativePlayer tPNativePlayer = this.mPlayer;
        TPTrackInfo[] tPTrackInfoArr = null;
        if (tPNativePlayer == null) {
            this.mLogger.info("player has released, return 0");
            return null;
        }
        TPMediaTrackInfo[] trackInfo = tPNativePlayer.getTrackInfo();
        if (trackInfo != null && trackInfo.length >= 1) {
            tPTrackInfoArr = new TPTrackInfo[trackInfo.length];
            for (int i16 = 0; i16 < trackInfo.length; i16++) {
                tPTrackInfoArr[i16] = trackInfoConvert(trackInfo[i16]);
            }
        }
        return tPTrackInfoArr;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public int getVideoHeight() {
        this.mLogger.info("getVideoHeight");
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer != null) {
            return tPNativePlayer.getVideoHeight();
        }
        this.mLogger.info("player has released, return 0");
        return 0;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public int getVideoWidth() {
        this.mLogger.info("getVideoWidth");
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer != null) {
            return tPNativePlayer.getVideoWidth();
        }
        this.mLogger.info("player has released, return 0");
        return 0;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void pause() {
        this.mLogger.info("pause");
        throwExceptionIfPlayerReleased();
        if (this.mPlayer.pause() != 0) {
            throw new IllegalStateException("pause failed!!");
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void prepare() {
        this.mLogger.info("prepare");
        throwExceptionIfPlayerReleased();
        this.mPlayer.setInitConfig(this.mNativeInitConfig);
        if (this.mPlayer.prepare() != 0) {
            throw new IllegalStateException("prepare failed!!");
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void prepareAsync() {
        this.mLogger.info("prepareAsync");
        throwExceptionIfPlayerReleased();
        this.mPlayer.setInitConfig(this.mNativeInitConfig);
        if (this.mPlayer.prepareAsync() != 0) {
            throw new IllegalStateException("prepareAsync failed!!");
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void release() {
        this.mLogger.info("release");
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer != null) {
            tPNativePlayer.release();
            this.mPlayer = null;
            ConcurrentSkipListMap<Integer, TPThumbPlayerTracker> concurrentSkipListMap = TPThumbPlayerTracker.stackMap;
            TPThumbPlayerTracker tPThumbPlayerTrackerRemove = concurrentSkipListMap.remove(Integer.valueOf(hashCode()));
            String str = tPThumbPlayerTrackerRemove == null ? "null" : tPThumbPlayerTrackerRemove.scene;
            String str2 = tPThumbPlayerTrackerRemove != null ? tPThumbPlayerTrackerRemove.stack : "null";
            TPBaseLogger tPBaseLogger = this.mLogger;
            StringBuilder sb6 = new StringBuilder("enableStackTrace remove:");
            sb6.append(hashCode());
            sb6.append(" size:");
            sb6.append(concurrentSkipListMap.size());
            sb6.append(" scene:");
            sb6.append(str);
            sb6.append(" stack:");
            if (!TPPlayerConfig.enableStackTrace) {
                str2 = "disabled";
            }
            sb6.append(str2);
            tPBaseLogger.warn(sb6.toString());
        }
        ITPCapture iTPCapture = this.mImageGenerator;
        if (iTPCapture != null) {
            iTPCapture.release();
            this.mImageGenerator = null;
        }
        EventHandler eventHandler = this.mEventHandler;
        if (eventHandler != null) {
            eventHandler.removeCallbacksAndMessages(null);
            this.mEventHandler = null;
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void reset() {
        this.mLogger.info("reset");
        if (this.mPlayer == null) {
            this.mLogger.warn("reset, player has released.");
            return;
        }
        this.mLogger.info("reset before");
        this.mPlayer.reset();
        EventHandler eventHandler = this.mEventHandler;
        if (eventHandler != null) {
            eventHandler.removeCallbacksAndMessages(null);
        }
        this.mLogger.info("reset after");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void seekTo(int i16) {
        this.mLogger.info("seekTo:" + i16);
        throwExceptionIfPlayerReleased();
        if (this.mPlayer.seekToAsync(i16, 1, 0L) == 0) {
            return;
        }
        throw new IllegalStateException("seek to position:" + i16 + " failed!!");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void selectProgram(int i16, long j16) {
        this.mLogger.info("selectProgram, programIndex:" + i16);
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer == null) {
            this.mLogger.warn("player has released, return");
        } else {
            tPNativePlayer.selectProgramAsync(i16, j16);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void selectTrack(int i16, long j16) {
        this.mLogger.info("selectTrack");
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer == null) {
            this.mLogger.warn("player has released, return");
        } else {
            tPNativePlayer.selectTrackAsync(i16, j16);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setAudioGainRatio(float f16) {
        this.mLogger.info("setAudioGainRatio:" + f16);
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer == null) {
            this.mLogger.warn("player has released, return");
        } else {
            tPNativePlayer.setAudioVolume(f16);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setAudioNormalizeVolumeParams(String str) {
        this.mLogger.info("setAudioNormalizeVolumeParams:" + str);
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer == null) {
            this.mLogger.warn("player has released, return");
        } else {
            tPNativePlayer.setAudioNormalizeVolumeParams(str);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(String str) {
        this.mLogger.info("setDataSource: " + str);
        throwExceptionIfPlayerReleased();
        if (this.mPlayer.setDataSource(str) != 0) {
            throw new IllegalStateException("setDataSource url failed!!");
        }
        this.mImageGenerator = new TPThumbCapture(str);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setLoopback(boolean z16) {
        this.mLogger.info("setLoopback:" + z16);
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer == null) {
            this.mLogger.warn("player has released, return");
        } else {
            tPNativePlayer.setLoopback(z16, 0L, -1L);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnAudioPcmOutputListener(ITPPlayerBaseListener.IOnAudioPcmOutListener iOnAudioPcmOutListener) {
        this.mPlayerListenerReps.setOnAudioPcmOutListener(iOnAudioPcmOutListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnAudioProcessOutputListener(ITPPlayerBaseListener.IOnAudioProcessOutListener iOnAudioProcessOutListener) {
        this.mPlayerListenerReps.setOnAudioProcessFrameListener(iOnAudioProcessOutListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnCompletionListener(ITPPlayerBaseListener.IOnCompletionListener iOnCompletionListener) {
        this.mPlayerListenerReps.setOnCompletionListener(iOnCompletionListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnDemuxerListener(ITPPlayerBaseListener.IOnDemuxerListener iOnDemuxerListener) {
        this.mPlayerListenerReps.setOnDemuxerListener(iOnDemuxerListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnDetailInfoListener(ITPPlayerBaseListener.IOnDetailInfoListener iOnDetailInfoListener) {
        this.mPlayerListenerReps.setOnDetailInfoListener(iOnDetailInfoListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnErrorListener(ITPPlayerBaseListener.IOnErrorListener iOnErrorListener) {
        this.mPlayerListenerReps.setOnErrorListener(iOnErrorListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnEventRecordListener(ITPPlayerBaseListener.IOnEventRecordListener iOnEventRecordListener) {
        this.mPlayerListenerReps.setOnEventRecordListener(iOnEventRecordListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnInfoListener(ITPPlayerBaseListener.IOnInfoListener iOnInfoListener) {
        this.mPlayerListenerReps.setOnInfoListener(iOnInfoListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnPreparedListener(ITPPlayerBaseListener.IOnPreparedListener iOnPreparedListener) {
        this.mPlayerListenerReps.setOnPreparedListener(iOnPreparedListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnSeekCompleteListener(ITPPlayerBaseListener.IOnSeekCompleteListener iOnSeekCompleteListener) {
        this.mPlayerListenerReps.setOnSeekCompleteListener(iOnSeekCompleteListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnSubtitleDataListener(ITPPlayerBaseListener.IOnSubtitleDataListener iOnSubtitleDataListener) {
        this.mPlayerListenerReps.setOnSubtitleDataListener(iOnSubtitleDataListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnSubtitleFrameOutListener(ITPPlayerBaseListener.IOnSubtitleFrameOutListener iOnSubtitleFrameOutListener) {
        this.mPlayerListenerReps.setOnSubtitleFrameOutListener(iOnSubtitleFrameOutListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnVideoFrameOutListener(ITPPlayerBaseListener.IOnVideoFrameOutListener iOnVideoFrameOutListener) {
        this.mPlayerListenerReps.setOnVideoFrameOutListener(iOnVideoFrameOutListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnVideoProcessOutputListener(ITPPlayerBaseListener.IOnVideoProcessOutListener iOnVideoProcessOutListener) {
        this.mPlayerListenerReps.setOnVideoProcessFrameListener(iOnVideoProcessOutListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnVideoSizeChangedListener(ITPPlayerBaseListener.IOnVideoSizeChangedListener iOnVideoSizeChangedListener) {
        this.mPlayerListenerReps.setOnVideoSizeChangedListener(iOnVideoSizeChangedListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOutputMute(boolean z16) {
        this.mLogger.info("setOutputMute:" + z16);
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer == null) {
            this.mLogger.warn("player has released, return");
        } else {
            tPNativePlayer.setAudioMute(z16);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setPlaySharpenSwitch() {
        this.mLogger.info("setPlaySharpenSwitch");
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer == null) {
            this.mLogger.warn("player has released, return");
        } else {
            tPNativePlayer.setPlaySharpenSwitch();
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setPlaySpeedRatio(float f16) {
        this.mLogger.info("setPlaySpeedRatio:" + f16);
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer == null) {
            this.mLogger.warn("player has released, return");
        } else {
            tPNativePlayer.setPlaybackRate(f16);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setPlayerOptionalParam(TPOptionalParam tPOptionalParam) {
        this.mLogger.info("setPlayerOptionalParam:" + tPOptionalParam);
        if (this.mPlayer == null) {
            this.mLogger.warn("player has released, return");
            return;
        }
        if (tPOptionalParam.getParamType() == 1) {
            if (tPOptionalParam.getKey() < 500) {
                setPlayerInitConfigWithParamBoolean(tPOptionalParam.getKey(), tPOptionalParam.getParamBoolean());
                return;
            } else {
                setPlayerOptionWithParamBoolean(tPOptionalParam.getKey(), tPOptionalParam.getParamBoolean());
                return;
            }
        }
        if (tPOptionalParam.getParamType() == 2) {
            if (tPOptionalParam.getKey() < 500) {
                setPlayerInitConfigWithParamLong(tPOptionalParam.getKey(), tPOptionalParam.getParamLong());
                return;
            } else {
                setPlayerOptionWithParamLong(tPOptionalParam.getKey(), tPOptionalParam.getParamLong());
                return;
            }
        }
        if (tPOptionalParam.getParamType() == 6) {
            if (tPOptionalParam.getKey() < 500) {
                setPlayerInitConfigWithParamFloat(tPOptionalParam.getKey(), tPOptionalParam.getParamFloat());
                return;
            }
            return;
        }
        if (tPOptionalParam.getParamType() == 8) {
            if (tPOptionalParam.getKey() < 500) {
                setPlayerInitConfigWithParamInt(tPOptionalParam.getKey(), tPOptionalParam.getParamInt());
                return;
            }
            return;
        }
        if (tPOptionalParam.getParamType() == 3) {
            if (tPOptionalParam.getKey() < 500) {
                setPlayerInitConfigWithParamString(tPOptionalParam.getKey(), tPOptionalParam.getParamString());
                return;
            } else {
                setPlayerOptionWithParamString(tPOptionalParam.getKey(), tPOptionalParam.getParamString());
                return;
            }
        }
        if (tPOptionalParam.getParamType() == 4) {
            if (tPOptionalParam.getKey() < 500) {
                setPlayerInitConfigWithParamQueueInt(tPOptionalParam.getKey(), tPOptionalParam.getParamQueueInt());
            }
        } else if (tPOptionalParam.getParamType() == 5) {
            if (tPOptionalParam.getKey() < 500) {
                setPlayerInitConfigWithParamQueueString(tPOptionalParam.getKey(), tPOptionalParam.getParamQueueString());
            }
        } else if (tPOptionalParam.getParamType() != 7) {
            this.mLogger.warn("optionalParam param type is unknown, return");
        } else if (tPOptionalParam.getKey() < 500) {
            setPlayerInitConfigWithParamObject(tPOptionalParam.getKey(), tPOptionalParam.getParamObject());
        } else {
            setPlayerOptionWithParamObject(tPOptionalParam.getKey(), tPOptionalParam.getParamObject());
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setSurface(Surface surface, @TPCommonEnum.TPSurfaceType int i16) {
        TPBaseLogger tPBaseLogger = this.mLogger;
        StringBuilder sb6 = new StringBuilder("setSurface, surface is null ? : ");
        sb6.append(surface == null);
        tPBaseLogger.info(sb6.toString());
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer == null) {
            this.mLogger.warn("player has released, return");
        } else if (tPNativePlayer.setVideoSurfaceWithType(surface, TPNativeKeyMapUtil.convertToNativeSurfaceType(i16)) != 0) {
            throw new IllegalStateException("setSurface failed!!");
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        TPBaseLogger tPBaseLogger = this.mLogger;
        StringBuilder sb6 = new StringBuilder("SurfaceHolder, surfaceHolder is null ? : ");
        sb6.append(surfaceHolder == null);
        tPBaseLogger.info(sb6.toString());
        if (this.mPlayer == null) {
            this.mLogger.warn("player has released, return");
        } else if (surfaceHolder != null && surfaceHolder.getSurface() == null) {
            this.mLogger.error("SurfaceHolder\uff0cerr.");
        } else {
            if (this.mPlayer.setVideoSurface(surfaceHolder == null ? null : surfaceHolder.getSurface()) != 0) {
                throw new IllegalStateException("setSurface failed!!");
            }
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void start() {
        this.mLogger.info("start");
        throwExceptionIfPlayerReleased();
        if (this.mPlayer.start() != 0) {
            throw new IllegalStateException("start failed!!");
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void stop() {
        this.mLogger.info("stop");
        throwExceptionIfPlayerReleased();
        this.mLogger.info("stop before");
        int iStop = this.mPlayer.stop();
        this.mLogger.info("stop after");
        if (iStop != 0) {
            throw new IllegalStateException("stop failed!!");
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void switchDefinition(String str, @TPCommonEnum.TPSwitchDefMode int i16, long j16) {
        this.mLogger.info("switchDefinition url:" + str + " opaque:" + j16);
        throwExceptionIfPlayerReleased();
        if (this.mPlayer.switchDefinitionAsync(str, TPNativeKeyMapUtil.toNativeIntValue(TPNativeKeyMap.MapSwitchDefMode.class, i16), j16) != 0) {
            throw new IllegalStateException("switchDefinition in invalid state");
        }
        ITPCapture iTPCapture = this.mImageGenerator;
        if (iTPCapture != null) {
            iTPCapture.release();
            this.mImageGenerator = null;
        }
        this.mImageGenerator = new TPThumbCapture(str);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void switchHdrModeWithSurface(Surface surface, int i16, int i17) {
        TPBaseLogger tPBaseLogger = this.mLogger;
        StringBuilder sb6 = new StringBuilder("setSurface, surface is null ? : ");
        sb6.append(surface == null);
        tPBaseLogger.info(sb6.toString());
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer == null) {
            this.mLogger.warn("player has released, return");
        } else if (tPNativePlayer.switchHdrModeWithSurface(surface, TPNativeKeyMapUtil.convertToNativeSurfaceType(i16), i17) != 0) {
            throw new IllegalStateException("setSurface failed!!");
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void updateLoggerContext(TPLoggerContext tPLoggerContext) {
        this.mLogger.updateContext(new TPLoggerContext(tPLoggerContext, TAG));
        if (tPLoggerContext != null) {
            this.mPlayerListenerReps.updateTag(this.mLogger.getTPLoggerContext().getTag());
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void addAudioTrackSource(String str, Map<String, String> map, String str2, List<TPOptionalParam> list) {
        this.mLogger.info("addAudioTrackSource");
        if (this.mPlayer == null) {
            this.mLogger.warn("player has released, return");
            return;
        }
        TPPlayerMsg.TPAudioTrackInfo tPAudioTrackInfo = new TPPlayerMsg.TPAudioTrackInfo();
        tPAudioTrackInfo.audioTrackUrl = str;
        tPAudioTrackInfo.paramData = list;
        TPPlayerBaseListeners tPPlayerBaseListeners = this.mPlayerListenerReps;
        if (tPPlayerBaseListeners != null) {
            tPPlayerBaseListeners.onInfo(1012, 0L, 0L, tPAudioTrackInfo);
        }
        if (TextUtils.isEmpty(tPAudioTrackInfo.proxyUrl)) {
            this.mPlayer.addAudioTrackSource(tPAudioTrackInfo.audioTrackUrl, str2, tPAudioTrackInfo.httpHeader);
        } else {
            this.mPlayer.addAudioTrackSource(tPAudioTrackInfo.proxyUrl, str2, tPAudioTrackInfo.httpHeader);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void addSubtitleSource(String str, Map<String, String> map, String str2, String str3) {
        this.mLogger.info("addSubtitleSource");
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer == null) {
            this.mLogger.warn("player has released, return");
        } else {
            tPNativePlayer.addSubtitleTrackSource(str, str3, map);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void seekTo(int i16, @TPCommonEnum.TPSeekMode int i17) {
        this.mLogger.info("seekTo:" + i16 + " mode:" + i17);
        throwExceptionIfPlayerReleased();
        if (this.mPlayer.seekToAsync(i16, TPNativeKeyMapUtil.toNativeIntValue(TPNativeKeyMap.MapSeekMode.class, i17), 0L) == 0) {
            return;
        }
        throw new IllegalStateException("seek to position:" + i16 + " failed!!");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setLoopback(boolean z16, long j16, long j17) {
        this.mLogger.info("setLoopback:" + z16 + " loopStartPositionMs:" + j16 + " loopEndPositionMs:" + j17);
        TPNativePlayer tPNativePlayer = this.mPlayer;
        if (tPNativePlayer == null) {
            this.mLogger.warn("player has released, return");
        } else if (tPNativePlayer.setLoopback(z16, j16, j17) != 0) {
            throw new IllegalStateException("set loopback failed!!");
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(String str, Map<String, String> map) {
        this.mLogger.info("setDataSource: " + str);
        throwExceptionIfPlayerReleased();
        if (this.mPlayer.setDataSource(str, map) == 0) {
            this.mImageGenerator = new TPThumbCapture(str);
            return;
        }
        throw new IllegalStateException("setDataSource url and header failed!!");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
        if (parcelFileDescriptor != null) {
            int iDetachFd = parcelFileDescriptor.detachFd();
            ParcelFileDescriptor parcelFileDescriptorFromFd = ParcelFileDescriptor.fromFd(iDetachFd);
            int iDetachFd2 = parcelFileDescriptorFromFd.detachFd();
            parcelFileDescriptorFromFd.close();
            parcelFileDescriptor.close();
            this.mLogger.info("setDataSource: " + parcelFileDescriptor + ", playFd:" + iDetachFd + ", captureFd: " + iDetachFd2);
            throwExceptionIfPlayerReleased();
            if (this.mPlayer.setDataSource(iDetachFd, 0L, 0L) == 0) {
                this.mImageGenerator = new TPThumbCapture(iDetachFd2);
                return;
            }
            throw new IllegalStateException("setDataSource url pfd failed!!");
        }
        throw new IllegalStateException("setDataSource url pfd is null!!");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void switchDefinition(String str, Map<String, String> map, @TPCommonEnum.TPSwitchDefMode int i16, long j16) {
        this.mLogger.info("switchDefinition url:" + str + "httpHeader:" + map + " opaque:" + j16);
        throwExceptionIfPlayerReleased();
        if (this.mPlayer.switchDefinitionAsync(str, map, TPNativeKeyMapUtil.toNativeIntValue(TPNativeKeyMap.MapSwitchDefMode.class, i16), j16) == 0) {
            ITPCapture iTPCapture = this.mImageGenerator;
            if (iTPCapture != null) {
                iTPCapture.release();
                this.mImageGenerator = null;
            }
            this.mImageGenerator = new TPThumbCapture(str);
            return;
        }
        throw new IllegalStateException("switchDefinition in invalid state");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void switchDefinition(ITPMediaAsset iTPMediaAsset, @TPCommonEnum.TPSwitchDefMode int i16, long j16) {
        int iSwitchDefinitionAsync;
        this.mLogger.info("switchDefinition mediaAsset:" + iTPMediaAsset + " opaque:" + j16);
        throwExceptionIfPlayerReleased();
        if (iTPMediaAsset != null) {
            int nativeIntValue = TPNativeKeyMapUtil.toNativeIntValue(TPNativeKeyMap.MapSwitchDefMode.class, i16);
            Map<String, String> httpHeader = iTPMediaAsset.getHttpHeader();
            if (httpHeader == null) {
                iSwitchDefinitionAsync = this.mPlayer.switchDefinitionAsync(iTPMediaAsset.getUrl(), nativeIntValue, j16);
            } else {
                iSwitchDefinitionAsync = this.mPlayer.switchDefinitionAsync(iTPMediaAsset.getUrl(), httpHeader, nativeIntValue, j16);
            }
            if (iSwitchDefinitionAsync == 0) {
                this.mImageGenerator = new TPThumbCapture(iTPMediaAsset.getUrl());
                return;
            }
            throw new IllegalStateException("switchDefinition in invalid state");
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(AssetFileDescriptor assetFileDescriptor) throws IOException {
        if (assetFileDescriptor != null) {
            int iDetachFd = assetFileDescriptor.getParcelFileDescriptor().detachFd();
            long startOffset = assetFileDescriptor.getStartOffset();
            long length = assetFileDescriptor.getLength();
            ParcelFileDescriptor parcelFileDescriptorFromFd = ParcelFileDescriptor.fromFd(iDetachFd);
            int iDetachFd2 = parcelFileDescriptorFromFd.detachFd();
            parcelFileDescriptorFromFd.close();
            assetFileDescriptor.close();
            this.mLogger.info("setDataSource: " + assetFileDescriptor + ", playFd: " + iDetachFd + ", offset: " + startOffset + ", length: " + length + ", captureFd: " + iDetachFd2);
            throwExceptionIfPlayerReleased();
            if (this.mPlayer.setDataSource(iDetachFd, startOffset, length) == 0) {
                this.mImageGenerator = new TPThumbCapture(iDetachFd2, startOffset, length);
                return;
            }
            throw new IllegalStateException("setDataSource url afd failed!!");
        }
        throw new IllegalStateException("setDataSource url afd is null!!");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(ITPMediaAsset iTPMediaAsset) {
        int dataSource;
        this.mLogger.info("setDataSource: " + iTPMediaAsset);
        throwExceptionIfPlayerReleased();
        if (iTPMediaAsset != null) {
            String url = iTPMediaAsset.getUrl();
            Map<String, String> httpHeader = iTPMediaAsset.getHttpHeader();
            if (httpHeader == null) {
                dataSource = this.mPlayer.setDataSource(url);
            } else {
                dataSource = this.mPlayer.setDataSource(url, httpHeader);
            }
            if (dataSource == 0) {
                this.mImageGenerator = new TPThumbCapture(url);
                return;
            }
            throw new IllegalStateException("setDataSource mediaAsset failed!!");
        }
        throw new IllegalStateException("media asset is null!");
    }
}
