package com.tencent.liteav.trtc;

import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloudDef;
import com.tencent.trtc.TXChorusMusicPlayer;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

@JNINamespace("liteav::chorus")
/* loaded from: classes14.dex */
public class TXChorusMusicPlayerImpl extends TXChorusMusicPlayer {
    private static final String TAG = "TXChorusMusicPlayerImpl";
    private final ChorusPlayerListener mListener = new ChorusPlayerListener((byte) 0);
    private long mNativePtr;
    private TRTCCloud mSubTRTCCloud;
    private TRTCCloud mTRTCCloud;

    /* renamed from: com.tencent.liteav.trtc.TXChorusMusicPlayerImpl$1 */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f28111a;

        /* renamed from: b */
        static final /* synthetic */ int[] f28112b;

        static {
            int[] iArr = new int[TXChorusMusicPlayer.TXChorusMusicTrack.values().length];
            f28112b = iArr;
            try {
                iArr[TXChorusMusicPlayer.TXChorusMusicTrack.TXChorusAccompaniment.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28112b[TXChorusMusicPlayer.TXChorusMusicTrack.TXChorusOriginalSong.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[TXChorusMusicPlayer.TXChorusRole.values().length];
            f28111a = iArr2;
            try {
                iArr2[TXChorusMusicPlayer.TXChorusRole.TXChorusRoleLeadSinger.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28111a[TXChorusMusicPlayer.TXChorusRole.TXChorusRoleBackSinger.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f28111a[TXChorusMusicPlayer.TXChorusRole.TXChorusRoleAnchor.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f28111a[TXChorusMusicPlayer.TXChorusRole.TXChorusRoleAudience.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class EnterRoomParams {

        /* renamed from: a */
        private final TRTCCloudDef.TRTCParams f28114a;

        public EnterRoomParams(TRTCCloudDef.TRTCParams tRTCParams) {
            this.f28114a = tRTCParams;
        }

        public String getBusinessInfo() {
            return this.f28114a.businessInfo;
        }

        public String getPrivateMapKey() {
            return this.f28114a.privateMapKey;
        }

        public int getRole() {
            return this.f28114a.role;
        }

        public int getRoomId() {
            return this.f28114a.roomId;
        }

        public int getSdkAppId() {
            return this.f28114a.sdkAppId;
        }

        public String getStrRoomId() {
            return this.f28114a.strRoomId;
        }

        public String getStreamId() {
            return this.f28114a.streamId;
        }

        public String getUserDefineRecordId() {
            return this.f28114a.userDefineRecordId;
        }

        public String getUserId() {
            return this.f28114a.userId;
        }

        public String getUserSig() {
            return this.f28114a.userSig;
        }
    }

    public static class TXChorusLyricCharacterList {

        /* renamed from: a */
        final List<TXChorusMusicPlayer.TXChorusLyricCharacter> f28115a;

        public TXChorusLyricCharacterList(int i16) {
            this.f28115a = new ArrayList(i16);
        }

        public void add(int i16, long j16, long j17, String str) {
            TXChorusMusicPlayer.TXChorusLyricCharacter tXChorusLyricCharacter = new TXChorusMusicPlayer.TXChorusLyricCharacter();
            tXChorusLyricCharacter.startTimeMs = j16;
            tXChorusLyricCharacter.durationMs = j17;
            tXChorusLyricCharacter.utf8Character = str;
            this.f28115a.add(i16, tXChorusLyricCharacter);
        }

        public List<TXChorusMusicPlayer.TXChorusLyricCharacter> getChorusLyricCharacterList() {
            return this.f28115a;
        }
    }

    public static class TXLyricLineList {

        /* renamed from: a */
        final List<TXChorusMusicPlayer.TXLyricLine> f28116a;

        public TXLyricLineList(int i16) {
            this.f28116a = new ArrayList(i16);
        }

        public void add(int i16, long j16, long j17, List<TXChorusMusicPlayer.TXChorusLyricCharacter> list) {
            TXChorusMusicPlayer.TXLyricLine tXLyricLine = new TXChorusMusicPlayer.TXLyricLine();
            tXLyricLine.startTimeMs = j16;
            tXLyricLine.durationMs = j17;
            tXLyricLine.characterArray = list;
            this.f28116a.add(i16, tXLyricLine);
        }

        public List<TXChorusMusicPlayer.TXLyricLine> getLyricLineList() {
            return this.f28116a;
        }
    }

    public static class TXReferencePitchList {

        /* renamed from: a */
        final List<TXChorusMusicPlayer.TXReferencePitch> f28117a;

        public TXReferencePitchList(int i16) {
            this.f28117a = new ArrayList(i16);
        }

        public void add(int i16, long j16, long j17, int i17) {
            TXChorusMusicPlayer.TXReferencePitch tXReferencePitch = new TXChorusMusicPlayer.TXReferencePitch();
            tXReferencePitch.startTimeMs = j16;
            tXReferencePitch.durationMs = j17;
            tXReferencePitch.referencePitch = i17;
            this.f28117a.add(i16, tXReferencePitch);
        }

        public List<TXChorusMusicPlayer.TXReferencePitch> getTXReferencePitchList() {
            return this.f28117a;
        }
    }

    private TXChorusMusicPlayerImpl(TRTCCloud tRTCCloud, String str, TXChorusMusicPlayer.ITXChorusPlayerListener iTXChorusPlayerListener) {
        long nativePointer;
        long nativePointer2 = 0;
        this.mNativePtr = 0L;
        this.mTRTCCloud = null;
        this.mSubTRTCCloud = null;
        if (tRTCCloud == null) {
            return;
        }
        this.mTRTCCloud = tRTCCloud;
        try {
            nativePointer = parseNativePointer(tRTCCloud.callExperimentalAPI("{\"api\":\"getNativeHandle\"}"));
        } catch (Throwable th6) {
            LiteavLog.e(TAG, "get main trtcCloud native handle fail.", th6);
            nativePointer = 0;
        }
        try {
            TRTCCloud tRTCCloudCreateSubCloud = tRTCCloud.createSubCloud();
            this.mSubTRTCCloud = tRTCCloudCreateSubCloud;
            nativePointer2 = parseNativePointer(tRTCCloudCreateSubCloud.callExperimentalAPI("{\"api\":\"getNativeHandle\"}"));
        } catch (Throwable th7) {
            LiteavLog.e(TAG, "get sub trtcCloud native handle fail.", th7);
        }
        ChorusPlayerListener chorusPlayerListener = this.mListener;
        chorusPlayerListener.f28113a = iTXChorusPlayerListener;
        this.mNativePtr = nativeCreate(nativePointer, nativePointer2, str, chorusPlayerListener);
    }

    public static TXChorusMusicPlayer.TXChorusError convertIntValueToTXChorusError(int i16) {
        switch (i16) {
            case 1:
                return TXChorusMusicPlayer.TXChorusError.TXChorusErrorInvalidParameters;
            case 2:
                return TXChorusMusicPlayer.TXChorusError.TXChorusErrorTrtcCloudNotFound;
            case 3:
                return TXChorusMusicPlayer.TXChorusError.TXChorusErrorRestrictedToLeadSinger;
            case 4:
                return TXChorusMusicPlayer.TXChorusError.TXChorusErrorMusicPreloadRequired;
            case 5:
                return TXChorusMusicPlayer.TXChorusError.TXChorusErrorMusicLoadFailed;
            case 6:
                return TXChorusMusicPlayer.TXChorusError.TXChorusErrorMusicDecodeFailed;
            case 7:
                return TXChorusMusicPlayer.TXChorusError.TXChorusErrorEnterRoomFailed;
            case 8:
                return TXChorusMusicPlayer.TXChorusError.TXChorusErrorRoomDisconnected;
            case 9:
                return TXChorusMusicPlayer.TXChorusError.TXChorusErrorTrtcError;
            default:
                LiteavLog.w(TAG, "chorus error value is undefined. chorusErrorValue=".concat(String.valueOf(i16)));
                return null;
        }
    }

    public static TXChorusMusicPlayer create(TRTCCloud tRTCCloud, String str, TXChorusMusicPlayer.ITXChorusPlayerListener iTXChorusPlayerListener) {
        return new TXChorusMusicPlayerImpl(tRTCCloud, str, iTXChorusPlayerListener);
    }

    private static int getTXChorusMusicTrackIntValue(TXChorusMusicPlayer.TXChorusMusicTrack tXChorusMusicTrack) {
        if (tXChorusMusicTrack == null) {
            LiteavLog.w(TAG, "music track enum is null. musicTrack=".concat(String.valueOf(tXChorusMusicTrack)));
            return -1;
        }
        int i16 = AnonymousClass1.f28112b[tXChorusMusicTrack.ordinal()];
        int i17 = 1;
        if (i16 != 1) {
            i17 = 2;
            if (i16 != 2) {
                LiteavLog.w(TAG, "music track enum is unknown. musicTrack=".concat(String.valueOf(tXChorusMusicTrack)));
                return -1;
            }
        }
        return i17;
    }

    private static int getTXChorusRoleIntValue(TXChorusMusicPlayer.TXChorusRole tXChorusRole) {
        if (tXChorusRole == null) {
            LiteavLog.w(TAG, "chorus role enum is null. chorusRole=".concat(String.valueOf(tXChorusRole)));
            return -1;
        }
        int i16 = AnonymousClass1.f28111a[tXChorusRole.ordinal()];
        int i17 = 1;
        if (i16 != 1) {
            i17 = 2;
            if (i16 != 2) {
                i17 = 3;
                if (i16 != 3) {
                    i17 = 4;
                    if (i16 != 4) {
                        LiteavLog.w(TAG, "chorus role enum is unknown. chorusRole=".concat(String.valueOf(tXChorusRole)));
                        return -1;
                    }
                }
            }
        }
        return i17;
    }

    private static native void nativeCallExperimentalAPI(long j16, String str);

    private static native long nativeCreate(long j16, long j17, String str, ChorusPlayerListener chorusPlayerListener);

    private static native void nativeDestroy(long j16);

    private static native void nativeLoadExternalMusic(long j16, String str, String str2, String str3, boolean z16, int i16);

    private static native void nativeLoadMusic(long j16, String str, String str2, String str3, String str4);

    private static native void nativePause(long j16);

    private static native void nativeResume(long j16);

    private static native void nativeSeek(long j16, long j17);

    private static native void nativeSetChorusRole(long j16, int i16, EnterRoomParams enterRoomParams);

    private static native void nativeSetMusicPitch(long j16, float f16);

    private static native void nativeSetPlayoutVolume(long j16, int i16);

    private static native void nativeSetPublishVolume(long j16, int i16);

    private static native void nativeStart(long j16);

    private static native void nativeStop(long j16);

    private static native void nativeSwitchMusicTrack(long j16, int i16);

    private static long parseNativePointer(String str) {
        try {
            BigInteger bigInteger = new BigInteger(str);
            if (bigInteger.bitLength() <= 64) {
                return bigInteger.longValue();
            }
            LiteavLog.e(TAG, "Parsing pointer exceeding 64 bits. native pointer is ".concat(String.valueOf(str)));
            return 0L;
        } catch (Throwable th6) {
            LiteavLog.e(TAG, "Parsing pointer fail. native pointer is ".concat(String.valueOf(str)), th6);
            return 0L;
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void callExperimentalAPI(String str) {
        long j16 = this.mNativePtr;
        if (j16 != 0) {
            nativeCallExperimentalAPI(j16, str);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void destroy() {
        TRTCCloud tRTCCloud;
        long j16 = this.mNativePtr;
        if (j16 != 0) {
            nativeDestroy(j16);
            this.mNativePtr = 0L;
        }
        TRTCCloud tRTCCloud2 = this.mTRTCCloud;
        if (tRTCCloud2 != null && (tRTCCloud = this.mSubTRTCCloud) != null) {
            tRTCCloud2.destroySubCloud(tRTCCloud);
            this.mSubTRTCCloud = null;
            this.mTRTCCloud = null;
        }
        this.mListener.f28113a = null;
    }

    public void finalize() throws Throwable {
        super.finalize();
        long j16 = this.mNativePtr;
        if (j16 != 0) {
            LiteavLog.w(TAG, "object is not destroyed. will be memory leak. native pointer is %#x.", Long.valueOf(j16));
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void loadExternalMusic(TXChorusMusicPlayer.TXChorusExternalMusicParams tXChorusExternalMusicParams) {
        long j16 = this.mNativePtr;
        if (j16 != 0 && tXChorusExternalMusicParams != null) {
            nativeLoadExternalMusic(j16, tXChorusExternalMusicParams.musicId, tXChorusExternalMusicParams.musicUrl, tXChorusExternalMusicParams.accompanyUrl, tXChorusExternalMusicParams.isEncrypted, tXChorusExternalMusicParams.encryptBlockLength);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void loadMusic(TXChorusMusicPlayer.TXChorusCopyrightedMusicParams tXChorusCopyrightedMusicParams) {
        long j16 = this.mNativePtr;
        if (j16 != 0 && tXChorusCopyrightedMusicParams != null) {
            nativeLoadMusic(j16, tXChorusCopyrightedMusicParams.musicId, tXChorusCopyrightedMusicParams.playToken, tXChorusCopyrightedMusicParams.copyrightedLicenseKey, tXChorusCopyrightedMusicParams.copyrightedLicenseUrl);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void pause() {
        long j16 = this.mNativePtr;
        if (j16 != 0) {
            nativePause(j16);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void resume() {
        long j16 = this.mNativePtr;
        if (j16 != 0) {
            nativeResume(j16);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void seek(long j16) {
        long j17 = this.mNativePtr;
        if (j17 != 0) {
            nativeSeek(j17, j16);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void setChorusRole(TXChorusMusicPlayer.TXChorusRole tXChorusRole, TRTCCloudDef.TRTCParams tRTCParams) {
        if (this.mNativePtr != 0 && tXChorusRole != null) {
            nativeSetChorusRole(this.mNativePtr, getTXChorusRoleIntValue(tXChorusRole), tRTCParams != null ? new EnterRoomParams(tRTCParams) : null);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public void setListener(TXChorusMusicPlayer.ITXChorusPlayerListener iTXChorusPlayerListener) {
        this.mListener.f28113a = iTXChorusPlayerListener;
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void setMusicPitch(float f16) {
        long j16 = this.mNativePtr;
        if (j16 != 0) {
            nativeSetMusicPitch(j16, f16);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void setPlayoutVolume(int i16) {
        long j16 = this.mNativePtr;
        if (j16 != 0) {
            nativeSetPlayoutVolume(j16, i16);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void setPublishVolume(int i16) {
        long j16 = this.mNativePtr;
        if (j16 != 0) {
            nativeSetPublishVolume(j16, i16);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void start() {
        long j16 = this.mNativePtr;
        if (j16 != 0) {
            nativeStart(j16);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void stop() {
        long j16 = this.mNativePtr;
        if (j16 != 0) {
            nativeStop(j16);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void switchMusicTrack(TXChorusMusicPlayer.TXChorusMusicTrack tXChorusMusicTrack) {
        long j16 = this.mNativePtr;
        if (j16 != 0 && tXChorusMusicTrack != null) {
            nativeSwitchMusicTrack(j16, getTXChorusMusicTrackIntValue(tXChorusMusicTrack));
        }
    }

    public static class ChorusPlayerListener {

        /* renamed from: a */
        TXChorusMusicPlayer.ITXChorusPlayerListener f28113a;

        private ChorusPlayerListener() {
            this.f28113a = null;
        }

        public void onChorusError(int i16, String str) {
            TXChorusMusicPlayer.ITXChorusPlayerListener iTXChorusPlayerListener = this.f28113a;
            if (iTXChorusPlayerListener != null) {
                iTXChorusPlayerListener.onChorusError(TXChorusMusicPlayerImpl.convertIntValueToTXChorusError(i16), str);
            }
        }

        public void onChorusMusicLoadProgress(String str, float f16) {
            TXChorusMusicPlayer.ITXChorusPlayerListener iTXChorusPlayerListener = this.f28113a;
            if (iTXChorusPlayerListener != null) {
                iTXChorusPlayerListener.onChorusMusicLoadProgress(str, f16);
            }
        }

        public void onChorusMusicLoadSucceed(String str, List<TXChorusMusicPlayer.TXLyricLine> list, List<TXChorusMusicPlayer.TXReferencePitch> list2) {
            TXChorusMusicPlayer.ITXChorusPlayerListener iTXChorusPlayerListener = this.f28113a;
            if (iTXChorusPlayerListener != null) {
                iTXChorusPlayerListener.onChorusMusicLoadSucceed(str, list, list2);
            }
        }

        public void onChorusPaused() {
            TXChorusMusicPlayer.ITXChorusPlayerListener iTXChorusPlayerListener = this.f28113a;
            if (iTXChorusPlayerListener != null) {
                iTXChorusPlayerListener.onChorusPaused();
            }
        }

        public void onChorusRequireLoadMusic(String str) {
            TXChorusMusicPlayer.ITXChorusPlayerListener iTXChorusPlayerListener = this.f28113a;
            if (iTXChorusPlayerListener != null) {
                iTXChorusPlayerListener.onChorusRequireLoadMusic(str);
            }
        }

        public void onChorusResumed() {
            TXChorusMusicPlayer.ITXChorusPlayerListener iTXChorusPlayerListener = this.f28113a;
            if (iTXChorusPlayerListener != null) {
                iTXChorusPlayerListener.onChorusResumed();
            }
        }

        public void onChorusStarted() {
            TXChorusMusicPlayer.ITXChorusPlayerListener iTXChorusPlayerListener = this.f28113a;
            if (iTXChorusPlayerListener != null) {
                iTXChorusPlayerListener.onChorusStarted();
            }
        }

        public void onChorusStopped() {
            TXChorusMusicPlayer.ITXChorusPlayerListener iTXChorusPlayerListener = this.f28113a;
            if (iTXChorusPlayerListener != null) {
                iTXChorusPlayerListener.onChorusStopped();
            }
        }

        public void onMusicProgressUpdated(long j16, long j17) {
            TXChorusMusicPlayer.ITXChorusPlayerListener iTXChorusPlayerListener = this.f28113a;
            if (iTXChorusPlayerListener != null) {
                iTXChorusPlayerListener.onMusicProgressUpdated(j16, j17);
            }
        }

        public void onNetworkQualityUpdated(int i16, int i17, int i18) {
            TXChorusMusicPlayer.ITXChorusPlayerListener iTXChorusPlayerListener = this.f28113a;
            if (iTXChorusPlayerListener != null) {
                iTXChorusPlayerListener.onNetworkQualityUpdated(i16, i17, i18);
            }
        }

        public void onVoicePitchUpdated(int i16, boolean z16, long j16) {
            TXChorusMusicPlayer.ITXChorusPlayerListener iTXChorusPlayerListener = this.f28113a;
            if (iTXChorusPlayerListener != null) {
                iTXChorusPlayerListener.onVoicePitchUpdated(i16, z16, j16);
            }
        }

        public void onVoiceScoreUpdated(int i16, int i17, int i18) {
            TXChorusMusicPlayer.ITXChorusPlayerListener iTXChorusPlayerListener = this.f28113a;
            if (iTXChorusPlayerListener != null) {
                iTXChorusPlayerListener.onVoiceScoreUpdated(i16, i17, i18);
            }
        }

        public void shouldDecryptAudioData(ByteBuffer byteBuffer) {
            TXChorusMusicPlayer.ITXChorusPlayerListener iTXChorusPlayerListener = this.f28113a;
            if (iTXChorusPlayerListener != null) {
                iTXChorusPlayerListener.shouldDecryptAudioData(byteBuffer);
            }
        }

        public /* synthetic */ ChorusPlayerListener(byte b16) {
            this();
        }
    }
}
