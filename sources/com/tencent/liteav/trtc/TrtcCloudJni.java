package com.tencent.liteav.trtc;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.liteav.base.ThreadUtils;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.f;
import com.tencent.liteav.base.util.k;
import com.tencent.liteav.base.util.q;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.trtc.TRTCCloudDef;
import com.tencent.trtc.TRTCCloudListener;
import com.tencent.trtc.TRTCStatistics;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.microedition.khronos.egl.EGLContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@JNINamespace("liteav::trtc")
/* loaded from: classes14.dex */
public class TrtcCloudJni {
    private static final Object INIT_LOCK = new Object();
    private static final String TAG = "TrtcCloudJni";
    private static boolean mHasInited;
    private TRTCCloudListener.TRTCAudioFrameListener mAudioFrameListener;
    private TRTCCloudListener.TRTCVideoFrameListener mCalledGLCreatedFrameListener;
    private final HashSet<View> mFloatingWindowSet;
    private final ReentrantReadWriteLock.ReadLock mJniReadLock;
    private final ReentrantReadWriteLock.WriteLock mJniWriteLock;
    private TRTCCloudListener mListener;
    private Handler mListenerHandler;
    private List<TRTCCloudListener> mListenerList;
    private String mLocalUserId;
    private final a<TRTCCloudListener.TRTCVideoRenderListener> mLocalVideoRenderListenerWrapper;
    private long mNativeTrtcCloudJni;
    private final ReentrantReadWriteLock mReadWriteLock;
    private final Map<String, a<TRTCCloudListener.TRTCVideoRenderListener>> mRemoteVideoRenderListenerMap;
    private final a<TRTCCloudListener.TRTCVideoFrameListener> mVideoFrameListenerWrapper;

    /* renamed from: com.tencent.liteav.trtc.TrtcCloudJni$1, reason: invalid class name */
    /* loaded from: classes13.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28118a;

        static {
            int[] iArr = new int[k.values().length];
            f28118a = iArr;
            try {
                iArr[k.ROTATION_90.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28118a[k.ROTATION_180.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28118a[k.ROTATION_270.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class AudioFrame {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCAudioFrame f28119a;

        public AudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
            this.f28119a = tRTCAudioFrame;
        }

        public int getChannel() {
            return this.f28119a.channel;
        }

        public byte[] getData() {
            return this.f28119a.data;
        }

        public int getSampleRate() {
            return this.f28119a.sampleRate;
        }

        public long getTimestamp() {
            return this.f28119a.timestamp;
        }
    }

    public static class AudioParallelParams {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCAudioParallelParams f28120a;

        public AudioParallelParams(TRTCCloudDef.TRTCAudioParallelParams tRTCAudioParallelParams) {
            this.f28120a = tRTCAudioParallelParams;
        }

        public String[] getIncludeUsers() {
            ArrayList<String> arrayList = this.f28120a.includeUsers;
            return arrayList != null ? (String[]) arrayList.toArray(new String[arrayList.size()]) : new String[0];
        }

        public int getMaxCount() {
            return this.f28120a.maxCount;
        }
    }

    public static class AudioRecordingParams {

        /* renamed from: a, reason: collision with root package name */
        private final TRTCCloudDef.TRTCAudioRecordingParams f28121a;

        public AudioRecordingParams(TRTCCloudDef.TRTCAudioRecordingParams tRTCAudioRecordingParams) {
            this.f28121a = tRTCAudioRecordingParams;
        }

        public int getContent() {
            return this.f28121a.recordingContent;
        }

        public String getFilePath() {
            return this.f28121a.filePath;
        }

