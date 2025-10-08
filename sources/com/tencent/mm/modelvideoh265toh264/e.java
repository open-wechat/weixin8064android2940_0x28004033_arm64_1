package com.tencent.mm.modelvideoh265toh264;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.SystemClock;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.mmsight.segment.MP4MuxerJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;
import java.util.Objects;
import vn.i1;

/* loaded from: classes13.dex */
public class e {

    /* renamed from: b */
    public d f67539b;

    /* renamed from: c */
    public final int f67540c;

    /* renamed from: d */
    public final int f67541d;

    /* renamed from: e */
    public int f67542e;

    /* renamed from: f */
    public int f67543f;

    /* renamed from: g */
    public int f67544g;

    /* renamed from: h */
    public i1 f67545h;

    /* renamed from: i */
    public MediaFormat f67546i;

    /* renamed from: j */
    public ByteBuffer[] f67547j;

    /* renamed from: k */
    public ByteBuffer[] f67548k;

    /* renamed from: n */
    public final MediaCodec.BufferInfo f67551n;

    /* renamed from: o */
    public final int f67552o;

    /* renamed from: s */
    public final int f67556s;

    /* renamed from: t */
    public final int f67557t;

    /* renamed from: u */
    public byte[] f67558u;

    /* renamed from: v */
    public int f67559v;

    /* renamed from: a */
    public int f67538a = -1;

    /* renamed from: l */
    public int f67549l = -1;

    /* renamed from: m */
    public int f67550m = -1;

    /* renamed from: p */
    public boolean f67553p = false;

    /* renamed from: q */
    public boolean f67554q = false;

    /* renamed from: r */
    public boolean f67555r = false;

