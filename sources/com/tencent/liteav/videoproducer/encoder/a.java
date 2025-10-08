package com.tencent.liteav.videoproducer.encoder;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.util.Pair;
import com.google.android.gms.common.Scopes;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videoproducer.encoder.VideoEncoderDef;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    boolean f28660a = true;

    /* renamed from: b, reason: collision with root package name */
    boolean f28661b = true;

    /* renamed from: c, reason: collision with root package name */
    private final MediaCodec f28662c;

    /* renamed from: d, reason: collision with root package name */
    private final String f28663d;

    /* renamed from: e, reason: collision with root package name */
    private final VideoEncodeParams f28664e;

    /* renamed from: f, reason: collision with root package name */
    private Boolean f28665f;

    /* renamed from: com.tencent.liteav.videoproducer.encoder.a$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28666a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f28667b;

        static {
            int[] iArr = new int[VideoEncoderDef.EncoderProfile.values().length];
            f28667b = iArr;
            try {
                iArr[VideoEncoderDef.EncoderProfile.PROFILE_MAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28667b[VideoEncoderDef.EncoderProfile.PROFILE_HIGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28667b[VideoEncoderDef.EncoderProfile.PROFILE_BASELINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[VideoEncoderDef.BitrateMode.values().length];
            f28666a = iArr2;
            try {
                iArr2[VideoEncoderDef.BitrateMode.CBR.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f28666a[VideoEncoderDef.BitrateMode.VBR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f28666a[VideoEncoderDef.BitrateMode.CQ.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public a(MediaCodec mediaCodec, String str, VideoEncodeParams videoEncodeParams, Boolean bool) {
        this.f28662c = mediaCodec;
        this.f28663d = str;
        this.f28664e = videoEncodeParams;
        this.f28665f = bool;
    }

    private boolean a(int i16, MediaCodecInfo.EncoderCapabilities encoderCapabilities) {
        Boolean bool;
        return (i16 != 2 || (bool = this.f28665f) == null) ? encoderCapabilities.isBitrateModeSupported(i16) : bool.booleanValue();
    }

    private static Pair<Integer, Integer> a(MediaFormat mediaFormat) {
        int integer;
        int integer2 = 0;
        try {
            integer = mediaFormat.getInteger(Scopes.PROFILE);
        } catch (Throwable th6) {
            LiteavLog.i("MediaFormatBuilder", "get profile fail.", th6);
            integer = 0;
        }
        try {
            integer2 = mediaFormat.getInteger(oa.b.LEVEL);
        } catch (Throwable th7) {
            LiteavLog.i("MediaFormatBuilder", "get level fail.", th7);
        }
        return new Pair<>(Integer.valueOf(integer), Integer.valueOf(integer2));
    }

    private MediaCodecInfo.VideoCapabilities a(int i16, int i17) {
        MediaCodecInfo.CodecCapabilities codecCapabilitiesCreateFromProfileLevel;
        if (LiteavSystemInfo.getSystemOSVersionInt() >= 21 && (codecCapabilitiesCreateFromProfileLevel = MediaCodecInfo.CodecCapabilities.createFromProfileLevel(this.f28663d, i16, i17)) != null) {
            return codecCapabilitiesCreateFromProfileLevel.getVideoCapabilities();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.media.MediaFormat a() {
        /*
            Method dump skipped, instructions count: 1100
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videoproducer.encoder.a.a():android.media.MediaFormat");
    }
}