        public int getMaxDurationPerFile() {
            return this.f28121a.maxDurationPerFile;
        }
    }

    /* loaded from: classes3.dex */
    public static class EnterRoomParams {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCParams f28122a;

        public EnterRoomParams(TRTCCloudDef.TRTCParams tRTCParams) {
            this.f28122a = tRTCParams;
        }

        public String getBusinessInfo() {
            return this.f28122a.businessInfo;
        }

        public String getPrivateMapKey() {
            return this.f28122a.privateMapKey;
        }

        public String getRecordId() {
            return this.f28122a.userDefineRecordId;
        }

        public int getRole() {
            return this.f28122a.role;
        }

        public int getRoomId() {
            return this.f28122a.roomId;
        }

        public int getSdkAppId() {
            return this.f28122a.sdkAppId;
        }

        public String getStrRoomId() {
            return this.f28122a.strRoomId;
        }

        public String getStreamId() {
            return this.f28122a.streamId;
        }

        public String getUserId() {
            return this.f28122a.userId;
        }

        public String getUserSig() {
            return this.f28122a.userSig;
        }
    }

    public static class LocalRecordingParams {

        /* renamed from: a, reason: collision with root package name */
        private final TRTCCloudDef.TRTCLocalRecordingParams f28123a;

        public LocalRecordingParams(TRTCCloudDef.TRTCLocalRecordingParams tRTCLocalRecordingParams) {
            this.f28123a = tRTCLocalRecordingParams;
        }

        public String getFilePath() {
            return this.f28123a.filePath;
        }

        public int getInterval() {
            return this.f28123a.interval;
        }

        public int getMaxDurationPerFile() {
            return this.f28123a.maxDurationPerFile;
        }

        public int getRecordType() {
            return this.f28123a.recordType;
        }
    }

    /* loaded from: classes3.dex */
    public static class LocalStatistics {

        /* renamed from: a, reason: collision with root package name */
        private TRTCStatistics.TRTCLocalStatistics f28124a = new TRTCStatistics.TRTCLocalStatistics();

        public static void addLocalStatistics(LocalStatistics localStatistics, ArrayList<LocalStatistics> arrayList) {
            arrayList.add(localStatistics);
        }

        public static LocalStatistics createLocalStatistics(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
            LocalStatistics localStatistics = new LocalStatistics();
            TRTCStatistics.TRTCLocalStatistics tRTCLocalStatistics = localStatistics.f28124a;
            tRTCLocalStatistics.streamType = i16;
            tRTCLocalStatistics.width = i17;
            tRTCLocalStatistics.height = i18;
            tRTCLocalStatistics.frameRate = i19;
            tRTCLocalStatistics.videoBitrate = i26;
            tRTCLocalStatistics.audioBitrate = i28;
            tRTCLocalStatistics.audioSampleRate = i27;
            tRTCLocalStatistics.audioCaptureState = i29;
            return localStatistics;
        }

        public static ArrayList<LocalStatistics> createLocalStatisticsArray() {
            return new ArrayList<>();
        }
    }

    /* loaded from: classes3.dex */
    public static class MixUser {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCMixUser f28125a;

        public /* synthetic */ MixUser(TRTCCloudDef.TRTCMixUser tRTCMixUser, byte b16) {
            this(tRTCMixUser);
        }

        public int getHeight() {
            return this.f28125a.height;
        }

        public String getImage() {
            return TextUtils.isEmpty(this.f28125a.image) ? "" : this.f28125a.image;
        }

        public int getInputType() {
            return this.f28125a.inputType;
        }

        public boolean getPureAudio() {
            return this.f28125a.pureAudio;
        }

        public int getRenderMode() {
            return this.f28125a.renderMode;
        }

        public String getRoomId() {
            return TextUtils.isEmpty(this.f28125a.roomId) ? "" : this.f28125a.roomId;
        }

        public int getSoundLevel() {
            return this.f28125a.soundLevel;
        }

        public int getStreamType() {
            return this.f28125a.streamType;
        }

        public String getUserId() {
            return TextUtils.isEmpty(this.f28125a.userId) ? "" : this.f28125a.userId;
        }

        public int getWidth() {
            return this.f28125a.width;
        }

        public int getX() {
            return this.f28125a.f202310x;
        }

        public int getY() {
            return this.f28125a.f202311y;
        }

        public int getZOrder() {
            return this.f28125a.zOrder;
        }

        private MixUser(TRTCCloudDef.TRTCMixUser tRTCMixUser) {
            this.f28125a = tRTCMixUser;
        }
    }

    public static class PayloadPrivateEncryptionConfig {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCPayloadPrivateEncryptionConfig f28126a;

        public PayloadPrivateEncryptionConfig(TRTCCloudDef.TRTCPayloadPrivateEncryptionConfig tRTCPayloadPrivateEncryptionConfig) {
            this.f28126a = tRTCPayloadPrivateEncryptionConfig;
        }

        public int getEncryptionAlgorithm() {
            return this.f28126a.encryptionAlgorithm;
        }

        public String getEncryptionKey() {
            String str = this.f28126a.encryptionKey;
            return str != null ? str : "";
        }

        public byte[] getEncryptionSalt() {
            return this.f28126a.encryptionSalt;
        }
    }

    public static class PublishCDNParams {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCPublishCDNParam f28127a;

        public PublishCDNParams(TRTCCloudDef.TRTCPublishCDNParam tRTCPublishCDNParam) {
            this.f28127a = tRTCPublishCDNParam;
        }

        public int getAppId() {
            return this.f28127a.appId;
        }

        public int getBizId() {
            return this.f28127a.bizId;
        }

        public String getStreamId() {
            return TextUtils.isEmpty(this.f28127a.streamId) ? "" : this.f28127a.streamId;
        }

        public String getUrl() {
            return TextUtils.isEmpty(this.f28127a.url) ? "" : this.f28127a.url;
        }
    }

    /* loaded from: classes3.dex */
    public static class PublishCdnUrl {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCPublishCdnUrl f28128a;

        public PublishCdnUrl(TRTCCloudDef.TRTCPublishCdnUrl tRTCPublishCdnUrl) {
            this.f28128a = tRTCPublishCdnUrl;
        }

        public boolean getIsInternalLine() {
            return this.f28128a.isInternalLine;
        }

        public String getRtmpUrl() {
            String str = this.f28128a.rtmpUrl;
            return str != null ? str : "";
        }
    }

    /* loaded from: classes3.dex */
    public static class PublishTarget {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCPublishTarget f28129a;

        public PublishTarget(TRTCCloudDef.TRTCPublishTarget tRTCPublishTarget) {
            this.f28129a = tRTCPublishTarget;
        }

        public int getMode() {
            return this.f28129a.mode;
        }

        public PublishCdnUrl[] getPublishCdnUrls() {
            ArrayList<TRTCCloudDef.TRTCPublishCdnUrl> arrayList = this.f28129a.cdnUrlList;
            if (arrayList == null) {
                return null;
            }
            PublishCdnUrl[] publishCdnUrlArr = new PublishCdnUrl[arrayList.size()];
            for (int i16 = 0; i16 < this.f28129a.cdnUrlList.size(); i16++) {
                publishCdnUrlArr[i16] = new PublishCdnUrl(this.f28129a.cdnUrlList.get(i16));
            }
            return publishCdnUrlArr;
        }

        public TRTCUser getTRTCUser() {
            return new TRTCUser(this.f28129a.mixStreamIdentity);
        }
    }

    /* loaded from: classes3.dex */
    public static class RemoteStatistics {

        /* renamed from: a, reason: collision with root package name */
        public TRTCStatistics.TRTCRemoteStatistics f28130a = new TRTCStatistics.TRTCRemoteStatistics();

        public static void addRemoteStatistics(RemoteStatistics remoteStatistics, ArrayList<RemoteStatistics> arrayList) {
            arrayList.add(remoteStatistics);
        }

        public static RemoteStatistics createRemoteStatistics(String str, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36, int i37, int i38, int i39, int i46, int i47, int i48, int i49, int i56, int i57) {
            RemoteStatistics remoteStatistics = new RemoteStatistics();
            TRTCStatistics.TRTCRemoteStatistics tRTCRemoteStatistics = remoteStatistics.f28130a;
            tRTCRemoteStatistics.userId = str;
            tRTCRemoteStatistics.streamType = i16;
            tRTCRemoteStatistics.width = i17;
            tRTCRemoteStatistics.height = i18;
            tRTCRemoteStatistics.frameRate = i19;
            tRTCRemoteStatistics.audioPacketLoss = i38;
            tRTCRemoteStatistics.videoPacketLoss = i26;
            tRTCRemoteStatistics.videoBlockRate = i29;
            tRTCRemoteStatistics.videoTotalBlockTime = i28;
            tRTCRemoteStatistics.videoBitrate = i27;
            tRTCRemoteStatistics.audioBitrate = i37;
            tRTCRemoteStatistics.audioSampleRate = i36;
            tRTCRemoteStatistics.audioTotalBlockTime = i39;
            tRTCRemoteStatistics.audioBlockRate = i46;
            tRTCRemoteStatistics.jitterBufferDelay = i47;
            tRTCRemoteStatistics.point2PointDelay = i48;
            tRTCRemoteStatistics.finalLoss = i49;
            tRTCRemoteStatistics.remoteNetworkUplinkLoss = i56;
            tRTCRemoteStatistics.remoteNetworkRTT = i57;
            return remoteStatistics;
        }

        public static ArrayList<RemoteStatistics> createRemoteStatisticsArray() {
            return new ArrayList<>();
        }
    }

    public static class ScreenShareParams {

        /* renamed from: a, reason: collision with root package name */
        private final TRTCCloudDef.TRTCScreenShareParams f28131a;

        public ScreenShareParams(TRTCCloudDef.TRTCScreenShareParams tRTCScreenShareParams) {
            this.f28131a = tRTCScreenShareParams;
        }

        public Object getMediaProjection() {
            return this.f28131a.mediaProjection;
        }
    }

    /* loaded from: classes15.dex */
    public static class SpeedTestResult {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCSpeedTestResult f28134a = new TRTCCloudDef.TRTCSpeedTestResult();

        public static SpeedTestResult createSpeedTestResult(boolean z16, String str, String str2, int i16, float f16, float f17, int i17, int i18, int i19, int i26, int i27) {
            SpeedTestResult speedTestResult = new SpeedTestResult();
            TRTCCloudDef.TRTCSpeedTestResult tRTCSpeedTestResult = speedTestResult.f28134a;
            tRTCSpeedTestResult.success = z16;
            tRTCSpeedTestResult.errMsg = str;
            tRTCSpeedTestResult.f202312ip = str2;
            tRTCSpeedTestResult.quality = i16;
            tRTCSpeedTestResult.upLostRate = f16;
            tRTCSpeedTestResult.downLostRate = f17;
            tRTCSpeedTestResult.rtt = i17;
            tRTCSpeedTestResult.availableUpBandwidth = i18;
            tRTCSpeedTestResult.availableDownBandwidth = i19;
            tRTCSpeedTestResult.upJitter = i26;
            tRTCSpeedTestResult.downJitter = i27;
            return speedTestResult;
        }
    }

    /* loaded from: classes3.dex */
    public static class Statistics {

        /* renamed from: a, reason: collision with root package name */
        private TRTCStatistics f28135a = new TRTCStatistics();

        public static Statistics createStatistics(int i16, int i17, int i18, int i19, int i26, int i27, long j16, long j17, ArrayList<LocalStatistics> arrayList, ArrayList<RemoteStatistics> arrayList2) {
            Statistics statistics = new Statistics();
            TRTCStatistics tRTCStatistics = statistics.f28135a;
            tRTCStatistics.appCpu = i16;
            tRTCStatistics.systemCpu = i17;
            tRTCStatistics.upLoss = i18;
            tRTCStatistics.downLoss = i19;
            tRTCStatistics.rtt = i26;
            tRTCStatistics.gatewayRtt = i27;
            tRTCStatistics.sendBytes = j16;
            tRTCStatistics.receiveBytes = j17;
            tRTCStatistics.localArray = new ArrayList<>();
            statistics.f28135a.remoteArray = new ArrayList<>();
            if (arrayList != null) {
                Iterator<LocalStatistics> it = arrayList.iterator();
                while (it.hasNext()) {
                    statistics.f28135a.localArray.add(it.next().f28124a);
                }
            }
            if (arrayList2 != null) {
                Iterator<RemoteStatistics> it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    statistics.f28135a.remoteArray.add(it5.next().f28130a);
                }
            }
            return statistics;
        }
    }

    /* loaded from: classes3.dex */
    public static class StreamEncoderParam {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCStreamEncoderParam f28136a;

        public StreamEncoderParam(TRTCCloudDef.TRTCStreamEncoderParam tRTCStreamEncoderParam) {
            this.f28136a = tRTCStreamEncoderParam;
        }

        public int getAudioEncodedChannelNum() {
            return this.f28136a.audioEncodedChannelNum;
        }

        public int getAudioEncodedCodecType() {
            return this.f28136a.audioEncodedCodecType;
        }

        public int getAudioEncodedKbps() {
            return this.f28136a.audioEncodedKbps;
        }

        public int getAudioEncodedSampleRate() {
            return this.f28136a.audioEncodedSampleRate;
        }

        public int getVideoEncodedCodecType() {
            return this.f28136a.videoEncodedCodecType;
        }

        public int getVideoEncodedFPS() {
            return this.f28136a.videoEncodedFPS;
        }

        public int getVideoEncodedGOP() {
            return this.f28136a.videoEncodedGOP;
        }

        public int getVideoEncodedHeight() {
            return this.f28136a.videoEncodedHeight;
        }

        public int getVideoEncodedKbps() {
            return this.f28136a.videoEncodedKbps;
        }

        public int getVideoEncodedWidth() {
            return this.f28136a.videoEncodedWidth;
        }

        public String getVideoSeiParams() {
            return TextUtils.isEmpty(this.f28136a.videoSeiParams) ? "" : this.f28136a.videoSeiParams;
        }
    }

    /* loaded from: classes3.dex */
    public static class StreamMixingConfig {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCStreamMixingConfig f28137a;

        public StreamMixingConfig(TRTCCloudDef.TRTCStreamMixingConfig tRTCStreamMixingConfig) {
            this.f28137a = tRTCStreamMixingConfig;
        }

        public TRTCUser[] getAudioMixUserList() {
            ArrayList<TRTCCloudDef.TRTCUser> arrayList = this.f28137a.audioMixUserList;
            if (arrayList == null) {
                return null;
            }
            TRTCUser[] tRTCUserArr = new TRTCUser[arrayList.size()];
            for (int i16 = 0; i16 < this.f28137a.audioMixUserList.size(); i16++) {
                tRTCUserArr[i16] = new TRTCUser(this.f28137a.audioMixUserList.get(i16));
            }
            return tRTCUserArr;
        }

        public int getBackgroundColor() {
            return this.f28137a.backgroundColor;
        }

        public String getBackgroundImage() {
            String str = this.f28137a.backgroundImage;
            return str != null ? str : "";
        }

        public VideoLayout[] getVideoLayoutList() {
            ArrayList<TRTCCloudDef.TRTCVideoLayout> arrayList = this.f28137a.videoLayoutList;
            if (arrayList == null) {
                return null;
            }
            VideoLayout[] videoLayoutArr = new VideoLayout[arrayList.size()];
            for (int i16 = 0; i16 < this.f28137a.videoLayoutList.size(); i16++) {
                videoLayoutArr[i16] = new VideoLayout(this.f28137a.videoLayoutList.get(i16));
            }
            return videoLayoutArr;
        }

        public Watermark[] getWatermarkList() {
            ArrayList<TRTCCloudDef.TRTCWatermark> arrayList = this.f28137a.watermarkList;
            if (arrayList == null) {
                return null;
            }
            Watermark[] watermarkArr = new Watermark[arrayList.size()];
            for (int i16 = 0; i16 < this.f28137a.watermarkList.size(); i16++) {
                watermarkArr[i16] = new Watermark(this.f28137a.watermarkList.get(i16));
            }
            return watermarkArr;
        }
    }

    public static class SwitchRoomConfig {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCSwitchRoomConfig f28138a;

        public SwitchRoomConfig(TRTCCloudDef.TRTCSwitchRoomConfig tRTCSwitchRoomConfig) {
            this.f28138a = tRTCSwitchRoomConfig;
        }

        public String getPrivateMapKey() {
            String str = this.f28138a.privateMapKey;
            return str != null ? str : "";
        }

        public int getRoomId() {
            return this.f28138a.roomId;
        }

        public String getStringRoomId() {
            String str = this.f28138a.strRoomId;
            return str != null ? str : "";
        }

        public String getUserSig() {
            String str = this.f28138a.userSig;
            return str != null ? str : "";
        }
    }

    /* loaded from: classes3.dex */
    public static class TRTCUser {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCUser f28139a;

        public TRTCUser(TRTCCloudDef.TRTCUser tRTCUser) {
            this.f28139a = tRTCUser;
        }

        public int getIntRoomId() {
            return this.f28139a.intRoomId;
        }

        public String getStrRoomId() {
            String str = this.f28139a.strRoomId;
            return str != null ? str : "";
        }

        public String getUserId() {
            String str = this.f28139a.userId;
            return str != null ? str : "";
        }
    }

    /* loaded from: classes3.dex */
    public static class TranscodingConfig {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCTranscodingConfig f28140a;

        public TranscodingConfig(TRTCCloudDef.TRTCTranscodingConfig tRTCTranscodingConfig) {
            this.f28140a = tRTCTranscodingConfig;
        }

        public int getAppId() {
            return this.f28140a.appId;
        }

        public int getAudioBitrate() {
            return this.f28140a.audioBitrate;
        }

        public int getAudioChannels() {
            return this.f28140a.audioChannels;
        }

        public int getAudioSampleRate() {
            return this.f28140a.audioSampleRate;
        }

        public int getBackgroundColor() {
            return this.f28140a.backgroundColor;
        }

        public String getBackgroundImage() {
            return TextUtils.isEmpty(this.f28140a.backgroundImage) ? "" : this.f28140a.backgroundImage;
        }

        public int getBizId() {
            return this.f28140a.bizId;
        }

        public MixUser[] getMixUsers() {
            ArrayList<TRTCCloudDef.TRTCMixUser> arrayList = this.f28140a.mixUsers;
            if (arrayList == null) {
                return null;
            }
            MixUser[] mixUserArr = new MixUser[arrayList.size()];
            byte b16 = 0;
            for (int i16 = 0; i16 < this.f28140a.mixUsers.size(); i16++) {
                mixUserArr[i16] = new MixUser(this.f28140a.mixUsers.get(i16), b16);
            }
            return mixUserArr;
        }

        public int getMode() {
            return this.f28140a.mode;
        }

        public String getStreamId() {
            return TextUtils.isEmpty(this.f28140a.streamId) ? "" : this.f28140a.streamId;
        }

        public int getVideoBitrate() {
            return this.f28140a.videoBitrate;
        }

        public int getVideoFramerate() {
            return this.f28140a.videoFramerate;
        }

        public int getVideoGOP() {
            return this.f28140a.videoGOP;
        }

        public int getVideoHeight() {
            return this.f28140a.videoHeight;
        }

        public String getVideoSeiParams() {
            return TextUtils.isEmpty(this.f28140a.videoSeiParams) ? "" : this.f28140a.videoSeiParams;
        }

        public int getVideoWidth() {
            return this.f28140a.videoWidth;
        }
    }

    /* loaded from: classes3.dex */
    public static class VideoEncParams {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCVideoEncParam f28141a;

        public VideoEncParams(TRTCCloudDef.TRTCVideoEncParam tRTCVideoEncParam) {
            this.f28141a = tRTCVideoEncParam;
        }

        public int getMinVideoBitrate() {
            return this.f28141a.minVideoBitrate;
        }

        public int getVideoBitrate() {
            return this.f28141a.videoBitrate;
        }

        public int getVideoFps() {
            return this.f28141a.videoFps;
        }

        public int getVideoResolution() {
            return this.f28141a.videoResolution;
        }

        public int getVideoResolutionMode() {
            return this.f28141a.videoResolutionMode;
        }

        public boolean isEnableAdjustRes() {
            return this.f28141a.enableAdjustRes;
        }
    }

    /* loaded from: classes3.dex */
    public static class VideoLayout {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCVideoLayout f28142a;

        public VideoLayout(TRTCCloudDef.TRTCVideoLayout tRTCVideoLayout) {
            this.f28142a = tRTCVideoLayout;
        }

        public int getBackgroundColor() {
            return this.f28142a.backgroundColor;
        }

        public int getFillMode() {
            return this.f28142a.fillMode;
        }

        public int getHeight() {
            return this.f28142a.height;
        }

        public String getPlaceHolderImage() {
            String str = this.f28142a.placeHolderImage;
            return str != null ? str : "";
        }

        public TRTCUser getTRTCUser() {
            return new TRTCUser(this.f28142a.fixedVideoUser);
        }

        public int getVideoStreamType() {
            return this.f28142a.fixedVideoStreamType;
        }

        public int getWidth() {
            return this.f28142a.width;
        }

        public int getX() {
            return this.f28142a.f202313x;
        }

        public int getY() {
            return this.f28142a.f202314y;
        }

        public int getZOrder() {
            return this.f28142a.zOrder;
        }
    }

    /* loaded from: classes3.dex */
    public static class Watermark {

        /* renamed from: a, reason: collision with root package name */
        private TRTCCloudDef.TRTCWatermark f28143a;

        public Watermark(TRTCCloudDef.TRTCWatermark tRTCWatermark) {
            this.f28143a = tRTCWatermark;
        }

        public int getHeight() {
            return this.f28143a.height;
        }

        public String getWatermarkUrl() {
            String str = this.f28143a.watermarkUrl;
            return str != null ? str : "";
        }

        public int getWidth() {
            return this.f28143a.width;
        }

        public int getX() {
            return this.f28143a.f202315x;
        }

        public int getY() {
            return this.f28143a.f202316y;
        }

        public int getZOrder() {
            return this.f28143a.zOrder;
        }
    }

    public static class a<T> {

        /* renamed from: a, reason: collision with root package name */
        public int f28144a;

        /* renamed from: b, reason: collision with root package name */
        public int f28145b;

        /* renamed from: c, reason: collision with root package name */
        public int f28146c;

        /* renamed from: d, reason: collision with root package name */
        public T f28147d;

        private a() {
        }

        public /* synthetic */ a(byte b16) {
            this();
        }
    }

    static {
        q.a();
    }

    public TrtcCloudJni(boolean z16) {
        this(0L, z16);
    }

    private List<TRTCCloudListener> CopyOnReadListeners() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(this.mListenerList);
        TRTCCloudListener tRTCCloudListener = this.mListener;
        if (tRTCCloudListener != null && !copyOnWriteArrayList.contains(tRTCCloudListener)) {
            copyOnWriteArrayList.add(tRTCCloudListener);
        }
        return copyOnWriteArrayList;
    }

    private static int convertPixelFrameRotationToTRTCVideoRotation(k kVar) {
        int i16 = AnonymousClass1.f28118a[kVar.ordinal()];
        int i17 = 1;
        if (i16 != 1) {
            i17 = 2;
            if (i16 != 2) {
                i17 = 3;
                if (i16 != 3) {
                    return 0;
                }
            }
        }
        return i17;
    }

    private static k covertTRTCVideoRotationToPixelFrameRotation(int i16) {
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? k.NORMAL : k.ROTATION_270 : k.ROTATION_180 : k.ROTATION_90;
    }

    public static Bundle createExtraInfoBundle(String str, int i16) {
        Bundle bundle = new Bundle();
        bundle.putInt(str, i16);
        return bundle;
    }

    private Bundle extraToBundle(String str) throws JSONException {
        Bundle bundle = new Bundle();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) obj;
                    String[] strArr = new String[jSONArray.length()];
                    for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                        strArr[i16] = jSONArray.getString(i16);
                    }
                    bundle.putStringArray(next, strArr);
                } else if (obj instanceof Integer) {
                    bundle.putInt(next, ((Integer) obj).intValue());
                } else if (obj instanceof String) {
                    bundle.putString(next, (String) obj);
                }
            }
        } catch (Exception unused) {
        }
        return bundle;
    }

    public static long getGLContextNativeHandle(Object obj) {
        return TRTCDefConverter.getGLContextNativeHandle(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideFloatingWindow() {
        WindowManager windowManager;
        if (this.mFloatingWindowSet.isEmpty()) {
            return;
        }
        Iterator<View> it = this.mFloatingWindowSet.iterator();
        while (it.hasNext()) {
            View next = it.next();
            if (next != null && (windowManager = (WindowManager) next.getContext().getSystemService("window")) != null) {
                windowManager.removeViewImmediate(next);
            }
        }
        this.mFloatingWindowSet.clear();
    }

    public static void init(int i16) {
        synchronized (INIT_LOCK) {
            if (!mHasInited) {
                mHasInited = true;
                nativeGlobalInit(i16);
            }
        }
    }

    private static boolean isCustomPreprocessSupportedBufferType(int i16) {
        return i16 == 1 || i16 == 2 || i16 == 3;
    }

    private static boolean isCustomPreprocessSupportedFormatType(int i16) {
        return i16 == 1 || i16 == 4 || i16 == 5 || i16 == 2;
    }

    private static boolean isCustomRenderSupportedBufferType(int i16) {
        return i16 == 1 || i16 == 2 || i16 == 3;
    }

    private static boolean isCustomRenderSupportedFormatType(int i16) {
        return i16 == 1 || i16 == 4 || i16 == 5 || i16 == 2;
    }

    public static boolean isInUIThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static /* synthetic */ void lambda$enterRoom$0(TrtcCloudJni trtcCloudJni) {
        trtcCloudJni.onEnterRoom(-3316);
        trtcCloudJni.onError(-3316, "enter room param null");
    }

    public static /* synthetic */ void lambda$onSnapshotComplete$2(TRTCCloudListener.TRTCSnapshotListener tRTCSnapshotListener, Bitmap bitmap) {
        if (tRTCSnapshotListener != null) {
            tRTCSnapshotListener.onSnapshotComplete(bitmap);
        }
    }

    private static native String nativeCallExperimentalAPI(long j16, String str);

    private static native void nativeConnectOtherRoom(long j16, String str);

    private static native long nativeCreateAudioEffectManager(long j16);

    private static native long nativeCreateBeautyManager(long j16);

    private static native long nativeCreateDeviceManager(long j16);

    private static native long nativeCreatePipeline(TrtcCloudJni trtcCloudJni, boolean z16);

    private static native long nativeCreateSubCloud(TrtcCloudJni trtcCloudJni, long j16);

    private static native void nativeDestroyPipeline(long j16);

    private static native void nativeDisconnectOtherRoom(long j16);

    private static native void nativeEnable3DSpatialAudioEffect(long j16, boolean z16);

    private static native void nativeEnableAudioFrameNotification(long j16, boolean z16);

    private static native void nativeEnableAudioVolumeEvaluation(long j16, boolean z16, int i16, boolean z17, boolean z18, boolean z19);

    private static native void nativeEnableCustomAudioCapture(long j16, boolean z16);

    private static native void nativeEnableCustomAudioRendering(long j16, boolean z16);

    private static native void nativeEnableCustomVideoCapture(long j16, int i16, boolean z16);

    private static native void nativeEnableEncSmallVideoStream(long j16, boolean z16, VideoEncParams videoEncParams);

    private static native void nativeEnableMixExternalAudioFrame(long j16, boolean z16, boolean z17);

    private static native int nativeEnablePayloadPrivateEncryption(long j16, boolean z16, PayloadPrivateEncryptionConfig payloadPrivateEncryptionConfig);

    private static native void nativeEnableVideoCustomPreprocess(long j16, boolean z16, int i16, int i17, int i18);

    private static native void nativeEnableVideoCustomRender(long j16, boolean z16, String str, int i16, int i17, int i18);

    private static native void nativeEnterRoom(long j16, EnterRoomParams enterRoomParams, int i16);

    private static native void nativeExitRoom(long j16);

    private static native int nativeGetAudioCaptureVolume(long j16);

    private static native int nativeGetAudioPlayoutVolume(long j16);

    private static native void nativeGetCustomAudioRenderingFrame(long j16, byte[] bArr, int i16, int i17);

    private static native void nativeGlobalInit(int i16);

    private static native void nativeGlobalUninit();

    private static native int nativeMixExternalAudioFrame(long j16, AudioFrame audioFrame);

    private static native void nativeMuteAllRemoteAudio(long j16, boolean z16);

    private static native void nativeMuteAllRemoteVideoStreams(long j16, boolean z16);

    private static native void nativeMuteLocalAudio(long j16, boolean z16);

    private static native void nativeMuteLocalVideo(long j16, int i16, boolean z16);

    private static native void nativeMuteRemoteAudio(long j16, String str, boolean z16);

    private static native void nativeMuteRemoteVideoStream(long j16, String str, int i16, boolean z16);

    private static native void nativePauseScreenCapture(long j16, int i16);

    private static native void nativeResumeScreenCapture(long j16, int i16);

    private static native void nativeSendCustomAudioData(long j16, AudioFrame audioFrame);

    private static native boolean nativeSendCustomCmdMsg(long j16, int i16, byte[] bArr, boolean z16, boolean z17);

    private static native void nativeSendCustomVideoData(long j16, int i16, int i17, int i18, Object obj, int i19, int i26, int i27, int i28, long j17, byte[] bArr, ByteBuffer byteBuffer);

    private static native boolean nativeSendSEIMsg(long j16, byte[] bArr, int i16);

    private static native void nativeSet3DSpatialReceivingRange(long j16, String str, int i16);

    private static native void nativeSetAudioCaptureVolume(long j16, int i16);

    private static native void nativeSetAudioPlayoutVolume(long j16, int i16);

    private static native void nativeSetAudioQuality(long j16, int i16);

    private static native int nativeSetCapturedAudioFrameCallbackFormat(long j16, int i16, int i17, int i18, int i19);

    private static native void nativeSetConsoleEnabled(boolean z16);

    private static native void nativeSetDefaultStreamRecvMode(long j16, boolean z16, boolean z17);

    private static native void nativeSetGSensorMode(long j16, int i16, int i17);

    private static native void nativeSetGravitySensorAdaptiveMode(long j16, int i16);

    private static native void nativeSetListenerHandler(long j16, Handler handler);

    private static native int nativeSetLocalProcessedAudioFrameCallbackFormat(long j16, int i16, int i17, int i18, int i19);

    private static native void nativeSetLocalViewFillMode(long j16, int i16);

    private static native void nativeSetLocalViewMirror(long j16, int i16);

    private static native void nativeSetLocalViewRotation(long j16, int i16);

    private static native void nativeSetLogCompressEnabled(boolean z16);

    private static native void nativeSetLogLevel(int i16);

    private static native void nativeSetLogPath(String str);

    private static native void nativeSetMixExternalAudioVolume(long j16, int i16, int i17);

    private static native void nativeSetMixTranscodingConfig(long j16, TranscodingConfig transcodingConfig);

    private static native int nativeSetMixedPlayAudioFrameCallbackFormat(long j16, int i16, int i17, int i18, int i19);

    private static native void nativeSetNetworkQosParam(long j16, int i16, int i17);

    private static native void nativeSetPerspectiveCorrectionPoints(long j16, String str, float[] fArr, float[] fArr2);

    private static native void nativeSetPriorRemoteVideoStreamType(long j16, int i16);

    private static native void nativeSetRemoteAudioParallelParams(long j16, AudioParallelParams audioParallelParams);

    private static native void nativeSetRemoteAudioVolume(long j16, String str, int i16);

    private static native void nativeSetRemoteVideoStreamType(long j16, String str, int i16);

    private static native void nativeSetRemoteViewFillMode(long j16, String str, int i16, int i17);

    private static native void nativeSetRemoteViewMirror(long j16, String str, int i16, int i17);

    private static native void nativeSetRemoteViewRotation(long j16, String str, int i16, int i17);

    private static native void nativeSetVideoEncoderMirror(long j16, boolean z16);

    private static native void nativeSetVideoEncoderParams(long j16, int i16, VideoEncParams videoEncParams);

    private static native void nativeSetVideoEncoderRotation(long j16, int i16);

    private static native void nativeSetVideoMuteImage(long j16, Bitmap bitmap, int i16);

    private static native void nativeSetWatermark(long j16, Bitmap bitmap, int i16, float f16, float f17, float f18);

    private static native void nativeShowDashboardManager(long j16, int i16);

    private static native void nativeSnapshotVideo(long j16, String str, int i16, int i17, TRTCCloudListener.TRTCSnapshotListener tRTCSnapshotListener);

    private static native int nativeStartAudioRecording(long j16, AudioRecordingParams audioRecordingParams);

    private static native void nativeStartLocalAudio(long j16);

    private static native void nativeStartLocalAudioWithQuality(long j16, int i16);

    private static native void nativeStartLocalPreview(long j16, boolean z16, TXCloudVideoView tXCloudVideoView);

    private static native void nativeStartLocalRecording(long j16, LocalRecordingParams localRecordingParams);

    private static native void nativeStartPublishCDNStream(long j16, PublishCDNParams publishCDNParams);

    private static native void nativeStartPublishMediaStream(long j16, PublishTarget publishTarget, StreamEncoderParam streamEncoderParam, StreamMixingConfig streamMixingConfig);

    private static native void nativeStartPublishing(long j16, String str, int i16);

    private static native void nativeStartRemoteView(long j16, String str, int i16, TXCloudVideoView tXCloudVideoView);

    private static native void nativeStartRemoteViewWithoutStreamType(long j16, String str, TXCloudVideoView tXCloudVideoView);

    private static native void nativeStartScreenCapture(long j16, int i16, VideoEncParams videoEncParams, ScreenShareParams screenShareParams);

    private static native void nativeStartSpeedTest(long j16, SpeedTestParams speedTestParams);

    private static native void nativeStartSystemAudioLoopback(long j16);

    private static native void nativeStopAllRemoteView(long j16);

    private static native void nativeStopAudioRecording(long j16);

    private static native void nativeStopLocalAudio(long j16);

    private static native void nativeStopLocalPreview(long j16);

    private static native void nativeStopLocalRecording(long j16);

    private static native void nativeStopPublishCDNStream(long j16);

    private static native void nativeStopPublishMediaStream(long j16, String str);

    private static native void nativeStopPublishing(long j16);

    private static native void nativeStopRemoteView(long j16, String str, int i16);

    private static native void nativeStopRemoteViewWithoutStreamType(long j16, String str);

    private static native void nativeStopScreenCapture(long j16, int i16);

    private static native void nativeStopSpeedTest(long j16);

    private static native void nativeStopSystemAudioLoopback(long j16);

    private static native void nativeSwitchRole(long j16, int i16);

    private static native void nativeSwitchRoleWithPrivateMapKey(long j16, int i16, String str);

    private static native void nativeSwitchRoom(long j16, SwitchRoomConfig switchRoomConfig);

    private static native void nativeUpdateLocalView(long j16, TXCloudVideoView tXCloudVideoView);

    private static native void nativeUpdateOtherRoomForwardMode(long j16, String str);

    private static native void nativeUpdatePublishMediaStream(long j16, String str, PublishTarget publishTarget, StreamEncoderParam streamEncoderParam, StreamMixingConfig streamMixingConfig);

    private static native void nativeUpdateRemote3DSpatialPosition(long j16, String str, int[] iArr);

    private static native void nativeUpdateRemoteView(long j16, String str, int i16, TXCloudVideoView tXCloudVideoView);

    private static native void nativeUpdateSelf3DSpatialPosition(long j16, int[] iArr, float[] fArr, float[] fArr2, float[] fArr3);

    private void runOnListenerThread(Runnable runnable) {
        Handler handler = this.mListenerHandler;
        if (Looper.myLooper() != handler.getLooper()) {
            handler.post(runnable);
        } else {
            runnable.run();
        }
    }

    public static void setConsoleEnabled(boolean z16) {
        nativeSetConsoleEnabled(z16);
    }

    public static void setLogCompressEnabled(boolean z16) {
        nativeSetLogCompressEnabled(z16);
    }

    public static void setLogDirPath(String str) {
        nativeSetLogPath(str);
    }

    public static void setLogLevel(int i16) {
        nativeSetLogLevel(i16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showFloatingWindow(View view) {
        if (view == null) {
            return;
        }
        if (LiteavSystemInfo.getSystemOSVersionInt() >= 23 && !Settings.canDrawOverlays(view.getContext())) {
            LiteavLog.e(TAG, "can't show floating window for no drawing overlay permission");
            return;
        }
        if (this.mFloatingWindowSet.contains(view)) {
            LiteavLog.i(TAG, "the window has been added");
            return;
        }
        WindowManager windowManager = (WindowManager) view.getContext().getSystemService("window");
        if (windowManager == null) {
            LiteavLog.e(TAG, "get windowManager error");
            return;
        }
        this.mFloatingWindowSet.add(view);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(LiteavSystemInfo.getSystemOSVersionInt() >= 26 ? 2038 : LiteavSystemInfo.getSystemOSVersionInt() > 24 ? 2002 : TXLiveConstants.PLAY_EVT_PLAY_PROGRESS);
        layoutParams.flags = 8 | 262144;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        windowManager.addView(view, layoutParams);
    }

    public static void uninit() {
        synchronized (INIT_LOCK) {
            if (mHasInited) {
                mHasInited = false;
                nativeGlobalUninit();
            }
        }
    }

    public void addListener(TRTCCloudListener tRTCCloudListener) {
        if (tRTCCloudListener == null || this.mListenerList.contains(tRTCCloudListener)) {
            return;
        }
        this.mListenerList.add(tRTCCloudListener);
    }

    public String callExperimentalAPI(String str) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                return nativeCallExperimentalAPI(j16, str);
            }
            this.mJniReadLock.unlock();
            return null;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void connectOtherRoom(String str) {
        long j16 = this.mNativeTrtcCloudJni;
        if (j16 != 0) {
            nativeConnectOtherRoom(j16, str);
        }
    }

    public long createAudioEffectManager() {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            return j16 != 0 ? nativeCreateAudioEffectManager(j16) : 0L;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public long createBeautyManager() {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            return j16 != 0 ? nativeCreateBeautyManager(j16) : 0L;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public ByteBuffer createByteBuffer(int i16) {
        return ByteBuffer.allocateDirect(i16);
    }

    public long createDeviceManager() {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            return j16 != 0 ? nativeCreateDeviceManager(j16) : 0L;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public TRTCCloudDef.TRTCVideoFrame createTRTCVideoFrame(int i16, int i17, Object obj, int i18, int i19, int i26, int i27, long j16, byte[] bArr, ByteBuffer byteBuffer) {
        TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame = new TRTCCloudDef.TRTCVideoFrame();
        tRTCVideoFrame.pixelFormat = i16;
        tRTCVideoFrame.bufferType = i17;
        TRTCCloudDef.TRTCTexture tRTCTexture = new TRTCCloudDef.TRTCTexture();
        tRTCVideoFrame.texture = tRTCTexture;
        tRTCTexture.textureId = i18;
        if (obj instanceof EGLContext) {
            tRTCTexture.eglContext10 = (EGLContext) obj;
        } else if (LiteavSystemInfo.getSystemOSVersionInt() >= 17 && (obj instanceof android.opengl.EGLContext)) {
            tRTCVideoFrame.texture.eglContext14 = (android.opengl.EGLContext) obj;
        }
        tRTCVideoFrame.data = bArr;
        tRTCVideoFrame.buffer = byteBuffer;
        tRTCVideoFrame.width = i19;
        tRTCVideoFrame.height = i26;
        tRTCVideoFrame.timestamp = j16;
        tRTCVideoFrame.rotation = convertPixelFrameRotationToTRTCVideoRotation(k.a(i27));
        return tRTCVideoFrame;
    }

    public void destroy() {
        this.mJniWriteLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeDestroyPipeline(j16);
                this.mNativeTrtcCloudJni = 0L;
            }
            this.mListenerList.clear();
        } finally {
            this.mJniWriteLock.unlock();
        }
    }

    public void disconnectOtherRoom() {
        long j16 = this.mNativeTrtcCloudJni;
        if (j16 != 0) {
            nativeDisconnectOtherRoom(j16);
        }
    }

    public void enable3DSpatialAudioEffect(boolean z16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeEnable3DSpatialAudioEffect(j16, z16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void enableAudioVolumeEvaluation(boolean z16, TRTCCloudDef.TRTCAudioVolumeEvaluateParams tRTCAudioVolumeEvaluateParams) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0 && tRTCAudioVolumeEvaluateParams != null) {
                nativeEnableAudioVolumeEvaluation(j16, z16, tRTCAudioVolumeEvaluateParams.interval, tRTCAudioVolumeEvaluateParams.enableVadDetection, tRTCAudioVolumeEvaluateParams.enablePitchCalculation, tRTCAudioVolumeEvaluateParams.enableSpectrumCalculation);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void enableCustomAudioCapture(boolean z16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeEnableCustomAudioCapture(j16, z16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void enableCustomAudioRendering(boolean z16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeEnableCustomAudioRendering(j16, z16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void enableCustomVideoCapture(int i16, boolean z16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeEnableCustomVideoCapture(j16, i16, z16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int enableEncSmallVideoStream(boolean z16, TRTCCloudDef.TRTCVideoEncParam tRTCVideoEncParam) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeEnableEncSmallVideoStream(j16, z16, tRTCVideoEncParam == null ? null : new VideoEncParams(tRTCVideoEncParam));
            }
            this.mJniReadLock.unlock();
            return 0;
        } catch (Throwable th6) {
            this.mJniReadLock.unlock();
            throw th6;
        }
    }

    public void enableMixExternalAudioFrame(boolean z16, boolean z17) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeEnableMixExternalAudioFrame(j16, z16, z17);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int enablePayloadPrivateEncryption(boolean z16, TRTCCloudDef.TRTCPayloadPrivateEncryptionConfig tRTCPayloadPrivateEncryptionConfig) {
        int iNativeEnablePayloadPrivateEncryption;
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                iNativeEnablePayloadPrivateEncryption = nativeEnablePayloadPrivateEncryption(j16, z16, tRTCPayloadPrivateEncryptionConfig == null ? null : new PayloadPrivateEncryptionConfig(tRTCPayloadPrivateEncryptionConfig));
            } else {
                iNativeEnablePayloadPrivateEncryption = -1;
            }
            return iNativeEnablePayloadPrivateEncryption;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void enterRoom(TRTCCloudDef.TRTCParams tRTCParams, int i16) {
        if (tRTCParams == null) {
            LiteavLog.e(TAG, "enterRoom param is null");
            runOnListenerThread(com.tencent.liteav.trtc.a.a(this));
            return;
        }
        this.mJniReadLock.lock();
        try {
            this.mLocalUserId = tRTCParams.userId;
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeEnterRoom(j16, new EnterRoomParams(tRTCParams), i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void exitRoom() {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeExitRoom(j16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int getAudioCaptureVolume() {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            return j16 != 0 ? nativeGetAudioCaptureVolume(j16) : 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int getAudioPlayoutVolume() {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            return j16 != 0 ? nativeGetAudioPlayoutVolume(j16) : 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void getCustomAudioRenderingFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeGetCustomAudioRenderingFrame(j16, tRTCAudioFrame.data, tRTCAudioFrame.sampleRate, tRTCAudioFrame.channel);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int getFrameBufferType(TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame) {
        return tRTCVideoFrame.bufferType;
    }

    public byte[] getFrameByteArray(TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame) {
        return tRTCVideoFrame.data;
    }

    public ByteBuffer getFrameByteBuffer(TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame) {
        return tRTCVideoFrame.buffer;
    }

    public Object getFrameEglContext(TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame) {
        return LiteavSystemInfo.getSystemOSVersionInt() >= 17 ? tRTCVideoFrame.texture.eglContext14 : tRTCVideoFrame.texture.eglContext10;
    }

    public int getFrameHeight(TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame) {
        return tRTCVideoFrame.height;
    }

    public int getFramePixelFormat(TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame) {
        return tRTCVideoFrame.pixelFormat;
    }

    public long getFramePts(TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame) {
        return tRTCVideoFrame.timestamp;
    }

    public int getFrameRotation(TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame) {
        return covertTRTCVideoRotationToPixelFrameRotation(tRTCVideoFrame.rotation).mValue;
    }

    public int getFrameTextureId(TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame) {
        return tRTCVideoFrame.texture.textureId;
    }

    public int getFrameWidth(TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame) {
        return tRTCVideoFrame.width;
    }

    public long getTrtcCloudJni() {
        this.mJniReadLock.lock();
        try {
            return this.mNativeTrtcCloudJni;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int mixExternalAudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                return nativeMixExternalAudioFrame(j16, new AudioFrame(tRTCAudioFrame));
            }
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void muteAllRemoteAudio(boolean z16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeMuteAllRemoteAudio(j16, z16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void muteAllRemoteVideoStreams(boolean z16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeMuteAllRemoteVideoStreams(j16, z16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void muteLocalAudio(boolean z16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeMuteLocalAudio(j16, z16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void muteLocalVideo(int i16, boolean z16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeMuteLocalVideo(j16, i16, z16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void muteRemoteAudio(String str, boolean z16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeMuteRemoteAudio(j16, str, z16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void muteRemoteVideoStream(String str, int i16, boolean z16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeMuteRemoteVideoStream(j16, str, i16, z16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void onAudioCaptureProcessedData(byte[] bArr, long j16, int i16, int i17) {
        TRTCCloudListener.TRTCAudioFrameListener tRTCAudioFrameListener = this.mAudioFrameListener;
        if (tRTCAudioFrameListener == null) {
            return;
        }
        TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame = new TRTCCloudDef.TRTCAudioFrame();
        tRTCAudioFrame.data = bArr;
        tRTCAudioFrame.timestamp = j16;
        tRTCAudioFrame.sampleRate = i16;
        tRTCAudioFrame.channel = i17;
        tRTCAudioFrameListener.onCapturedAudioFrame(tRTCAudioFrame);
    }

    public void onAudioMixedAllData(byte[] bArr, int i16, int i17) {
        TRTCCloudListener.TRTCAudioFrameListener tRTCAudioFrameListener = this.mAudioFrameListener;
        if (tRTCAudioFrameListener == null) {
            return;
        }
        TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame = new TRTCCloudDef.TRTCAudioFrame();
        tRTCAudioFrame.data = bArr;
        tRTCAudioFrame.timestamp = 0L;
        tRTCAudioFrame.sampleRate = i16;
        tRTCAudioFrame.channel = i17;
        tRTCAudioFrameListener.onMixedAllAudioFrame(tRTCAudioFrame);
    }

    public void onAudioPlayoutData(byte[] bArr, long j16, int i16, int i17) {
        TRTCCloudListener.TRTCAudioFrameListener tRTCAudioFrameListener = this.mAudioFrameListener;
        if (tRTCAudioFrameListener == null) {
            return;
        }
        TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame = new TRTCCloudDef.TRTCAudioFrame();
        tRTCAudioFrame.data = bArr;
        tRTCAudioFrame.timestamp = j16;
        tRTCAudioFrame.sampleRate = i16;
        tRTCAudioFrame.channel = i17;
        tRTCAudioFrameListener.onMixedPlayAudioFrame(tRTCAudioFrame);
    }

    public void onAudioRemoteStreamData(String str, byte[] bArr, long j16, int i16, int i17, byte[] bArr2) {
        TRTCCloudListener.TRTCAudioFrameListener tRTCAudioFrameListener = this.mAudioFrameListener;
        if (tRTCAudioFrameListener == null) {
            return;
        }
        TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame = new TRTCCloudDef.TRTCAudioFrame();
        tRTCAudioFrame.data = bArr;
        tRTCAudioFrame.timestamp = j16;
        tRTCAudioFrame.sampleRate = i16;
        tRTCAudioFrame.channel = i17;
        tRTCAudioFrame.extraData = bArr2;
        tRTCAudioFrameListener.onRemoteUserAudioFrame(tRTCAudioFrame, str);
    }

    public void onAudioRouteChanged(int i16, int i17) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onAudioRouteChanged(i16, i17);
        }
    }

    public void onCameraDidReady() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onCameraDidReady();
        }
    }

    public void onCdnStreamStateChanged(String str, int i16, int i17, String str2, String str3) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onCdnStreamStateChanged(str, i16, i17, str2, null);
        }
    }

    public void onConnectOtherRoom(String str, int i16, String str2) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onConnectOtherRoom(str, i16, str2);
        }
    }

    public void onConnectionLost() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onConnectionLost();
        }
    }

    public void onConnectionRecovery() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onConnectionRecovery();
        }
    }

    public void onDisConnectOtherRoom(int i16, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onDisConnectOtherRoom(i16, str);
        }
    }

    public void onEarMonitoringData(byte[] bArr, int i16, int i17) {
        TRTCCloudListener.TRTCAudioFrameListener tRTCAudioFrameListener = this.mAudioFrameListener;
        if (tRTCAudioFrameListener == null) {
            return;
        }
        TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame = new TRTCCloudDef.TRTCAudioFrame();
        tRTCAudioFrame.data = bArr;
        tRTCAudioFrame.timestamp = 0L;
        tRTCAudioFrame.sampleRate = i16;
        tRTCAudioFrame.channel = i17;
        tRTCAudioFrameListener.onVoiceEarMonitorAudioFrame(tRTCAudioFrame);
    }

    public void onEnterRoom(int i16) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onEnterRoom(i16);
        }
    }

    public void onError(int i16, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onError(i16, str, null);
        }
    }

    public void onExitRoom(int i16) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onExitRoom(i16);
        }
        synchronized (this.mLocalVideoRenderListenerWrapper) {
            this.mLocalVideoRenderListenerWrapper.f28147d = null;
        }
        synchronized (this.mRemoteVideoRenderListenerMap) {
            this.mRemoteVideoRenderListenerMap.clear();
        }
    }

    public void onFirstAudioFrame(String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onFirstAudioFrame(str);
        }
    }

    public void onFirstVideoFrame(String str, int i16, int i17, int i18) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onFirstVideoFrame(str, i16, i17, i18);
        }
    }

    public void onGLContextCreated() {
        synchronized (this.mVideoFrameListenerWrapper) {
            this.mCalledGLCreatedFrameListener = this.mVideoFrameListenerWrapper.f28147d;
        }
        LiteavLog.i(TAG, "onGLContextCreated " + this.mCalledGLCreatedFrameListener);
        TRTCCloudListener.TRTCVideoFrameListener tRTCVideoFrameListener = this.mCalledGLCreatedFrameListener;
        if (tRTCVideoFrameListener != null) {
            tRTCVideoFrameListener.onGLContextCreated();
        }
    }

    public void onGLContextDestroy() {
        LiteavLog.i(TAG, "onGLContextDestroy " + this.mCalledGLCreatedFrameListener);
        TRTCCloudListener.TRTCVideoFrameListener tRTCVideoFrameListener = this.mCalledGLCreatedFrameListener;
        if (tRTCVideoFrameListener != null) {
            tRTCVideoFrameListener.onGLContextDestory();
            this.mCalledGLCreatedFrameListener = null;
        }
    }

    public byte[] onLocalAudioStreamData(byte[] bArr, long j16, int i16, int i17) {
        TRTCCloudListener.TRTCAudioFrameListener tRTCAudioFrameListener = this.mAudioFrameListener;
        if (tRTCAudioFrameListener == null) {
            return null;
        }
        TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame = new TRTCCloudDef.TRTCAudioFrame();
        tRTCAudioFrame.data = bArr;
        tRTCAudioFrame.timestamp = j16;
        tRTCAudioFrame.sampleRate = i16;
        tRTCAudioFrame.channel = i17;
        tRTCAudioFrameListener.onLocalProcessedAudioFrame(tRTCAudioFrame);
        byte[] bArr2 = tRTCAudioFrame.extraData;
        if (bArr2 == null) {
            return null;
        }
        if (bArr2.length <= 100) {
            return bArr2;
        }
        LiteavLog.w(TAG, "Audioframe.extraData length need to be under 100!");
        return null;
    }

    public void onLocalRecordBegin(int i16, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onLocalRecordBegin(i16, str);
        }
    }

    public void onLocalRecordComplete(int i16, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onLocalRecordComplete(i16, str);
        }
    }

    public void onLocalRecordFragment(String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onLocalRecordFragment(str);
        }
    }

    public void onLocalRecording(long j16, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onLocalRecording(j16, str);
        }
    }

    public void onMicDidReady() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onMicDidReady();
        }
    }

    public void onMissCustomCmdMsg(String str, int i16, int i17, int i18) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onMissCustomCmdMsg(str, i16, i17, i18);
        }
    }

    public void onNetworkQuality(int i16, String[] strArr, int[] iArr) {
        if (CopyOnReadListeners().size() == 0) {
            return;
        }
        TRTCCloudDef.TRTCQuality tRTCQuality = new TRTCCloudDef.TRTCQuality();
        tRTCQuality.userId = "";
        tRTCQuality.quality = i16;
        ArrayList<TRTCCloudDef.TRTCQuality> arrayList = new ArrayList<>();
        if (strArr != null && strArr.length != 0 && iArr != null && iArr.length != 0 && iArr.length == strArr.length) {
            for (int i17 = 0; i17 < strArr.length; i17++) {
                TRTCCloudDef.TRTCQuality tRTCQuality2 = new TRTCCloudDef.TRTCQuality();
                tRTCQuality2.userId = strArr[i17];
                tRTCQuality2.quality = iArr[i17];
                arrayList.add(tRTCQuality2);
            }
        }
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onNetworkQuality(tRTCQuality, arrayList);
        }
    }

    public void onPreprocessVideoFrame(int i16, TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame, TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame2) {
        TRTCCloudListener.TRTCVideoFrameListener tRTCVideoFrameListener = this.mCalledGLCreatedFrameListener;
        if (tRTCVideoFrameListener == null || tRTCVideoFrameListener == null) {
            return;
        }
        tRTCVideoFrameListener.onProcessVideoFrame(tRTCVideoFrame, tRTCVideoFrame2);
    }

    public void onRecvCustomCmdMsg(String str, int i16, int i17, byte[] bArr) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onRecvCustomCmdMsg(str, i16, i17, bArr);
        }
    }

    public void onRemoteAudioStatusUpdated(String str, int i16, int i17) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onRemoteAudioStatusUpdated(str, i16, i17, null);
        }
    }

    public void onRemoteVideoStatusUpdated(String str, int i16, int i17, int i18) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onRemoteVideoStatusUpdated(str, i16, i17, i18, null);
        }
    }

    public void onRenderVideoFrame(String str, int i16, TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame) {
        TRTCCloudListener.TRTCVideoRenderListener tRTCVideoRenderListener;
        if (TextUtils.isEmpty(str)) {
            str = this.mLocalUserId;
            tRTCVideoRenderListener = this.mLocalVideoRenderListenerWrapper.f28147d;
        } else {
            a<TRTCCloudListener.TRTCVideoRenderListener> aVar = this.mRemoteVideoRenderListenerMap.get(str);
            tRTCVideoRenderListener = aVar == null ? null : aVar.f28147d;
        }
        if (tRTCVideoRenderListener != null) {
            tRTCVideoRenderListener.onRenderVideoFrame(str, i16, tRTCVideoFrame);
        }
    }

    public void onSEIMessageReceived(byte[] bArr, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onRecvSEIMsg(str, bArr);
        }
    }

    public void onScreenCapturePaused() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onScreenCapturePaused();
        }
    }

    public void onScreenCaptureResumed() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onScreenCaptureResumed();
        }
    }

    public void onScreenCaptureStarted() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onScreenCaptureStarted();
        }
    }

    public void onScreenCaptureStopped(int i16) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onScreenCaptureStopped(i16);
        }
    }

    public void onSendFirstLocalAudioFrame() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onSendFirstLocalAudioFrame();
        }
    }

    public void onSendFirstLocalVideoFrame(int i16) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onSendFirstLocalVideoFrame(i16);
        }
    }

    public void onSetMixTranscodingConfig(int i16, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onSetMixTranscodingConfig(i16, str);
        }
    }

    public void onSnapshotComplete(TRTCCloudListener.TRTCSnapshotListener tRTCSnapshotListener, Bitmap bitmap) {
        runOnListenerThread(d.a(tRTCSnapshotListener, bitmap));
    }

    public void onSpeedTest(SpeedTestResult speedTestResult, int i16, int i17) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onSpeedTest(speedTestResult.f28134a, i16, i17);
        }
    }

    public void onSpeedTestResult(SpeedTestResult speedTestResult) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onSpeedTestResult(speedTestResult.f28134a);
        }
    }

    public void onStartPublishCDNStream(int i16, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onStartPublishCDNStream(i16, str);
        }
    }

    public void onStartPublishMediaStream(String str, int i16, String str2, String str3) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onStartPublishMediaStream(str, i16, str2, extraToBundle(str3));
        }
    }

    public void onStartPublishing(int i16, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onStartPublishing(i16, str);
        }
    }

    public void onStatistics(Statistics statistics) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onStatistics(statistics.f28135a);
        }
    }

    public void onStopPublishCDNStream(int i16, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onStopPublishCDNStream(i16, str);
        }
    }

    public void onStopPublishMediaStream(String str, int i16, String str2, String str3) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onStopPublishMediaStream(str, i16, str2, extraToBundle(str3));
        }
    }

    public void onStopPublishing(int i16, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onStopPublishing(i16, str);
        }
    }

    public void onSwitchRole(int i16, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onSwitchRole(i16, str);
        }
    }

    public void onSwitchRoom(int i16, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onSwitchRoom(i16, str);
        }
    }

    public void onTryToReconnect() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onTryToReconnect();
        }
    }

    public void onUpdateOtherRoomForwardMode(int i16, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUpdateOtherRoomForwardMode(i16, str);
        }
    }

    public void onUpdatePublishMediaStream(String str, int i16, String str2, String str3) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUpdatePublishMediaStream(str, i16, str2, extraToBundle(str3));
        }
    }

    public void onUserAudioAvailable(String str, boolean z16) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUserAudioAvailable(str, z16);
        }
    }

    public void onUserEnter(String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUserEnter(str);
        }
    }

    public void onUserExit(String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUserExit(str, 0);
        }
    }

    public void onUserOffline(String str, int i16) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onRemoteUserLeaveRoom(str, i16);
        }
    }

    public void onUserOnline(String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onRemoteUserEnterRoom(str);
        }
    }

    public void onUserSubStreamAvailable(String str, boolean z16) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUserSubStreamAvailable(str, z16);
        }
    }

    public void onUserVideoAvailable(String str, boolean z16) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUserVideoAvailable(str, z16);
        }
    }

    public void onUserVideoSizeChanged(String str, int i16, int i17, int i18) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUserVideoSizeChanged(str, i16, i17, i18);
        }
    }

    public void onUserVoiceVolume(String[] strArr, int[] iArr, int[] iArr2, float[] fArr, float[][] fArr2, int i16) {
        String str;
        if (strArr == null || iArr == null) {
            return;
        }
        if (strArr.length != iArr.length) {
            throw new IllegalArgumentException("Invalid parameter, userIds and volumes do not match.");
        }
        ArrayList<TRTCCloudDef.TRTCVolumeInfo> arrayList = new ArrayList<>();
        for (int i17 = 0; i17 < strArr.length; i17++) {
            TRTCCloudDef.TRTCVolumeInfo tRTCVolumeInfo = new TRTCCloudDef.TRTCVolumeInfo();
            if (!strArr[i17].isEmpty() || (str = this.mLocalUserId) == null || str.isEmpty()) {
                tRTCVolumeInfo.userId = strArr[i17];
            } else {
                tRTCVolumeInfo.userId = this.mLocalUserId;
            }
            tRTCVolumeInfo.volume = iArr[i17];
            tRTCVolumeInfo.vad = iArr2[i17];
            tRTCVolumeInfo.pitch = fArr[i17];
            tRTCVolumeInfo.spectrumData = fArr2[i17];
            arrayList.add(tRTCVolumeInfo);
        }
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUserVoiceVolume(arrayList, i16);
        }
    }

    public void onWarning(int i16, String str, Bundle bundle) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onWarning(i16, str, bundle);
        }
    }

    public void pauseScreenCapture(int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativePauseScreenCapture(j16, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void removeListener(TRTCCloudListener tRTCCloudListener) {
        if (tRTCCloudListener == null || !this.mListenerList.contains(tRTCCloudListener)) {
            return;
        }
        this.mListenerList.remove(tRTCCloudListener);
    }

    public void resumeScreenCapture(int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeResumeScreenCapture(j16, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void sendCustomAudioData(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSendCustomAudioData(j16, new AudioFrame(tRTCAudioFrame));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public boolean sendCustomCmdMsg(int i16, byte[] bArr, boolean z16, boolean z17) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                return nativeSendCustomCmdMsg(j16, i16, bArr, z16, z17);
            }
            this.mJniReadLock.unlock();
            return false;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void sendCustomVideoData(int i16, TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame) {
        int i17;
        Object obj;
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                TRTCCloudDef.TRTCTexture tRTCTexture = tRTCVideoFrame.texture;
                if (tRTCTexture != null) {
                    int i18 = tRTCTexture.textureId;
                    Object obj2 = tRTCTexture.eglContext10;
                    if (obj2 == null) {
                        obj2 = tRTCTexture.eglContext14;
                    }
                    i17 = i18;
                    obj = obj2;
                } else {
                    i17 = -1;
                    obj = null;
                }
                nativeSendCustomVideoData(j16, i16, tRTCVideoFrame.pixelFormat, tRTCVideoFrame.bufferType, obj, i17, tRTCVideoFrame.width, tRTCVideoFrame.height, covertTRTCVideoRotationToPixelFrameRotation(tRTCVideoFrame.rotation).mValue, tRTCVideoFrame.timestamp, tRTCVideoFrame.data, tRTCVideoFrame.buffer);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public boolean sendSEIMsg(byte[] bArr, int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                return nativeSendSEIMsg(j16, bArr, i16);
            }
            this.mJniReadLock.unlock();
            return false;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void set3DSpatialReceivingRange(String str, int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSet3DSpatialReceivingRange(j16, str, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setAudioCaptureVolume(int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetAudioCaptureVolume(j16, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setAudioFrameListener(TRTCCloudListener.TRTCAudioFrameListener tRTCAudioFrameListener) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                this.mAudioFrameListener = tRTCAudioFrameListener;
                nativeEnableAudioFrameNotification(j16, tRTCAudioFrameListener != null);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setAudioPlayoutVolume(int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetAudioPlayoutVolume(j16, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setAudioQuality(int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetAudioQuality(j16, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int setCapturedAudioFrameCallbackFormat(int i16, int i17, int i18, int i19) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            return j16 != 0 ? nativeSetCapturedAudioFrameCallbackFormat(j16, i16, i17, i18, i19) : 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setDefaultStreamRecvMode(boolean z16, boolean z17) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetDefaultStreamRecvMode(j16, z16, z17);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setGSensorMode(int i16, int i17) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetGSensorMode(j16, i16, i17);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setGravitySensorAdaptiveMode(int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetGravitySensorAdaptiveMode(j16, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setListener(TRTCCloudListener tRTCCloudListener) {
        this.mListener = tRTCCloudListener;
    }

    public void setListenerHandler(Handler handler) {
        this.mJniReadLock.lock();
        if (handler == null) {
            this.mListenerHandler = new Handler(Looper.getMainLooper());
        } else {
            this.mListenerHandler = handler;
        }
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetListenerHandler(j16, handler);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int setLocalProcessedAudioFrameCallbackFormat(int i16, int i17, int i18, int i19) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            return j16 != 0 ? nativeSetLocalProcessedAudioFrameCallbackFormat(j16, i16, i17, i18, i19) : 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int setLocalVideoProcessListener(int i16, int i17, int i18, TRTCCloudListener.TRTCVideoFrameListener tRTCVideoFrameListener) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeTrtcCloudJni != 0) {
                if (!isCustomPreprocessSupportedFormatType(i17)) {
                    this.mJniReadLock.unlock();
                    return TXLiteAVCode.ERR_PIXEL_FORMAT_UNSUPPORTED;
                }
                if (!isCustomPreprocessSupportedBufferType(i18)) {
                    this.mJniReadLock.unlock();
                    return TXLiteAVCode.ERR_BUFFER_TYPE_UNSUPPORTED;
                }
                synchronized (this.mVideoFrameListenerWrapper) {
                    a<TRTCCloudListener.TRTCVideoFrameListener> aVar = this.mVideoFrameListenerWrapper;
                    if (aVar.f28147d != null) {
                        nativeEnableVideoCustomPreprocess(this.mNativeTrtcCloudJni, false, aVar.f28144a, aVar.f28145b, aVar.f28146c);
                    }
                    a<TRTCCloudListener.TRTCVideoFrameListener> aVar2 = this.mVideoFrameListenerWrapper;
                    aVar2.f28147d = tRTCVideoFrameListener;
                    aVar2.f28144a = i16;
                    aVar2.f28145b = i17;
                    aVar2.f28146c = i18;
                    if (tRTCVideoFrameListener != 0) {
                        nativeEnableVideoCustomPreprocess(this.mNativeTrtcCloudJni, true, i16, i17, i18);
                    }
                }
            }
            return 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086 A[Catch: all -> 0x00a9, Merged into TryCatch #1 {all -> 0x00ac, blocks: (B:3:0x000d, B:8:0x001c, B:12:0x002a, B:16:0x0038, B:17:0x003a, B:41:0x00ab, B:18:0x003b, B:20:0x0041, B:22:0x0045, B:30:0x0052, B:31:0x0054, B:33:0x0056, B:34:0x007c, B:36:0x0086, B:37:0x00a6), top: B:46:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int setLocalVideoRenderListener(int r24, int r25, com.tencent.trtc.TRTCCloudListener.TRTCVideoRenderListener r26) {
        /*
            r23 = this;
            r1 = r23
            r0 = r24
            r8 = r25
            r2 = r26
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r3 = r1.mJniReadLock
            r3.lock()
            long r3 = r1.mNativeTrtcCloudJni     // Catch: java.lang.Throwable -> Lac
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r9 = 0
            if (r3 != 0) goto L1c
        L16:
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r1.mJniReadLock
            r0.unlock()
            return r9
        L1c:
            boolean r3 = isCustomRenderSupportedFormatType(r24)     // Catch: java.lang.Throwable -> Lac
            if (r3 != 0) goto L2a
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r1.mJniReadLock
            r0.unlock()
            r0 = -1327(0xfffffffffffffad1, float:NaN)
            return r0
        L2a:
            boolean r3 = isCustomRenderSupportedBufferType(r25)     // Catch: java.lang.Throwable -> Lac
            if (r3 != 0) goto L38
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r1.mJniReadLock
            r0.unlock()
            r0 = -1328(0xfffffffffffffad0, float:NaN)
            return r0
        L38:
            com.tencent.liteav.trtc.TrtcCloudJni$a<com.tencent.trtc.TRTCCloudListener$TRTCVideoRenderListener> r10 = r1.mLocalVideoRenderListenerWrapper     // Catch: java.lang.Throwable -> Lac
            monitor-enter(r10)     // Catch: java.lang.Throwable -> Lac
            com.tencent.liteav.trtc.TrtcCloudJni$a<com.tencent.trtc.TRTCCloudListener$TRTCVideoRenderListener> r3 = r1.mLocalVideoRenderListenerWrapper     // Catch: java.lang.Throwable -> La9
            T r4 = r3.f28147d     // Catch: java.lang.Throwable -> La9
            if (r4 == 0) goto L7c
            int r4 = r3.f28145b     // Catch: java.lang.Throwable -> La9
            if (r4 != r0) goto L4c
            int r5 = r3.f28146c     // Catch: java.lang.Throwable -> La9
            if (r5 == r8) goto L4a
            goto L4c
        L4a:
            r5 = r9
            goto L4d
        L4c:
            r5 = 1
        L4d:
            if (r5 != 0) goto L56
            if (r2 != 0) goto L52
            goto L56
        L52:
            r3.f28147d = r2     // Catch: java.lang.Throwable -> La9
            monitor-exit(r10)     // Catch: java.lang.Throwable -> La9
            goto L16
        L56:
            long r11 = r1.mNativeTrtcCloudJni     // Catch: java.lang.Throwable -> La9
            r13 = 0
            java.lang.String r14 = ""
            r15 = 0
            int r3 = r3.f28146c     // Catch: java.lang.Throwable -> La9
            r16 = r4
            r17 = r3
            nativeEnableVideoCustomRender(r11, r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> La9
            long r3 = r1.mNativeTrtcCloudJni     // Catch: java.lang.Throwable -> La9
            r18 = 0
            java.lang.String r19 = ""
            r20 = 2
            com.tencent.liteav.trtc.TrtcCloudJni$a<com.tencent.trtc.TRTCCloudListener$TRTCVideoRenderListener> r5 = r1.mLocalVideoRenderListenerWrapper     // Catch: java.lang.Throwable -> La9
            int r6 = r5.f28145b     // Catch: java.lang.Throwable -> La9
            int r5 = r5.f28146c     // Catch: java.lang.Throwable -> La9
            r16 = r3
            r21 = r6
            r22 = r5
            nativeEnableVideoCustomRender(r16, r18, r19, r20, r21, r22)     // Catch: java.lang.Throwable -> La9
        L7c:
            com.tencent.liteav.trtc.TrtcCloudJni$a<com.tencent.trtc.TRTCCloudListener$TRTCVideoRenderListener> r3 = r1.mLocalVideoRenderListenerWrapper     // Catch: java.lang.Throwable -> La9
            r3.f28147d = r2     // Catch: java.lang.Throwable -> La9
            r3.f28145b = r0     // Catch: java.lang.Throwable -> La9
            r3.f28146c = r8     // Catch: java.lang.Throwable -> La9
            if (r2 == 0) goto La6
            long r2 = r1.mNativeTrtcCloudJni     // Catch: java.lang.Throwable -> La9
            r4 = 1
            java.lang.String r5 = ""
            r6 = 0
            r7 = r24
            r8 = r25
            nativeEnableVideoCustomRender(r2, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> La9
            long r11 = r1.mNativeTrtcCloudJni     // Catch: java.lang.Throwable -> La9
            r13 = 1
            java.lang.String r14 = ""
            r15 = 2
            com.tencent.liteav.trtc.TrtcCloudJni$a<com.tencent.trtc.TRTCCloudListener$TRTCVideoRenderListener> r0 = r1.mLocalVideoRenderListenerWrapper     // Catch: java.lang.Throwable -> La9
            int r2 = r0.f28145b     // Catch: java.lang.Throwable -> La9
            int r0 = r0.f28146c     // Catch: java.lang.Throwable -> La9
            r16 = r2
            r17 = r0
            nativeEnableVideoCustomRender(r11, r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> La9
        La6:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> La9
            goto L16
        La9:
            r0 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> La9
            throw r0     // Catch: java.lang.Throwable -> Lac
        Lac:
            r0 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r2 = r1.mJniReadLock
            r2.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.trtc.TrtcCloudJni.setLocalVideoRenderListener(int, int, com.tencent.trtc.TRTCCloudListener$TRTCVideoRenderListener):int");
    }

    public void setLocalViewFillMode(int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetLocalViewFillMode(j16, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setLocalViewMirror(int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetLocalViewMirror(j16, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setLocalViewRotation(int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetLocalViewRotation(j16, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setMixExternalAudioVolume(int i16, int i17) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetMixExternalAudioVolume(j16, i16, i17);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setMixTranscodingConfig(TRTCCloudDef.TRTCTranscodingConfig tRTCTranscodingConfig) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetMixTranscodingConfig(j16, tRTCTranscodingConfig == null ? null : new TranscodingConfig(tRTCTranscodingConfig));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int setMixedPlayAudioFrameCallbackFormat(int i16, int i17, int i18, int i19) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            return j16 != 0 ? nativeSetMixedPlayAudioFrameCallbackFormat(j16, i16, i17, i18, i19) : 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setNetworkQosParam(TRTCCloudDef.TRTCNetworkQosParam tRTCNetworkQosParam) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0 && tRTCNetworkQosParam != null) {
                nativeSetNetworkQosParam(j16, tRTCNetworkQosParam.preference, tRTCNetworkQosParam.controlMode);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setPerspectiveCorrectionPoints(String str, PointF[] pointFArr, PointF[] pointFArr2) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                List listAsList = null;
                float[] fArrA = f.a(pointFArr == null ? null : Arrays.asList(pointFArr));
                if (pointFArr2 != null) {
                    listAsList = Arrays.asList(pointFArr2);
                }
                nativeSetPerspectiveCorrectionPoints(j16, str, fArrA, f.a(listAsList));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int setPriorRemoteVideoStreamType(int i16) {
        long j16 = this.mNativeTrtcCloudJni;
        if (j16 == 0) {
            return 0;
        }
        nativeSetPriorRemoteVideoStreamType(j16, i16);
        return 0;
    }

    public void setRemoteAudioParallelParams(TRTCCloudDef.TRTCAudioParallelParams tRTCAudioParallelParams) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0 && tRTCAudioParallelParams != null) {
                nativeSetRemoteAudioParallelParams(j16, new AudioParallelParams(tRTCAudioParallelParams));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setRemoteAudioVolume(String str, int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetRemoteAudioVolume(j16, str, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int setRemoteVideoRenderListener(String str, int i16, int i17, TRTCCloudListener.TRTCVideoRenderListener tRTCVideoRenderListener) {
        this.mJniReadLock.lock();
        try {
            byte b16 = 0;
            if (this.mNativeTrtcCloudJni != 0) {
                if (TextUtils.isEmpty(str)) {
                    this.mJniReadLock.unlock();
                    return -3319;
                }
                if (!isCustomRenderSupportedFormatType(i16)) {
                    this.mJniReadLock.unlock();
                    return TXLiteAVCode.ERR_PIXEL_FORMAT_UNSUPPORTED;
                }
                if (!isCustomRenderSupportedBufferType(i17)) {
                    this.mJniReadLock.unlock();
                    return TXLiteAVCode.ERR_BUFFER_TYPE_UNSUPPORTED;
                }
                synchronized (this.mRemoteVideoRenderListenerMap) {
                    a<TRTCCloudListener.TRTCVideoRenderListener> aVar = this.mRemoteVideoRenderListenerMap.get(str);
                    if (aVar != null) {
                        int i18 = aVar.f28145b;
                        if (((i18 == i16 && aVar.f28146c == i17) ? false : true) || tRTCVideoRenderListener == 0) {
                            nativeEnableVideoCustomRender(this.mNativeTrtcCloudJni, false, str, 0, i18, aVar.f28146c);
                            nativeEnableVideoCustomRender(this.mNativeTrtcCloudJni, false, str, 2, aVar.f28145b, aVar.f28146c);
                        } else {
                            aVar.f28147d = tRTCVideoRenderListener;
                            this.mRemoteVideoRenderListenerMap.put(str, aVar);
                        }
                    }
                    if (tRTCVideoRenderListener != 0) {
                        a<TRTCCloudListener.TRTCVideoRenderListener> aVar2 = new a<>(b16);
                        aVar2.f28147d = tRTCVideoRenderListener;
                        aVar2.f28145b = i16;
                        aVar2.f28146c = i17;
                        nativeEnableVideoCustomRender(this.mNativeTrtcCloudJni, true, str, 0, i16, i17);
                        nativeEnableVideoCustomRender(this.mNativeTrtcCloudJni, true, str, 2, aVar2.f28145b, aVar2.f28146c);
                        this.mRemoteVideoRenderListenerMap.put(str, aVar2);
                    } else {
                        this.mRemoteVideoRenderListenerMap.remove(str);
                    }
                }
            }
            return 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int setRemoteVideoStreamType(String str, int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetRemoteVideoStreamType(j16, str, i16);
            }
            this.mJniReadLock.unlock();
            return 0;
        } catch (Throwable th6) {
            this.mJniReadLock.unlock();
            throw th6;
        }
    }

    public void setRemoteViewFillMode(String str, int i16, int i17) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetRemoteViewFillMode(j16, str, i16, i17);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setRemoteViewMirror(String str, int i16, int i17) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetRemoteViewMirror(j16, str, i16, i17);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setRemoteViewRotation(String str, int i16, int i17) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetRemoteViewRotation(j16, str, i16, i17);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setVideoEncoderMirror(boolean z16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetVideoEncoderMirror(j16, z16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setVideoEncoderParams(int i16, TRTCCloudDef.TRTCVideoEncParam tRTCVideoEncParam) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0 && tRTCVideoEncParam != null) {
                nativeSetVideoEncoderParams(j16, i16, new VideoEncParams(tRTCVideoEncParam));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setVideoEncoderRotation(int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetVideoEncoderRotation(j16, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setVideoMuteImage(Bitmap bitmap, int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetVideoMuteImage(j16, bitmap, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setWatermark(Bitmap bitmap, int i16, float f16, float f17, float f18) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSetWatermark(j16, bitmap, i16, f16, f17, f18);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void showDashboardManager(int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeShowDashboardManager(j16, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void snapshotVideo(String str, int i16, int i17, TRTCCloudListener.TRTCSnapshotListener tRTCSnapshotListener) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSnapshotVideo(j16, str, i16, i17, tRTCSnapshotListener);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int startAudioRecording(TRTCCloudDef.TRTCAudioRecordingParams tRTCAudioRecordingParams) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0 && tRTCAudioRecordingParams != null) {
                return nativeStartAudioRecording(j16, new AudioRecordingParams(tRTCAudioRecordingParams));
            }
            this.mJniReadLock.unlock();
            return 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startLocalAudio(int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStartLocalAudioWithQuality(j16, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startLocalPreview(boolean z16, TXCloudVideoView tXCloudVideoView) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStartLocalPreview(j16, z16, tXCloudVideoView);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startLocalRecording(TRTCCloudDef.TRTCLocalRecordingParams tRTCLocalRecordingParams) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0 && tRTCLocalRecordingParams != null) {
                nativeStartLocalRecording(j16, new LocalRecordingParams(tRTCLocalRecordingParams));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startPublishCDNStream(TRTCCloudDef.TRTCPublishCDNParam tRTCPublishCDNParam) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0 && tRTCPublishCDNParam != null) {
                nativeStartPublishCDNStream(j16, new PublishCDNParams(tRTCPublishCDNParam));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startPublishMediaStream(TRTCCloudDef.TRTCPublishTarget tRTCPublishTarget, TRTCCloudDef.TRTCStreamEncoderParam tRTCStreamEncoderParam, TRTCCloudDef.TRTCStreamMixingConfig tRTCStreamMixingConfig) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                StreamMixingConfig streamMixingConfig = null;
                PublishTarget publishTarget = tRTCPublishTarget == null ? null : new PublishTarget(tRTCPublishTarget);
                StreamEncoderParam streamEncoderParam = tRTCStreamEncoderParam == null ? null : new StreamEncoderParam(tRTCStreamEncoderParam);
                if (tRTCStreamMixingConfig != null) {
                    streamMixingConfig = new StreamMixingConfig(tRTCStreamMixingConfig);
                }
                nativeStartPublishMediaStream(j16, publishTarget, streamEncoderParam, streamMixingConfig);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startPublishing(String str, int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStartPublishing(j16, str, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startRemoteView(String str, int i16, TXCloudVideoView tXCloudVideoView) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStartRemoteView(j16, str, i16, tXCloudVideoView);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startScreenCapture(int i16, TRTCCloudDef.TRTCVideoEncParam tRTCVideoEncParam, TRTCCloudDef.TRTCScreenShareParams tRTCScreenShareParams) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeTrtcCloudJni != 0) {
                ScreenShareParams screenShareParams = tRTCScreenShareParams != null ? new ScreenShareParams(tRTCScreenShareParams) : null;
                if (tRTCVideoEncParam == null) {
                    nativeStartScreenCapture(this.mNativeTrtcCloudJni, i16, null, screenShareParams);
                    LiteavLog.w(TAG, "startScreenCapture encParams is null");
                } else {
                    nativeStartScreenCapture(this.mNativeTrtcCloudJni, i16, new VideoEncParams(tRTCVideoEncParam), screenShareParams);
                }
            }
            if (tRTCScreenShareParams != null) {
                ThreadUtils.runOnUiThread(b.a(this, tRTCScreenShareParams));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startSpeedTest(TRTCCloudDef.TRTCSpeedTestParams tRTCSpeedTestParams) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0 && tRTCSpeedTestParams != null) {
                nativeStartSpeedTest(j16, new SpeedTestParams(tRTCSpeedTestParams));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startSystemAudioLoopback() {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStartSystemAudioLoopback(j16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopAllRemoteView() {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStopAllRemoteView(j16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopAudioRecording() {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStopAudioRecording(j16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopLocalAudio() {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStopLocalAudio(j16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopLocalPreview() {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStopLocalPreview(j16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopLocalRecording() {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStopLocalRecording(j16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopPublishCDNStream() {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStopPublishCDNStream(j16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopPublishMediaStream(String str) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStopPublishMediaStream(j16, str);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopPublishing() {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStopPublishing(j16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopRemoteView(String str, int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStopRemoteView(j16, str, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopScreenCapture(int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStopScreenCapture(j16, i16);
            }
            this.mJniReadLock.unlock();
            ThreadUtils.runOnUiThread(c.a(this));
        } catch (Throwable th6) {
            this.mJniReadLock.unlock();
            throw th6;
        }
    }

    public void stopSpeedTest() {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStopSpeedTest(j16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopSystemAudioLoopback() {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStopSystemAudioLoopback(j16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void switchRole(int i16) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSwitchRole(j16, i16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void switchRoom(TRTCCloudDef.TRTCSwitchRoomConfig tRTCSwitchRoomConfig) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0 && tRTCSwitchRoomConfig != null) {
                nativeSwitchRoom(j16, new SwitchRoomConfig(tRTCSwitchRoomConfig));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void updateLocalView(TXCloudVideoView tXCloudVideoView) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeUpdateLocalView(j16, tXCloudVideoView);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void updateOtherRoomForwardMode(String str) {
        long j16 = this.mNativeTrtcCloudJni;
        if (j16 != 0) {
            nativeUpdateOtherRoomForwardMode(j16, str);
        }
    }

    public void updatePublishMediaStream(String str, TRTCCloudDef.TRTCPublishTarget tRTCPublishTarget, TRTCCloudDef.TRTCStreamEncoderParam tRTCStreamEncoderParam, TRTCCloudDef.TRTCStreamMixingConfig tRTCStreamMixingConfig) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeUpdatePublishMediaStream(j16, str, tRTCPublishTarget == null ? null : new PublishTarget(tRTCPublishTarget), tRTCStreamEncoderParam == null ? null : new StreamEncoderParam(tRTCStreamEncoderParam), tRTCStreamMixingConfig == null ? null : new StreamMixingConfig(tRTCStreamMixingConfig));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void updateRemote3DSpatialPosition(String str, int[] iArr) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0 && iArr != null) {
                nativeUpdateRemote3DSpatialPosition(j16, str, iArr);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void updateRemoteView(String str, int i16, TXCloudVideoView tXCloudVideoView) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeUpdateRemoteView(j16, str, i16, tXCloudVideoView);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void updateSelf3DSpatialPosition(int[] iArr, float[] fArr, float[] fArr2, float[] fArr3) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0 && iArr != null && fArr != null && fArr2 != null && fArr3 != null) {
                nativeUpdateSelf3DSpatialPosition(j16, iArr, fArr, fArr2, fArr3);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public TrtcCloudJni(long j16, boolean z16) {
        this.mNativeTrtcCloudJni = 0L;
        this.mLocalUserId = "";
        this.mListenerList = new CopyOnWriteArrayList();
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.mJniWriteLock = reentrantReadWriteLock.writeLock();
        this.mFloatingWindowSet = new HashSet<>();
        if (j16 == 0) {
            this.mNativeTrtcCloudJni = nativeCreatePipeline(this, z16);
        } else {
            this.mNativeTrtcCloudJni = nativeCreateSubCloud(this, j16);
        }
        byte b16 = 0;
        this.mVideoFrameListenerWrapper = new a<>(b16);
        this.mLocalVideoRenderListenerWrapper = new a<>(b16);
        this.mRemoteVideoRenderListenerMap = new HashMap();
        this.mListenerHandler = new Handler(Looper.getMainLooper());
    }

    /* loaded from: classes3.dex */
    public static class SpeedTestParams {

        /* renamed from: a, reason: collision with root package name */
        private final TRTCCloudDef.TRTCSpeedTestParams f28132a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f28133b;

        public SpeedTestParams(TRTCCloudDef.TRTCSpeedTestParams tRTCSpeedTestParams) {
            this.f28132a = tRTCSpeedTestParams;
            this.f28133b = false;
        }

        public int getExpectedDownBandwidth() {
            return this.f28132a.expectedDownBandwidth;
        }

        public int getExpectedUpBandwidth() {
            return this.f28132a.expectedUpBandwidth;
        }

        public boolean getIsCalledFromDeprecatedApi() {
            return this.f28133b;
        }

        public int getSDKAppId() {
            return this.f28132a.sdkAppId;
        }

        public int getScene() {
            return this.f28132a.scene;
        }

        public String getUserId() {
            return this.f28132a.userId;
        }

        public String getUserSig() {
            return this.f28132a.userSig;
        }

        public SpeedTestParams(int i16, String str, String str2) {
            TRTCCloudDef.TRTCSpeedTestParams tRTCSpeedTestParams = new TRTCCloudDef.TRTCSpeedTestParams();
            this.f28132a = tRTCSpeedTestParams;
            tRTCSpeedTestParams.sdkAppId = i16;
            tRTCSpeedTestParams.userId = str;
            tRTCSpeedTestParams.userSig = str2;
            tRTCSpeedTestParams.scene = 1;
            this.f28133b = true;
        }
    }

    public void startLocalAudio() {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStartLocalAudio(j16);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startRemoteView(String str, TXCloudVideoView tXCloudVideoView) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStartRemoteViewWithoutStreamType(j16, str, tXCloudVideoView);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startSpeedTest(int i16, String str, String str2) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStartSpeedTest(j16, new SpeedTestParams(i16, str, str2));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopRemoteView(String str) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeStopRemoteViewWithoutStreamType(j16, str);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void switchRole(int i16, String str) {
        this.mJniReadLock.lock();
        try {
            long j16 = this.mNativeTrtcCloudJni;
            if (j16 != 0) {
                nativeSwitchRoleWithPrivateMapKey(j16, i16, str);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }
}