    public e(int i16, int i17, int i18, int i19, int i26) {
        this.f67552o = 0;
        m2.j("MicroMsg.MediaCodecTransCodeEncoder", "create MediaCodecTransCodeEncoder, init targetWidth: %d, targetHeight: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f67540c = i16;
        this.f67541d = i17;
        this.f67557t = i26;
        this.f67556s = i19;
        this.f67551n = new MediaCodec.BufferInfo();
        this.f67552o = i18;
        m2.j("MicroMsg.MediaCodecTransCodeEncoder", "create MMSightRemuxMediaCodecEncoder, targetWidth: %s, targetHeight: %s, bitrate: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
    }

    public final void a() {
        i1 i1Var = this.f67545h;
        MediaCodec.BufferInfo bufferInfo = this.f67551n;
        this.f67550m = i1Var.g(bufferInfo, 600L);
        while (true) {
            int i16 = this.f67550m;
            if (i16 == -1) {
                if (!this.f67555r) {
                    return;
                }
            } else if (i16 == -3) {
                this.f67548k = this.f67545h.n();
            } else if (i16 == -2) {
                Objects.toString(this.f67545h.o());
            } else if (i16 < 0) {
                m2.s("MicroMsg.MediaCodecTransCodeEncoder", "unexpected result from encoder.dequeueOutputBuffer: " + this.f67550m, null);
            } else {
                ByteBuffer byteBuffer = this.f67548k[i16];
                if (byteBuffer == null) {
                    throw new RuntimeException("encoderOutputBuffer " + this.f67550m + " was null");
                }
                this.f67543f++;
                if ((bufferInfo.flags & 2) != 0) {
                    int i17 = bufferInfo.size;
                }
                if (bufferInfo.size != 0) {
                    byteBuffer.position(bufferInfo.offset);
                    byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    if (bufferInfo != null && this.f67539b != null) {
                        MP4MuxerJNI.writeH264DataLock(this.f67538a, byteBuffer, bufferInfo.size);
                    }
                }
                this.f67545h.s(this.f67550m, false);
                if ((bufferInfo.flags & 4) != 0) {
                    if (!this.f67554q) {
                        m2.e("MicroMsg.MediaCodecTransCodeEncoder", "reached end of stream unexpectedly", null);
                        return;
                    }
                    m2.s("MicroMsg.MediaCodecTransCodeEncoder", "do stop encoder, frameCount: %s, writeFrameCount: %s", Integer.valueOf(this.f67543f), Integer.valueOf(this.f67544g));
                    try {
                        this.f67545h.y();
                        this.f67545h.q();
                        this.f67545h = null;
                        this.f67553p = false;
                        return;
                    } catch (Exception e16) {
                        m2.e("MicroMsg.MediaCodecTransCodeEncoder", "do stop encoder error: %s", e16.getMessage());
                        return;
                    }
                }
            }
            this.f67550m = this.f67545h.g(bufferInfo, 600L);
            if (this.f67550m < 0 && !this.f67555r) {
                return;
            }
        }
    }

    public final int b() throws Exception {
        MediaCodecInfo codecInfoAt;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        MediaCodecInfo.EncoderCapabilities encoderCapabilities;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int codecCount = MediaCodecList.getCodecCount();
        int i16 = 0;
        loop0: while (true) {
            if (i16 >= codecCount) {
                codecInfoAt = null;
                break;
            }
            codecInfoAt = MediaCodecList.getCodecInfoAt(i16);
            if (codecInfoAt.isEncoder()) {
                for (String str : codecInfoAt.getSupportedTypes()) {
                    if (str.equalsIgnoreCase("video/avc")) {
                        break loop0;
                    }
                }
            }
            i16++;
        }
        if (codecInfoAt == null) {
            m2.e("MicroMsg.MediaCodecTransCodeEncoder", "Unable to find an appropriate codec for video/avc", null);
            return -1;
        }
        m2.j("MicroMsg.MediaCodecTransCodeEncoder", "found codec: %s, used %sms", codecInfoAt.getName(), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z17 = x8.f182599a;
        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
        MediaCodecInfo.CodecCapabilities capabilitiesForType2 = codecInfoAt.getCapabilitiesForType("video/avc");
        m2.j("MicroMsg.MediaCodecTransCodeEncoder", "getCapabilitiesForType used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime3));
        m2.j("MicroMsg.MediaCodecTransCodeEncoder", "color format length: %s", Integer.valueOf(capabilitiesForType2.colorFormats.length));
        int i17 = 0;
        int i18 = 0;
        while (true) {
            int[] iArr = capabilitiesForType2.colorFormats;
            if (i17 >= iArr.length) {
                break;
            }
            int i19 = iArr[i17];
            m2.j("MicroMsg.MediaCodecTransCodeEncoder", "capabilities colorFormat: %s", Integer.valueOf(i19));
            if ((i19 == 19 || i19 == 21 || i19 == 2130706688) && i19 > i18) {
                i18 = i19;
                if (i19 == 21) {
                    break;
                }
            }
            i17++;
        }
        m2.j("MicroMsg.MediaCodecTransCodeEncoder", "codec: %s, colorFormat: %s", codecInfoAt.getName(), Integer.valueOf(i18));
        this.f67542e = i18;
        m2.j("MicroMsg.MediaCodecTransCodeEncoder", "found colorFormat: %s, used %sms", Integer.valueOf(this.f67542e), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
        if (this.f67542e == 19) {
            this.f67559v = 2;
        } else {
            this.f67559v = 1;
        }
        long jElapsedRealtime4 = SystemClock.elapsedRealtime();
        this.f67546i = MediaFormat.createVideoFormat("video/avc", this.f67540c, this.f67541d);
        m2.j("MicroMsg.MediaCodecTransCodeEncoder", "createVideoFormat used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime4));
        if (eo.h.c(23)) {
            try {
                MediaCodecInfo.CodecCapabilities capabilitiesForType3 = codecInfoAt.getCapabilitiesForType("video/avc");
                if (capabilitiesForType3 != null && (codecProfileLevelArr = capabilitiesForType3.profileLevels) != null) {
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
                    codecProfileLevel.level = 0;
                    codecProfileLevel.profile = 0;
                    for (MediaCodecInfo.CodecProfileLevel codecProfileLevel2 : codecProfileLevelArr) {
                        int i26 = codecProfileLevel2.profile;
                        int i27 = codecProfileLevel2.level;
                        m2.j("MicroMsg.MediaCodecTransCodeEncoder", "profile: %s, level: %s", Integer.valueOf(i26), Integer.valueOf(i27));
                        if ((i26 == 1 || i26 == 2 || i26 == 8) && i26 >= codecProfileLevel.profile && i27 >= codecProfileLevel.level) {
                            codecProfileLevel.profile = i26;
                            codecProfileLevel.level = i27;
                        }
                    }
                    m2.j("MicroMsg.MediaCodecTransCodeEncoder", "best profile: %s, level: %s", Integer.valueOf(codecProfileLevel.profile), Integer.valueOf(codecProfileLevel.level));
                    int i28 = codecProfileLevel.profile;
                    if (i28 > 0 && codecProfileLevel.level >= 256) {
                        this.f67546i.setInteger(Scopes.PROFILE, i28);
                        this.f67546i.setInteger(oa.b.LEVEL, 256);
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.MediaCodecTransCodeEncoder", "trySetProfile error: %s", e16.getMessage());
            }
        }
        try {
            if (eo.h.c(21) && (capabilitiesForType = codecInfoAt.getCapabilitiesForType("video/avc")) != null && (encoderCapabilities = capabilitiesForType.getEncoderCapabilities()) != null) {
                if (encoderCapabilities.isBitrateModeSupported(2)) {
                    m2.j("MicroMsg.MediaCodecTransCodeEncoder", "support cbr bitrate mode", null);
                    this.f67546i.setInteger("bitrate-mode", 2);
                } else if (encoderCapabilities.isBitrateModeSupported(0)) {
                    m2.j("MicroMsg.MediaCodecTransCodeEncoder", "support cq bitrate mode", null);
                    this.f67546i.setInteger("bitrate-mode", 0);
                } else {
                    m2.j("MicroMsg.MediaCodecTransCodeEncoder", "both cbr and cq bitrate mode not support!", null);
                }
            }
        } catch (Exception e17) {
            m2.e("MicroMsg.MediaCodecTransCodeEncoder", "trySetBitRateMode error: %s", e17.getMessage());
        }
        this.f67546i.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, this.f67552o);
        this.f67546i.setInteger("frame-rate", this.f67557t);
        this.f67546i.setInteger("color-format", this.f67542e);
        this.f67546i.setInteger("i-frame-interval", this.f67556s);
        m2.j("MicroMsg.MediaCodecTransCodeEncoder", "mediaFormat: %s", this.f67546i);
        i1 i1VarB = i1.b(codecInfoAt.getName());
        this.f67545h = i1VarB;
        i1VarB.a(this.f67546i, null, null, 1);
        this.f67545h.x();
        return 0;
    }

    public void c(byte[] bArr, boolean z16, long j16) {
        try {
            if (!this.f67553p) {
                m2.e("MicroMsg.MediaCodecTransCodeEncoder", "writeData, not start!", null);
                return;
            }
            if (this.f67545h == null) {
                m2.e("MicroMsg.MediaCodecTransCodeEncoder", "encoder is null", null);
                return;
            }
            boolean z17 = x8.f182599a;
            SystemClock.elapsedRealtime();
            this.f67547j = this.f67545h.k();
            this.f67548k = this.f67545h.n();
            int i16 = 0;
            while (true) {
                i1 i1Var = this.f67545h;
                if (i1Var == null) {
                    break;
                }
                int iF = i1Var.f(600L);
                this.f67549l = iF;
                if (iF >= 0 || i16 >= 10) {
                    break;
                }
                m2.j("MicroMsg.MediaCodecTransCodeEncoder", "video no input available, drain first", null);
                a();
                i16++;
            }
            if (this.f67545h == null) {
                m2.e("MicroMsg.MediaCodecTransCodeEncoder", "encoder is null", null);
                return;
            }
            SystemClock.elapsedRealtime();
            int i17 = this.f67549l;
            if (i17 >= 0) {
                if (!this.f67553p || z16 || bArr == null) {
                    this.f67555r = true;
                    this.f67545h.p(i17, 0, 0, j16, 4);
                    this.f67554q = true;
                } else {
                    ByteBuffer byteBuffer = this.f67547j[i17];
                    byteBuffer.clear();
                    byteBuffer.put(bArr);
                    byteBuffer.position(0);
                    this.f67545h.p(this.f67549l, 0, bArr.length, j16, 0);
                }
            }
            a();
            SystemClock.elapsedRealtime();
            SystemClock.elapsedRealtime();
        } catch (Exception e16) {
            m2.e("MicroMsg.MediaCodecTransCodeEncoder", "writeData error: %s", e16.getMessage());
            m2.n("MicroMsg.MediaCodecTransCodeEncoder", e16, "", new Object[0]);
        }
    }
}
