package x63;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.SystemClock;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.mmsight.segment.MP4MuxerJNI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;
import java.util.Objects;
import v63.x;
import vn.i1;

/* loaded from: classes13.dex */
public class l {

    /* renamed from: b */
    public k f421093b;

    /* renamed from: c */
    public final int f421094c;

    /* renamed from: d */
    public final int f421095d;

    /* renamed from: e */
    public int f421096e;

    /* renamed from: f */
    public int f421097f;

    /* renamed from: g */
    public int f421098g;

    /* renamed from: h */
    public i1 f421099h;

    /* renamed from: i */
    public MediaFormat f421100i;

    /* renamed from: j */
    public ByteBuffer[] f421101j;

    /* renamed from: k */
    public ByteBuffer[] f421102k;

    /* renamed from: n */
    public final MediaCodec.BufferInfo f421105n;

    /* renamed from: o */
    public final int f421106o;

    /* renamed from: s */
    public final int f421110s;

    /* renamed from: t */
    public final int f421111t;

    /* renamed from: u */
    public byte[] f421112u;

    /* renamed from: v */
    public int f421113v;

    /* renamed from: a */
    public int f421092a = -1;

    /* renamed from: l */
    public int f421103l = -1;

    /* renamed from: m */
    public int f421104m = -1;

    /* renamed from: p */
    public boolean f421107p = false;

    /* renamed from: q */
    public boolean f421108q = false;

    /* renamed from: r */
    public boolean f421109r = false;

