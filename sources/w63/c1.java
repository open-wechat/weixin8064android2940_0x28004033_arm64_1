package w63;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.mmsight.model.CaptureMMProxy;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.nio.ByteBuffer;
import java.util.Objects;
import vn.i1;

/* loaded from: classes13.dex */
public abstract class c1 {
    public final boolean B;

    /* renamed from: b, reason: collision with root package name */
    public final int f389198b;

    /* renamed from: c, reason: collision with root package name */
    public final int f389199c;

    /* renamed from: d, reason: collision with root package name */
    public int f389200d;

    /* renamed from: e, reason: collision with root package name */
    public int f389201e;

    /* renamed from: f, reason: collision with root package name */
    public i1 f389202f;

    /* renamed from: g, reason: collision with root package name */
    public MediaFormat f389203g;

    /* renamed from: i, reason: collision with root package name */
    public ByteBuffer[] f389205i;

    /* renamed from: j, reason: collision with root package name */
    public ByteBuffer[] f389206j;

    /* renamed from: m, reason: collision with root package name */
    public final MediaCodec.BufferInfo f389209m;

    /* renamed from: n, reason: collision with root package name */
    public final int f389210n;

    /* renamed from: v, reason: collision with root package name */
    public final int f389218v;

    /* renamed from: w, reason: collision with root package name */
    public final int f389219w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f389220x;

    /* renamed from: y, reason: collision with root package name */
    public o f389221y;

    /* renamed from: h, reason: collision with root package name */
    public long f389204h = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f389207k = -1;

    /* renamed from: l, reason: collision with root package name */
    public int f389208l = -1;

    /* renamed from: o, reason: collision with root package name */
    public boolean f389211o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f389212p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f389213q = false;

    /* renamed from: r, reason: collision with root package name */
    public int f389214r = -1;

    /* renamed from: s, reason: collision with root package name */
    public int f389215s = -1;

    /* renamed from: t, reason: collision with root package name */
    public int f389216t = -1;

    /* renamed from: u, reason: collision with root package name */
    public int f389217u = -1;

    /* renamed from: z, reason: collision with root package name */
    public final Object f389222z = new Object();
    public boolean A = false;
    public long C = 0;

    /* renamed from: a, reason: collision with root package name */
    public final d f389197a = new d(new a1(this));

