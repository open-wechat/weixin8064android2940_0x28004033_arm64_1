package com.tencent.liteav.videoproducer.encoder;

import android.media.MediaFormat;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.videobase.common.CodecType;
import com.tencent.liteav.videobase.common.EncodedVideoFrame;
import com.tencent.liteav.videobase.videobase.e;

@JNINamespace("liteav::video")
/* loaded from: classes13.dex */
public interface VideoEncoderDef {

    public enum BitrateMode {
        UNKNOWN(-1),
        CBR(0),
        VBR(1),
        CQ(2);


        /* renamed from: e, reason: collision with root package name */
        private static final BitrateMode[] f28624e = values();
        public int mValue;

        BitrateMode(int i16) {
            this.mValue = i16;
        }

        public static BitrateMode a(int i16) {
            for (BitrateMode bitrateMode : f28624e) {
                if (i16 == bitrateMode.mValue) {
                    return bitrateMode;
                }
            }
            return VBR;
        }
    }

    /* loaded from: classes6.dex */
    public static class EncodeAbility {

        /* renamed from: a, reason: collision with root package name */
        public boolean f28626a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f28627b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f28628c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f28629d;

        public boolean isSupportHwHEVC() {
            return this.f28629d;
        }

        public boolean isSupportRPS() {
            return this.f28626a;
        }

        public boolean isSupportSVC() {
            return this.f28627b;
        }

        public boolean isSupportSwHEVC() {
            return this.f28628c;
        }
    }

    public enum EncodeScene {
        kCameraRealTime(0),
        kScreenRealTime(1);

        int mValue;

        EncodeScene(int i16) {
            this.mValue = i16;
        }

        public static EncodeScene a(int i16) {
            for (EncodeScene encodeScene : values()) {
                if (encodeScene.mValue == i16) {
                    return encodeScene;
                }
            }
            return kCameraRealTime;
        }
    }

    public enum EncoderComplexity {
        UNKNOWN(65535),
        HYPER_FAST(0),
        ULTRA_FAST(1),
        SUPER_FAST(2),
        VERY_FAST(3),
        FAST(4);

        final int mValue;

        EncoderComplexity(int i16) {
            this.mValue = i16;
        }

        public static EncoderComplexity a(int i16) {
            for (EncoderComplexity encoderComplexity : values()) {
                if (encoderComplexity.mValue == i16) {
                    return encoderComplexity;
                }
            }
            return UNKNOWN;
        }
    }

    public enum EncoderProfile {
        PROFILE_BASELINE(1),
        PROFILE_MAIN(2),
        PROFILE_HIGH(3),
        PROFILE_BASELINERPS(11),
        PROFILE_MAINRPS(12),
        PROFILE_HIGHRPS(13);


        /* renamed from: g, reason: collision with root package name */
        private static final EncoderProfile[] f28646g = values();
        int mValue;

        EncoderProfile(int i16) {
            this.mValue = i16;
        }

        public static EncoderProfile a(int i16) {
            for (EncoderProfile encoderProfile : f28646g) {
                if (i16 == encoderProfile.mValue) {
                    return encoderProfile;
                }
            }
            return PROFILE_BASELINE;
        }
    }

    public static class EncoderProperty {

        /* renamed from: a, reason: collision with root package name */
        public a f28648a;

        /* renamed from: b, reason: collision with root package name */
        public ReferenceStrategy f28649b;

        /* renamed from: c, reason: collision with root package name */
        public CodecType f28650c;

        public int getCodecType() {
            return this.f28650c.mValue;
        }

        public int getEncoderType() {
            return this.f28648a.value;
        }

        public int getReferenceStrategy() {
            return this.f28649b.mValue;
        }
    }

    public enum ReferenceStrategy {
        FIX_GOP(0),
        RPS(1),
        SVC(2),
        UNLIMITED_GOP(3);


        /* renamed from: e, reason: collision with root package name */
        private static final ReferenceStrategy[] f28655e = values();
        int mValue;

        ReferenceStrategy(int i16) {
            this.mValue = i16;
        }

        public static ReferenceStrategy a(int i16) {
            for (ReferenceStrategy referenceStrategy : f28655e) {
                if (i16 == referenceStrategy.mValue) {
                    return referenceStrategy;
                }
            }
            return FIX_GOP;
        }
    }

    /* loaded from: classes6.dex */
    public enum a {
        HARDWARE(1),
        SOFTWARE(2);

        int value;

        a(int i16) {
            this.value = i16;
        }
    }

    public static abstract class b {
        public void onBitrateModeUpdated(BitrateMode bitrateMode) {
        }

        public void onEncodedFail(e.a aVar) {
        }

        public void onEncodedNAL(EncodedVideoFrame encodedVideoFrame, boolean z16) {
        }

        public void onOutputFormatChanged(MediaFormat mediaFormat) {
        }
    }
}