    public l(int i16, int i17, int i18, int i19, int i26, int i27, int i28) {
        this.f421106o = 0;
        m2.j("MicroMsg.MMSightRemuxMediaCodecEncoder", "create MMSightRemuxMediaCodecEncoder, init targetWidth: %d, targetHeight: %d", Integer.valueOf(i18), Integer.valueOf(i19));
        this.f421094c = i18;
        this.f421095d = i19;
        this.f421111t = i28;
        this.f421110s = i27;
        this.f421105n = new MediaCodec.BufferInfo();
        this.f421106o = i26;
        m2.j("MicroMsg.MMSightRemuxMediaCodecEncoder", "create MMSightRemuxMediaCodecEncoder, frameWidth: %s, frameHeight: %s, targetWidth: %s, targetHeight: %s, bitrate: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(i26));
    }

    public final void a() {
        i1 i1Var = this.f421099h;
        MediaCodec.BufferInfo bufferInfo = this.f421105n;
        this.f421104m = i1Var.g(bufferInfo, 600L);
        while (true) {
            int i16 = this.f421104m;
            if (i16 == -1) {
                if (!this.f421109r) {
                    return;
                }
            } else if (i16 == -3) {
                this.f421102k = this.f421099h.n();
            } else if (i16 == -2) {
                Objects.toString(this.f421099h.o());
            } else if (i16 < 0) {
                m2.s("MicroMsg.MMSightRemuxMediaCodecEncoder", "unexpected result from encoder.dequeueOutputBuffer: " + this.f421104m, null);
            } else {
                ByteBuffer byteBuffer = this.f421102k[i16];
                if (byteBuffer == null) {
                    throw new RuntimeException("encoderOutputBuffer " + this.f421104m + " was null");
                }
                this.f421097f++;
                if ((bufferInfo.flags & 2) != 0) {
                    int i17 = bufferInfo.size;
                }
                if (bufferInfo.size != 0) {
                    byteBuffer.position(bufferInfo.offset);
                    byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    if (bufferInfo != null && this.f421093b != null) {
                        MP4MuxerJNI.writeH264DataLock(this.f421092a, byteBuffer, bufferInfo.size);
                    }
                }
                this.f421099h.s(this.f421104m, false);
                if ((bufferInfo.flags & 4) != 0) {
                    if (!this.f421108q) {
                        m2.e("MicroMsg.MMSightRemuxMediaCodecEncoder", "reached end of stream unexpectedly", null);
                        return;
                    }
                    m2.s("MicroMsg.MMSightRemuxMediaCodecEncoder", "do stop encoder, frameCount: %s, writeFrameCount: %s", Integer.valueOf(this.f421097f), Integer.valueOf(this.f421098g));
                    try {
                        this.f421099h.y();
                        this.f421099h.q();
                        this.f421099h = null;
                        this.f421107p = false;
                        return;
                    } catch (Exception e16) {
                        m2.e("MicroMsg.MMSightRemuxMediaCodecEncoder", "do stop encoder error: %s", e16.getMessage());
                        return;
                    }
                }
            }
            this.f421104m = this.f421099h.g(bufferInfo, 600L);
            if (this.f421104m < 0 && !this.f421109r) {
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
            m2.e("MicroMsg.MMSightRemuxMediaCodecEncoder", "Unable to find an appropriate codec for video/avc", null);
            x.f();
            return -1;
        }
        m2.j("MicroMsg.MMSightRemuxMediaCodecEncoder", "found codec: %s, used %sms", codecInfoAt.getName(), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z17 = x8.f182599a;
        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
        MediaCodecInfo.CodecCapabilities capabilitiesForType2 = codecInfoAt.getCapabilitiesForType("video/avc");
        m2.j("MicroMsg.MMSightRemuxMediaCodecEncoder", "getCapabilitiesForType used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime3));
        m2.j("MicroMsg.MMSightRemuxMediaCodecEncoder", "color format length: %s", Integer.valueOf(capabilitiesForType2.colorFormats.length));
        int i17 = 0;
        int i18 = 0;
        while (true) {
            int[] iArr = capabilitiesForType2.colorFormats;
            if (i17 >= iArr.length) {
                break;
            }
            int i19 = iArr[i17];
            m2.j("MicroMsg.MMSightRemuxMediaCodecEncoder", "capabilities colorFormat: %s", Integer.valueOf(i19));
            if ((i19 == 19 || i19 == 21 || i19 == 2130706688) && i19 > i18) {
                i18 = i19;
                if (i19 == 19) {
                    break;
                }
            }
            i17++;
        }
        m2.j("MicroMsg.MMSightRemuxMediaCodecEncoder", "codec: %s, colorFormat: %s", codecInfoAt.getName(), Integer.valueOf(i18));
        this.f421096e = i18;
        m2.j("MicroMsg.MMSightRemuxMediaCodecEncoder", "found colorFormat: %s, used %sms", Integer.valueOf(this.f421096e), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
        if (this.f421096e == 19) {
            this.f421113v = 2;
        } else {
            this.f421113v = 1;
        }
        long jElapsedRealtime4 = SystemClock.elapsedRealtime();
        this.f421100i = MediaFormat.createVideoFormat("video/avc", this.f421094c, this.f421095d);
        m2.j("MicroMsg.MMSightRemuxMediaCodecEncoder", "createVideoFormat used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime4));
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
                        m2.j("MicroMsg.MMSightRemuxMediaCodecEncoder", "profile: %s, level: %s", Integer.valueOf(i26), Integer.valueOf(i27));
                        if ((i26 == 1 || i26 == 2 || i26 == 8) && i26 >= codecProfileLevel.profile && i27 >= codecProfileLevel.level) {
                            codecProfileLevel.profile = i26;
                            codecProfileLevel.level = i27;
                        }
                    }
                    m2.j("MicroMsg.MMSightRemuxMediaCodecEncoder", "best profile: %s, level: %s", Integer.valueOf(codecProfileLevel.profile), Integer.valueOf(codecProfileLevel.level));
                    int i28 = codecProfileLevel.profile;
                    if (i28 > 0 && codecProfileLevel.level >= 256) {
                        this.f421100i.setInteger(Scopes.PROFILE, i28);
                        this.f421100i.setInteger(oa.b.LEVEL, 256);
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.MMSightRemuxMediaCodecEncoder", "trySetProfile error: %s", e16.getMessage());
            }
        }
        try {
            if (eo.h.c(21) && (capabilitiesForType = codecInfoAt.getCapabilitiesForType("video/avc")) != null && (encoderCapabilities = capabilitiesForType.getEncoderCapabilities()) != null) {
                if (encoderCapabilities.isBitrateModeSupported(2)) {
                    m2.j("MicroMsg.MMSightRemuxMediaCodecEncoder", "support cbr bitrate mode", null);
                    this.f421100i.setInteger("bitrate-mode", 2);
                } else if (encoderCapabilities.isBitrateModeSupported(0)) {
                    m2.j("MicroMsg.MMSightRemuxMediaCodecEncoder", "support cq bitrate mode", null);
                    this.f421100i.setInteger("bitrate-mode", 0);
                } else {
                    m2.j("MicroMsg.MMSightRemuxMediaCodecEncoder", "both cbr and cq bitrate mode not support!", null);
                }
            }
        } catch (Exception e17) {
            m2.e("MicroMsg.MMSightRemuxMediaCodecEncoder", "trySetBitRateMode error: %s", e17.getMessage());
        }
        this.f421100i.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, this.f421106o);
        this.f421100i.setInteger("frame-rate", this.f421111t);
        this.f421100i.setInteger("color-format", this.f421096e);
        this.f421100i.setInteger("i-frame-interval", this.f421110s);
        m2.j("MicroMsg.MMSightRemuxMediaCodecEncoder", "mediaFormat: %s", this.f421100i);
        i1 i1VarB = i1.b(codecInfoAt.getName());
        this.f421099h = i1VarB;
        i1VarB.a(this.f421100i, null, null, 1);
        this.f421099h.x();
        return 0;
    }

    public void c(byte[] bArr, boolean z16, long j16) {
        try {
            if (!this.f421107p) {
                m2.e("MicroMsg.MMSightRemuxMediaCodecEncoder", "writeData, not start!", null);
                return;
            }
            if (this.f421099h == null) {
                m2.e("MicroMsg.MMSightRemuxMediaCodecEncoder", "encoder is null", null);
                return;
            }
            boolean z17 = x8.f182599a;
            SystemClock.elapsedRealtime();
            this.f421101j = this.f421099h.k();
            this.f421102k = this.f421099h.n();
            int i16 = 0;
            while (true) {
                i1 i1Var = this.f421099h;
                if (i1Var == null) {
                    break;
                }
                int iF = i1Var.f(600L);
                this.f421103l = iF;
                if (iF >= 0 || i16 >= 10) {
                    break;
                }
                m2.j("MicroMsg.MMSightRemuxMediaCodecEncoder", "video no input available, drain first", null);
                a();
                i16++;
            }
            if (this.f421099h == null) {
                m2.e("MicroMsg.MMSightRemuxMediaCodecEncoder", "encoder is null", null);
                return;
            }
            SystemClock.elapsedRealtime();
            int i17 = this.f421103l;
            if (i17 >= 0) {
                if (!this.f421107p || z16 || bArr == null) {
                    this.f421109r = true;
                    this.f421099h.p(i17, 0, 0, j16, 4);
                    this.f421108q = true;
                } else {
                    ByteBuffer byteBuffer = this.f421101j[i17];
                    byteBuffer.clear();
                    byteBuffer.put(bArr);
                    byteBuffer.position(0);
                    this.f421099h.p(this.f421103l, 0, bArr.length, j16, 0);
                }
            }
            a();
            SystemClock.elapsedRealtime();
            SystemClock.elapsedRealtime();
        } catch (Exception e16) {
            m2.j("MicroMsg.MMSightRecorderIDKeyStat", "markMediaCodecWriteYUVError", null);
            g0.INSTANCE.idkeyStat(440L, 21L, 1L, false);
            m2.e("MicroMsg.MMSightRemuxMediaCodecEncoder", "writeData error: %s", e16.getMessage());
            m2.n("MicroMsg.MMSightRemuxMediaCodecEncoder", e16, "", new Object[0]);
        }
    }
}
