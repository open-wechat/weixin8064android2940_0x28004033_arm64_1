package w63;

import android.graphics.Point;
import android.os.HandlerThread;
import android.os.SystemClock;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.model.CaptureMMProxy;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public class w0 implements m {
    public final VideoTransPara B;
    public k H;

    /* renamed from: b */
    public String f389360b;

    /* renamed from: h */
    public j f389366h;

    /* renamed from: i */
    public volatile z0 f389367i;

    /* renamed from: j */
    public l0 f389368j;

    /* renamed from: k */
    public int f389369k;

    /* renamed from: l */
    public int f389370l;

    /* renamed from: m */
    public final int f389371m;

    /* renamed from: p */
    public final e1 f389374p;

    /* renamed from: q */
    public int f389375q;

    /* renamed from: r */
    public int f389376r;

    /* renamed from: s */
    public HandlerThread f389377s;

    /* renamed from: t */
    public q3 f389378t;

    /* renamed from: a */
    public final Object f389359a = new Object();

    /* renamed from: c */
    public String f389361c = "";

    /* renamed from: d */
    public int f389362d = 0;

    /* renamed from: e */
    public float f389363e = 0.0f;

    /* renamed from: f */
    public int f389364f = -1;

    /* renamed from: g */
    public float f389365g = -1.0f;

    /* renamed from: n */
    public int f389372n = 480;

    /* renamed from: o */
    public int f389373o = 640;

    /* renamed from: u */
    public String f389379u = null;

    /* renamed from: v */
    public boolean f389380v = false;

    /* renamed from: w */
    public boolean f389381w = false;

    /* renamed from: x */
    public String f389382x = null;

    /* renamed from: y */
    public String f389383y = null;

    /* renamed from: z */
    public final v63.c f389384z = new v63.c("yuvRecorderWriteData");
    public final v63.c A = new v63.c("frameCountCallback");
    public boolean C = false;
    public boolean D = false;
    public String E = "";
    public boolean F = false;
    public int G = 0;
    public Runnable I = null;

    /* renamed from: J */
    public boolean f389358J = false;
    public final boolean K = true;
    public boolean L = false;
    public v63.o M = new m0(this);

    public w0(VideoTransPara videoTransPara) {
        this.f389369k = 480;
        this.f389370l = 640;
        this.f389371m = 1600000;
        this.B = videoTransPara;
        this.f389369k = videoTransPara.f66753d;
        this.f389370l = videoTransPara.f66754e;
        int i16 = videoTransPara.f66756g;
        this.f389371m = i16;
        int i17 = v63.w.f379439d.f379372d;
        if (i17 == -1) {
            this.f389371m = i16;
        } else {
            this.f389371m = i17;
        }
        this.f389374p = new e1();
    }

    @Override // w63.m
    public String a() {
        return this.f389360b;
    }

    @Override // w63.m
    public String b() {
        return this.f389382x;
    }

    @Override // w63.m
    public float c() {
        return this.f389363e;
    }

    @Override // w63.m
    public void cancel() {
        q3 q3Var;
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "cancel record", null);
        if (this.f389367i == null || (this.f389366h == null && !this.L)) {
            m2.e("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "error, yuvRecorder or aacRecorder is null", null);
            return;
        }
        this.f389374p.a(l.WaitStop);
        this.f389367i.g(null);
        j jVar = this.f389366h;
        if (jVar != null) {
            jVar.f(new u0(this));
        }
        if (this.f389377s != null && (q3Var = this.f389378t) != null) {
            q3Var.removeMessages(0);
            this.f389377s.quit();
            this.f389378t = null;
        }
        SightVideoJNI.releaseBigSightDataBufferLock(this.f389376r);
        this.f389374p.a(l.Stop);
        reset();
    }

    @Override // w63.m
    public void clear() {
        try {
            m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "clear", null);
            j jVar = this.f389366h;
            if (jVar != null) {
                jVar.clear();
            }
            if (this.f389367i != null) {
                z0 z0Var = this.f389367i;
                z0Var.getClass();
                m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "clear", null);
                z0Var.b();
                SightVideoJNI.releaseBigSightDataBufferLock(z0Var.D);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MMSightMediaCodecMP4MuxRecorder", e16, "clear error: %s", e16.getMessage());
        }
    }

    @Override // w63.m
    public int d() {
        return Math.round(this.f389362d / 1000.0f);
    }

    @Override // w63.m
    public void e(float f16) {
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "overrideFps: %s", Float.valueOf(f16));
        this.f389365g = f16;
    }

    @Override // w63.m
    public void f(String str) {
        this.f389361c = str;
    }

    @Override // w63.m
    public void g(Runnable runnable) {
        this.I = runnable;
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "!!!!!stop, stopCallback: %s!!!", runnable);
        if (this.f389367i == null || (this.f389366h == null && !this.L)) {
            m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "error, yuvRecorder or aacRecorder is null", null);
            if (runnable != null) {
                x3.h(runnable);
                return;
            }
            return;
        }
        e1 e1Var = this.f389374p;
        if (e1Var == null || e1Var.f389237a != l.Stop) {
            this.M = null;
            this.f389362d = (int) this.f389367i.d();
            e1 e1Var2 = this.f389374p;
            if (e1Var2 != null) {
                e1Var2.a(l.PrepareStop);
            }
            if (this.f389367i != null) {
                this.f389367i.g(new p0(this));
            }
            j jVar = this.f389366h;
            if (jVar != null) {
                jVar.f(new q0(this));
                return;
            }
            return;
        }
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "stop, already in stop status", null);
        j jVar2 = this.f389366h;
        if (jVar2 != null) {
            jVar2.clear();
        }
        if (this.f389367i != null) {
            z0 z0Var = this.f389367i;
            z0Var.getClass();
            m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "clear", null);
            z0Var.b();
            SightVideoJNI.releaseBigSightDataBufferLock(z0Var.D);
        }
        if (runnable != null) {
            x3.h(runnable);
        }
    }

    @Override // w63.m
    public String getFilePath() {
        return this.f389361c;
    }

    @Override // w63.m
    public v63.o getFrameDataCallback() {
        return this.M;
    }

    @Override // w63.m
    public String getMd5() {
        String str = this.E;
        boolean z16 = x8.f182599a;
        return str == null ? "" : str;
    }

    @Override // w63.m
    public boolean h() {
        return this.F;
    }

    @Override // w63.m
    public void i(int i16) {
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "overrideDurationMs: %s", Integer.valueOf(i16));
        this.f389364f = i16;
    }

    @Override // w63.m
    public boolean j() {
        return this.D;
    }

    @Override // w63.m
    public boolean k(int i16) {
        if (this.C) {
            return true;
        }
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "preInit, cameraOrientation", null);
        boolean z16 = z(i16);
        this.C = true;
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "initImpl result: %s", Boolean.valueOf(z16));
        return z16;
    }

    @Override // w63.m
    public void l(int i16, int i17, int i18) {
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "resume, cameraOrientation: %s", Integer.valueOf(i16));
        e1 e1Var = this.f389374p;
        if (e1Var == null || e1Var.f389237a != l.Pause) {
            return;
        }
        if (this.f389367i != null) {
            z0 z0Var = this.f389367i;
            z0Var.f389215s = i16;
            z0Var.f389216t = i17;
            z0Var.f389217u = i18;
            m2.j("MicroMsg.MMSightYUVMediaCodecRecorder", "resume, newRotation: %s, newFrameWidth: %s, newFrameHeight: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        }
        this.f389374p.a(l.Start);
    }

    @Override // w63.m
    public Point m() {
        return new Point(this.f389372n, this.f389373o);
    }

    @Override // w63.m
    public long n() {
        if (this.f389367i != null) {
            return this.f389367i.d();
        }
        return 0L;
    }

    @Override // w63.m
    public wk.c p() {
        j jVar = this.f389366h;
        if (jVar != null) {
            return jVar.e();
        }
        return null;
    }

    @Override // w63.m
    public void pause() {
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "pause", null);
        e1 e1Var = this.f389374p;
        if (e1Var == null || e1Var.f389237a != l.Start) {
            return;
        }
        e1Var.a(l.Pause);
    }

    @Override // w63.m
    public String q() {
        return this.f389383y;
    }

    @Override // w63.m
    public void r(int i16, int i17, int i18, int i19) {
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "setSize, width: %s, height: %s, targetWidth: %s, targetHeight: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "setSize, after align, targetWidth: %d, targetHeight: %d", Integer.valueOf(i18), Integer.valueOf(i19));
        this.f389369k = i18;
        this.f389370l = i19;
        this.f389372n = i16;
        this.f389373o = i17;
        x.f389385d.m(Integer.valueOf(((i16 * i17) * 3) / 2));
    }

    @Override // w63.m
    public void reset() {
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "reset, yuvRecorder: %s, aacRecorder: %s, muxer: %s", this.f389367i, this.f389366h, this.f389368j);
        synchronized (this.f389359a) {
            this.f389367i = null;
        }
        this.f389366h = null;
        this.f389368j = null;
        this.C = false;
        this.D = false;
    }

    @Override // w63.m
    public void s(String str) {
        this.f389383y = str;
    }

    @Override // w63.m
    public void setMute(boolean z16) {
        this.L = z16;
    }

    @Override // w63.m
    public l t() {
        return this.f389374p.f389237a;
    }

    @Override // w63.m
    public void u(k kVar) {
        this.H = kVar;
    }

    @Override // w63.m
    public void v(boolean z16) {
        this.f389358J = z16;
    }

    @Override // w63.m
    public void w(String str) {
        this.f389382x = str;
    }

    @Override // w63.m
    public int x() {
        return this.f389375q;
    }

    @Override // w63.m
    public int y(int i16, boolean z16, int i17) {
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "start, cameraOrientation: %s, isLandscape: %s, degree: %s", Integer.valueOf(i16), Boolean.valueOf(z16), Integer.valueOf(i17));
        this.f389384z.d();
        this.f389362d = 0;
        this.A.d();
        this.f389381w = false;
        this.F = z16;
        this.G = i17;
        this.f389374p.a(l.WaitStart);
        if (x8.K0(this.f389361c)) {
            m2.e("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "start error, mCurRecordPath is null!!", null);
            return -1;
        }
        try {
            this.f389360b = w6.r(this.f389361c);
            String strS = w6.s(this.f389361c);
            if (!strS.endsWith("/")) {
                strS = strS.concat("/");
            }
            this.f389379u = strS + "tempRotate.mp4";
        } catch (Exception e16) {
            m2.e("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "retrieve file name error: %s", e16.getMessage());
        }
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "mCurRecordPath: %s, tempRotateFilePath: %s", this.f389361c, this.f389379u);
        this.f389375q = i16;
        String str = "BigSightMediaCodecMP4MuxRecorder_writeYuvData_" + hashCode();
        int i18 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a(str, -1);
        this.f389377s = handlerThreadA;
        handlerThreadA.start();
        this.f389378t = new n0(this, this.f389377s.getLooper());
        if (!this.C) {
            z(i16);
            this.C = true;
        }
        if (this.L || this.f389358J) {
            m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "start yuvRecorder with mute", null);
            this.f389367i.f();
            this.f389374p.a(l.Start);
            this.D = false;
            v63.x.a();
            m2.j("MicroMsg.MMSightRecorderIDKeyStat", "markMediaCodecCapture", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(440L, 2L, 1L, false);
            return 0;
        }
        int iA = this.f389366h.a(new o0(this));
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "start aacRecorder ret: %s", Integer.valueOf(iA));
        this.D = false;
        e1 e1Var = this.f389374p;
        if (iA != 0) {
            e1Var.a(l.Error);
        } else {
            e1Var.a(l.Initialized);
        }
        v63.x.a();
        m2.j("MicroMsg.MMSightRecorderIDKeyStat", "markMediaCodecCapture", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(440L, 2L, 1L, false);
        return iA;
    }

    public final boolean z(int i16) {
        int iE;
        int iC;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f389380v = v63.w.f379439d.f379373e;
        int i17 = this.f389371m;
        int i18 = this.f389372n;
        int i19 = this.f389373o;
        int i26 = this.f389369k;
        int i27 = this.f389370l;
        VideoTransPara videoTransPara = this.B;
        int iInitDataBufferForMMSightLock = SightVideoJNI.initDataBufferForMMSightLock(i18, i19, i16, i26, i27, videoTransPara.f66755f, i17, videoTransPara.f66764r, 8, videoTransPara.f66763q, 23.0f, videoTransPara.N, false, false, videoTransPara.f66757h, false, false, false);
        this.f389376r = iInitDataBufferForMMSightLock;
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "init, bufId: %s", Integer.valueOf(iInitDataBufferForMMSightLock));
        if (this.f389376r < 0) {
            m2.e("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "init failed!", null);
            v63.x.d();
            return false;
        }
        this.f389375q = i16;
        int i28 = this.f389372n;
        int i29 = this.f389373o;
        int i36 = this.f389369k;
        int i37 = this.f389370l;
        int i38 = this.f389371m;
        VideoTransPara videoTransPara2 = this.B;
        this.f389367i = new z0(i28, i29, i36, i37, i38, videoTransPara2.f66759m, videoTransPara2.f66755f, this.f389380v);
        z0 z0Var = this.f389367i;
        z0Var.D = this.f389376r;
        try {
            z0Var.f389214r = i16;
            iE = z0Var.e();
        } catch (Exception e16) {
            m2.e("MicroMsg.MMSightYUVMediaCodecRecorder", "init error: %s, try to re-init again", e16.getMessage());
            try {
                if (CaptureMMProxy.getInstance() != null) {
                    CaptureMMProxy.getInstance().set(y2.USERINFO_MMSIGHT_MEDIACODEC_COLORFORMAT_INT, -1);
                }
                iE = z0Var.e();
            } catch (Exception e17) {
                m2.e("MicroMsg.MMSightYUVMediaCodecRecorder", "re-init again error: %s", e17.getMessage());
                v63.x.f();
                iE = -1;
            }
        }
        if (!this.L) {
            int i39 = CaptureMMProxy.getInstance() != null ? CaptureMMProxy.getInstance().getInt(y2.USERINFO_LOCAL_SIGHT_AUDIO_RECORDER_TYPE_INT_SYNC, -1) : -1;
            if (i39 < 0) {
                VideoTransPara videoTransPara3 = this.B;
                p pVar = new p(videoTransPara3.f66761o, videoTransPara3.f66760n, videoTransPara3.f66762p, com.tencent.mm.plugin.sight.base.c.a(false, videoTransPara3.K == 1));
                this.f389366h = pVar;
                pVar.b(this.f389358J);
                int iC2 = this.f389366h.c(this.f389376r, com.tencent.mm.plugin.sight.base.e.a(this.f389361c));
                if (iE < 0 || iC2 < 0) {
                    m2.e("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "init yuv or aac recorder error!! %d %d", Integer.valueOf(iE), Integer.valueOf(iC2));
                    if (iC2 < 0 && iE >= 0) {
                        m2.s("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "aac init error, try mediarecorder now", null);
                        this.f389366h.clear();
                        VideoTransPara videoTransPara4 = this.B;
                        w wVar = new w(videoTransPara4.f66761o, videoTransPara4.f66760n, videoTransPara4.f66762p);
                        this.f389366h = wVar;
                        wVar.b(this.f389358J);
                        int iC3 = this.f389366h.c(this.f389376r, com.tencent.mm.plugin.sight.base.e.a(this.f389361c));
                        m2.s("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "MMSightAACMediaRecorder init ret: %s", Integer.valueOf(iC3));
                        if (iC3 >= 0) {
                            return true;
                        }
                    }
                    SightVideoJNI.releaseBigSightDataBufferLock(this.f389376r);
                    v63.x.d();
                    return false;
                }
            } else {
                if (i39 == 1) {
                    VideoTransPara videoTransPara5 = this.B;
                    p pVar2 = new p(videoTransPara5.f66761o, videoTransPara5.f66760n, videoTransPara5.f66762p, com.tencent.mm.plugin.sight.base.c.a(false, videoTransPara5.K == 1));
                    this.f389366h = pVar2;
                    pVar2.b(this.f389358J);
                    iC = this.f389366h.c(this.f389376r, com.tencent.mm.plugin.sight.base.e.a(this.f389361c));
                } else if (i39 == 2) {
                    VideoTransPara videoTransPara6 = this.B;
                    w wVar2 = new w(videoTransPara6.f66761o, videoTransPara6.f66760n, videoTransPara6.f66762p);
                    this.f389366h = wVar2;
                    wVar2.b(this.f389358J);
                    iC = this.f389366h.c(this.f389376r, com.tencent.mm.plugin.sight.base.e.a(this.f389361c));
                } else {
                    iC = 0;
                }
                if (iE < 0 || iC < 0) {
                    m2.e("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "init yuv or aac recorder error!! %d %d", Integer.valueOf(iE), Integer.valueOf(iC));
                    SightVideoJNI.releaseBigSightDataBufferLock(this.f389376r);
                    v63.x.d();
                    return false;
                }
            }
        } else if (iE < 0) {
            m2.e("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "mute init yuv recorder error!! %d %d", Integer.valueOf(iE), 0);
            SightVideoJNI.releaseBigSightDataBufferLock(this.f389376r);
            v63.x.d();
            return false;
        }
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "initImpl used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return true;
    }
}