    public c1(int i16, int i17, int i18, int i19, int i26, int i27, int i28, boolean z16, x0 x0Var) {
        this.f389210n = 0;
        this.f389220x = false;
        this.B = true;
        m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "create MMSightYUVMediaCodecRecorder, init targetWidth: %d, targetHeight: %d", Integer.valueOf(i18), Integer.valueOf(i19));
        m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "create MMSightYUVMediaCodecRecorder, after align 16, targetWidth: %d, targetHeight: %d", Integer.valueOf(i18), Integer.valueOf(i19));
        this.f389198b = i18;
        this.f389199c = i19;
        this.f389219w = i28;
        this.f389218v = i27;
        this.f389209m = new MediaCodec.BufferInfo();
        this.f389210n = i26;
        this.f389220x = z16;
        this.B = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_ignore_mediacodec_lock, false);
        m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "create BigSightMediaCodecYUVRecorder, frameWidth: %s, frameHeight: %s, targetWidth: %s, targetHeight: %s, bitrate: %s, needRotateEachFrame: %s, muxer: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(i26), Boolean.valueOf(z16), x0Var);
    }

    public final void a() {
        i1 i1Var = this.f389202f;
        MediaCodec.BufferInfo bufferInfo = this.f389209m;
        this.f389208l = i1Var.g(bufferInfo, 100L);
        while (true) {
            int i16 = this.f389208l;
            if (i16 == -1) {
                if (!this.f389213q) {
                    return;
                }
            } else if (i16 == -3) {
                this.f389206j = this.f389202f.n();
            } else if (i16 == -2) {
                Objects.toString(this.f389202f.o());
            } else if (i16 < 0) {
                m2.s("MicroMsg.MMSightYUVMediaCodecRecorder", "unexpected result from encoder.dequeueOutputBuffer: " + this.f389208l, null);
            } else {
                ByteBuffer byteBuffer = this.f389206j[i16];
                if (byteBuffer == null) {
                    throw new RuntimeException("encoderOutputBuffer " + this.f389208l + " was null");
                }
                this.f389201e++;
                int i17 = bufferInfo.flags;
                if (bufferInfo.size != 0) {
                    byteBuffer.position(bufferInfo.offset);
                    byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    z0 z0Var = (z0) this;
                    if (z0Var.D >= 0 && bufferInfo.size == byteBuffer.limit() - byteBuffer.position()) {
                        boolean z16 = x8.f182599a;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        SightVideoJNI.writeH264DataLock(z0Var.D, byteBuffer, bufferInfo.size, bufferInfo.presentationTimeUs);
                        m2.j("MicroMsg.MMSightYUVMediaCodecBufIdRecorder", "writeH264Data used %sms, size: %s %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Integer.valueOf(bufferInfo.size), Integer.valueOf(byteBuffer.capacity()));
                    }
                }
                this.f389202f.s(this.f389208l, false);
                if ((bufferInfo.flags & 4) != 0) {
                    if (!this.f389212p) {
                        m2.e("MicroMsg.MMSightYUVMediaCodecRecorder", "reached end of stream unexpectedly", null);
                        return;
                    }
                    m2.s("MicroMsg.MMSightYUVMediaCodecRecorder", "do stop encoder", null);
                    b();
                    o oVar = this.f389221y;
                    if (oVar != null) {
                        w0 w0Var = ((p0) oVar).f389314a;
                        w0Var.getClass();
                        ot4.d.b(new s0(w0Var), "MMSightMediaCodecMP4MuxRecorder_stop");
                        this.f389221y = null;
                        return;
                    }
                    return;
                }
            }
            int iG = this.f389202f.g(bufferInfo, 100L);
            this.f389208l = iG;
            if (iG < 0 && !this.f389213q) {
                return;
            }
        }
    }

    public final void b() {
        if (this.B) {
            c();
            return;
        }
        synchronized (this.f389222z) {
            if (!this.A && 0 != this.f389204h) {
                this.A = true;
                c();
            }
        }
    }

    public final void c() {
        try {
            d dVar = this.f389197a;
            if (dVar != null) {
                dVar.b();
            }
            if (this.f389202f != null) {
                m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "stop encoder", null);
                this.f389202f.y();
                this.f389202f.q();
                this.f389211o = false;
                this.f389202f = null;
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.MMSightYUVMediaCodecRecorder", "clear error: %s", e16.getMessage());
        }
    }

    public long d() {
        if (this.f389204h > 0) {
            return (System.nanoTime() - this.f389204h) / 1000000;
        }
        m2.s("MicroMsg.MMSightYUVMediaCodecRecorder", "do not start record", null);
        return 0L;
    }

    public final int e() {
        MediaCodecInfo codecInfoAt;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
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
            m2.e("MicroMsg.MMSightYUVMediaCodecRecorder", "Unable to find an appropriate codec for video/avc", null);
            v63.x.f();
            return -1;
        }
        m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "found codec: %s, used %sms", codecInfoAt.getName(), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        int i17 = CaptureMMProxy.getInstance() != null ? CaptureMMProxy.getInstance().getInt(y2.USERINFO_MMSIGHT_MEDIACODEC_COLORFORMAT_INT, -1) : -1;
        m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "saveColorFormat: %s", Integer.valueOf(i17));
        if (i17 <= 0) {
            boolean z17 = x8.f182599a;
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType("video/avc");
            m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "getCapabilitiesForType used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime3));
            m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "color format length: %s", Integer.valueOf(capabilitiesForType.colorFormats.length));
            int i18 = 0;
            int i19 = 0;
            while (true) {
                int[] iArr = capabilitiesForType.colorFormats;
                if (i19 >= iArr.length) {
                    break;
                }
                int i26 = iArr[i19];
                m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "capabilities colorFormat: %s", Integer.valueOf(i26));
                if ((i26 == 19 || i26 == 21 || i26 == 2130706688) && (i26 > i18 || i26 == 21)) {
                    i18 = i26;
                }
                i19++;
            }
            m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "codec: %s, colorFormat: %s", codecInfoAt.getName(), Integer.valueOf(i18));
            i17 = i18;
        }
        this.f389200d = i17;
        long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
        if (this.f389200d > 0 && jElapsedRealtime4 > 200 && CaptureMMProxy.getInstance() != null) {
            CaptureMMProxy.getInstance().set(y2.USERINFO_MMSIGHT_MEDIACODEC_COLORFORMAT_INT, Integer.valueOf(this.f389200d));
        }
        m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "found colorFormat: %s, used %sms", Integer.valueOf(this.f389200d), Long.valueOf(jElapsedRealtime4));
        long jElapsedRealtime5 = SystemClock.elapsedRealtime();
        m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "initRotate: %s", Integer.valueOf(this.f389214r));
        if (this.f389220x) {
            int i27 = this.f389214r;
            this.f389203g = MediaFormat.createVideoFormat("video/avc", (i27 == 180 || i27 == 0) ? this.f389198b : this.f389199c, (i27 == 180 || i27 == 0) ? this.f389199c : this.f389198b);
        } else {
            int i28 = this.f389214r;
            this.f389203g = MediaFormat.createVideoFormat("video/avc", (i28 == 180 || i28 == 0) ? this.f389199c : this.f389198b, (i28 == 180 || i28 == 0) ? this.f389198b : this.f389199c);
        }
        m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "createVideoFormat used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime5));
        if (eo.h.c(23)) {
            try {
                MediaCodecInfo.CodecCapabilities capabilitiesForType2 = codecInfoAt.getCapabilitiesForType("video/avc");
                if (capabilitiesForType2 != null && (codecProfileLevelArr = capabilitiesForType2.profileLevels) != null) {
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
                    codecProfileLevel.level = 0;
                    codecProfileLevel.profile = 0;
                    for (MediaCodecInfo.CodecProfileLevel codecProfileLevel2 : codecProfileLevelArr) {
                        int i29 = codecProfileLevel2.profile;
                        int i36 = codecProfileLevel2.level;
                        m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "profile: %s, level: %s", Integer.valueOf(i29), Integer.valueOf(i36));
                        if ((i29 == 1 || i29 == 2 || i29 == 8) && i29 >= codecProfileLevel.profile && i36 >= codecProfileLevel.level) {
                            codecProfileLevel.profile = i29;
                            codecProfileLevel.level = i36;
                        }
                    }
                    m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "best profile: %s, level: %s", Integer.valueOf(codecProfileLevel.profile), Integer.valueOf(codecProfileLevel.level));
                    int i37 = codecProfileLevel.profile;
                    if (i37 > 0 && codecProfileLevel.level >= 256) {
                        this.f389203g.setInteger(Scopes.PROFILE, i37);
                        this.f389203g.setInteger(oa.b.LEVEL, 256);
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.MMSightYUVMediaCodecRecorder", "trySetProfile error: %s", e16.getMessage());
            }
        }
        try {
            if (eo.h.c(21)) {
                this.f389203g.setInteger("bitrate-mode", 1);
            }
        } catch (Exception e17) {
            m2.e("MicroMsg.MMSightYUVMediaCodecRecorder", "trySetBitRateMode error: %s", e17.getMessage());
        }
        this.f389203g.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, this.f389210n);
        this.f389203g.setInteger("frame-rate", this.f389219w);
        this.f389203g.setInteger("color-format", this.f389200d);
        this.f389203g.setInteger("i-frame-interval", this.f389218v);
        m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "mediaFormat: %s", this.f389203g);
        i1 i1VarB = i1.b(codecInfoAt.getName());
        this.f389202f = i1VarB;
        i1VarB.a(this.f389203g, null, null, 1);
        this.f389202f.x();
        if (this.B) {
            return 0;
        }
        synchronized (this.f389222z) {
            this.A = false;
        }
        return 0;
    }

    public void f() {
        m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "Start", null);
        this.f389211o = true;
        m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "Start\uff1aisStart\uff1a" + this.f389211o, null);
        this.f389204h = System.nanoTime();
    }

    public void g(o oVar) {
        this.f389221y = oVar;
        this.f389212p = true;
        d dVar = this.f389197a;
        boolean z16 = dVar.f389226c == dVar.f389225b;
        m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "!!!stop, isStart!!: %s %s isEnd %s", Boolean.valueOf(this.f389211o), this.f389221y, Boolean.valueOf(z16));
        if (z16) {
            h();
        }
    }

    public final void h() {
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "stopImp %s  isStart:%b", c4.b(true), Boolean.valueOf(this.f389211o));
        try {
            if (this.f389211o) {
                x3.i(new b1(this), 500L);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.MMSightYUVMediaCodecRecorder", "stop error: %s", e16.getMessage());
        }
    }

    public void i(byte[] bArr, int i16, int i17, int i18) {
        int i19;
        boolean z16;
        int i26;
        boolean z17 = x8.f182599a;
        SystemClock.elapsedRealtime();
        int i27 = this.f389214r;
        boolean z18 = this.f389220x;
        if (z18) {
            int i28 = this.f389215s;
            if (i28 != -1) {
                i27 = i28;
            }
            i19 = i27;
            z16 = z18;
        } else {
            int i29 = this.f389215s;
            if (i29 == -1 || i29 == i27) {
                i19 = i27;
                z16 = false;
            } else {
                int iMax = Math.max(0, i27 <= 180 ? i29 - i27 : i29 + (360 - i27));
                if (iMax >= 360) {
                    z16 = true;
                    i19 = 0;
                } else {
                    i19 = iMax;
                    z16 = true;
                }
            }
        }
        int i36 = this.f389214r;
        int i37 = this.f389215s;
        if (i37 != -1 && i37 != i36) {
            i36 = i37;
        }
        int i38 = (i36 == 0 || i36 == 180) ? i17 : i18;
        int i39 = (i36 == 0 || i36 == 180) ? i18 : i17;
        int i46 = this.f389199c;
        int i47 = this.f389198b;
        boolean z19 = (i38 == i47 && i39 == i46) ? false : true;
        int i48 = this.f389216t;
        g gVar = new g(i38, i39, this.f389200d, i47, i46, (i48 == -1 || (i26 = this.f389217u) == -1 || (i48 == i47 && i26 == i46)) ? z19 : true, z16, i19, bArr);
        d dVar = this.f389197a;
        if (dVar.f389230g) {
            return;
        }
        if (dVar.f389228e == null) {
            dVar.f389228e = new q3(Looper.myLooper());
        }
        int i49 = dVar.f389225b;
        int i56 = i49 % d.f389223i;
        q3 q3Var = dVar.f389224a[i56];
        if (q3Var == null) {
            return;
        }
        ee5.b serial = q3Var.getSerial();
        f fVar = dVar.f389231h;
        gVar.f389244c = i49;
        gVar.f389250i = i56;
        SystemClock.elapsedRealtime();
        m2.j("MicroMsg.FrameBufProcessor", "create framebuf %d %d", Integer.valueOf(gVar.f389242a.length), Integer.valueOf(gVar.f389244c));
        new q3(serial).post(new e(gVar, fVar));
        dVar.f389225b++;
    }
}
