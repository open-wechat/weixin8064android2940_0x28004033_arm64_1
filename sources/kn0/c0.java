package kn0;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.opengl.EGLContext;
import android.os.SystemClock;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.model.CaptureMMProxy;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import w63.e1;

/* loaded from: classes13.dex */
public class c0 implements b {
    public w63.k B;
    public final om0.k F;
    public final EGLContext G;
    public final pm0.c H;
    public final int I;

    /* renamed from: b */
    public String f291601b;

    /* renamed from: h */
    public a f291607h;

    /* renamed from: i */
    public jm0.w f291608i;

    /* renamed from: j */
    public long f291609j;

    /* renamed from: k */
    public int f291610k;

    /* renamed from: l */
    public int f291611l;

    /* renamed from: q */
    public int f291616q;

    /* renamed from: x */
    public final VideoTransPara f291623x;

    /* renamed from: a */
    public final Object f291600a = new Object();

    /* renamed from: c */
    public String f291602c = "";

    /* renamed from: d */
    public int f291603d = 0;

    /* renamed from: e */
    public float f291604e = 0.0f;

    /* renamed from: f */
    public int f291605f = -1;

    /* renamed from: g */
    public float f291606g = -1.0f;

    /* renamed from: m */
    public int f291612m = 1600000;

    /* renamed from: n */
    public int f291613n = 480;

    /* renamed from: o */
    public int f291614o = 640;

    /* renamed from: r */
    public com.tencent.mm.plugin.sight.base.h f291617r = null;

    /* renamed from: s */
    public String f291618s = null;

    /* renamed from: t */
    public String f291619t = null;

    /* renamed from: u */
    public String f291620u = null;

    /* renamed from: v */
    public final v63.c f291621v = new v63.c("yuvRecorderWriteData");

    /* renamed from: w */
    public final v63.c f291622w = new v63.c("frameCountCallback");

    /* renamed from: y */
    public boolean f291624y = false;

    /* renamed from: z */
    public String f291625z = "";
    public boolean A = false;
    public Runnable C = null;
    public boolean D = false;
    public boolean E = false;

    /* renamed from: J */
    public boolean f291599J = false;
    public v63.o K = new u(this);

    /* renamed from: p */
    public final e1 f291615p = new e1();

    public c0(VideoTransPara videoTransPara, pm0.c cVar, EGLContext eGLContext, int i16) {
        this.f291610k = 480;
        this.f291611l = 640;
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = -1;
        this.f291623x = videoTransPara;
        this.f291610k = videoTransPara.f66753d;
        this.f291611l = videoTransPara.f66754e;
        this.G = eGLContext;
        this.H = cVar;
        this.I = i16;
        this.F = new om0.k(cVar);
        m2.j("MicroMsg.MediaEditorIDKeyStat", "markX264Capture", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(985L, 30L, 1L);
    }

    public static void A(c0 c0Var, Bitmap bitmap) {
        c0Var.getClass();
        if (bitmap == null) {
            m2.e("MicroMsg.Media.X264MP4MuxRecorder", "saveVideoThumbImpl with null bitmap", null);
            return;
        }
        try {
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, c0Var.f291619t, true);
            m2.j("MicroMsg.Media.X264MP4MuxRecorder", "saveVideoThumb to: %s, cameraOrientation: %s, width: %s, height: %s %s", c0Var.f291619t, Integer.valueOf(c0Var.f291616q), Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), Long.valueOf(w6.l(c0Var.f291619t)));
        } catch (IOException e16) {
            m2.n("MicroMsg.Media.X264MP4MuxRecorder", e16, "", new Object[0]);
        }
    }

    public static boolean z(c0 c0Var) {
        c0Var.getClass();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        jm0.w wVar = c0Var.f291608i;
        if (wVar == null) {
            return false;
        }
        int i16 = wVar.f281029o;
        c0Var.f291604e = (i16 * 1000.0f) / c0Var.f291603d;
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "stop, frameCount: %s, fps: %s, duration: %s, file: %s handlerrunning %s, overrideDurationMs: %s, overrideFps: %s", Integer.valueOf(i16), Float.valueOf(c0Var.f291604e), Integer.valueOf(c0Var.f291603d), c0Var.f291602c, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Integer.valueOf(c0Var.f291605f), Float.valueOf(c0Var.f291606g));
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "frameCountCallback %s", c0Var.f291622w.c());
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "yuvRecorderWriteDataCallback %s", c0Var.f291621v.c());
        String accVideoPath = CaptureMMProxy.getInstance() != null ? CaptureMMProxy.getInstance().getAccVideoPath() : !x8.K0(c0Var.f291602c) ? new r6(c0Var.f291602c).r().o() : null;
        String strL = !x8.K0(accVideoPath) ? s63.d.l(accVideoPath) : c0Var.f291602c;
        int i17 = c0Var.f291603d;
        int i18 = c0Var.f291605f;
        int i19 = i18 > 0 ? i18 : i17;
        float f16 = c0Var.f291604e;
        float f17 = c0Var.f291606g;
        float f18 = f17 > 0.0f ? f17 : f16;
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "muxResultPath : " + strL, null);
        w63.l0 l0Var = new w63.l0(c0Var.f291617r, strL, f18, c0Var.f291612m, i19, c0Var.f291623x.f66761o, c0Var.E, true, false);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean zA = l0Var.a(c0Var.f291599J);
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "mux used %sms, success: %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2), Boolean.valueOf(zA));
        if (!zA) {
            m2.e("MicroMsg.Media.X264MP4MuxRecorder", "mux failed!", null);
            v63.x.e();
            return false;
        }
        c0Var.f291617r.c();
        c0Var.f291615p.a(w63.l.Stop);
        c0Var.f291625z = w6.q(strL);
        if (!x8.K0(strL) && !strL.equals(c0Var.f291602c)) {
            w6.x(strL, c0Var.f291602c);
            w6.h(strL);
        }
        return true;
    }

    public final boolean B(int i16) {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        VideoTransPara videoTransPara = this.f291623x;
        this.f291612m = videoTransPara.f66756g;
        int i17 = this.f291610k;
        if (i17 % 2 != 0) {
            this.f291610k = i17 + 1;
        }
        int i18 = this.f291611l;
        if (i18 % 2 != 0) {
            this.f291611l = i18 + 1;
        }
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "real width:%d, height:%d", Integer.valueOf(this.f291610k), Integer.valueOf(this.f291611l));
        boolean zA = com.tencent.mm.plugin.sight.base.c.a(true, videoTransPara.K == 1);
        this.f291599J = zA;
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "init useFFmpeg muxer:%s", Boolean.valueOf(zA));
        com.tencent.mm.plugin.sight.base.h hVarA = com.tencent.mm.plugin.sight.base.h.a(this.f291610k, this.f291611l, this.f291612m, videoTransPara.f66755f, videoTransPara.K == 1, this.f291599J);
        this.f291617r = hVarA;
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "init, bufId: %s", hVarA);
        com.tencent.mm.plugin.sight.base.h hVar = this.f291617r;
        if (hVar == null || hVar.f152663a < 0) {
            m2.e("MicroMsg.Media.X264MP4MuxRecorder", "init failed!", null);
            return false;
        }
        this.f291616q = i16;
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "mTargetRate " + this.f291612m + "  videoParams.fps: " + videoTransPara.f66755f + " mTargetHeight:" + this.f291611l + " mTargetWidth:" + this.f291610k, null);
        this.f291608i = new jm0.w(this.f291617r, this.f291610k, this.f291611l);
        EGLContext eGLContext = this.G;
        int i19 = this.f291610k;
        int i26 = this.f291611l;
        v vVar = new v(this);
        StringBuilder sb6 = new StringBuilder();
        om0.k kVar = this.F;
        sb6.append(kVar.hashCode());
        sb6.append(" initWithSize, eglContext: ");
        sb6.append(eGLContext);
        sb6.append(", callback: ");
        sb6.append(false);
        sb6.append(", width:");
        sb6.append(i19);
        sb6.append(", height:");
        sb6.append(i26);
        m2.j(kVar.f320727b, sb6.toString(), null);
        kVar.d(new om0.b(eGLContext, kVar, i19, i26, vVar));
        kVar.f320731f = new x(this);
        C();
        a aVar = new a(videoTransPara.f66761o, videoTransPara.f66760n, videoTransPara.f66762p, com.tencent.mm.plugin.sight.base.c.a(true, videoTransPara.K == 1));
        this.f291607h = aVar;
        aVar.f389332k = this.D;
        int iN = aVar.n(this.f291617r, com.tencent.mm.plugin.sight.base.e.a(this.f291602c));
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "initImpl used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        if (iN == 0) {
            return true;
        }
        m2.j("MicroMsg.MediaEditorIDKeyStat", "markX264AACRecorderInitFailed", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(985L, 33L, 1L);
        return false;
    }

    public final void C() {
        int i16 = this.f291610k;
        int i17 = this.f291611l;
        om0.k kVar = this.F;
        kVar.f320726a.t(i16, i17);
        int i18 = this.f291616q;
        pm0.c cVar = kVar.f320726a;
        cVar.r(i18);
        cVar.u(this.f291613n, this.f291614o);
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "outputWidth: %s, outputHeight: %s, cameraPreviewWidth: %s, cameraPreviewHeight: %s, getDataRotate: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(this.f291613n), Integer.valueOf(this.f291614o), Integer.valueOf(this.f291616q));
    }

    @Override // w63.m
    public String a() {
        return this.f291601b;
    }

    @Override // w63.m
    public String b() {
        return this.f291619t;
    }

    @Override // w63.m
    public float c() {
        return this.f291604e;
    }

    @Override // w63.m
    public void cancel() {
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "cancel record", null);
        synchronized (this.f291600a) {
            if (this.f291608i != null && (this.f291607h != null || this.E)) {
                this.f291615p.a(w63.l.WaitStop);
                this.f291608i.d();
                a aVar = this.f291607h;
                if (aVar != null) {
                    aVar.f(new b0(this));
                }
                this.f291617r.c();
                this.f291615p.a(w63.l.Stop);
                reset();
                return;
            }
            m2.e("MicroMsg.Media.X264MP4MuxRecorder", "error, yuvRecorder or aacRecorder is null", null);
        }
    }

    @Override // w63.m
    public void clear() {
        try {
            m2.j("MicroMsg.Media.X264MP4MuxRecorder", "clear", null);
            a aVar = this.f291607h;
            if (aVar != null) {
                aVar.clear();
            }
            om0.k kVar = this.F;
            if (kVar != null) {
                kVar.e();
            }
            this.f291617r.c();
        } catch (Exception e16) {
            m2.n("MicroMsg.Media.X264MP4MuxRecorder", e16, "clear error: %s", e16.getMessage());
        }
    }

    @Override // w63.m
    public int d() {
        return Math.round(this.f291603d / 1000.0f);
    }

    @Override // w63.m
    public void e(float f16) {
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "overrideFps: %s", Float.valueOf(f16));
        this.f291606g = f16;
    }

    @Override // w63.m
    public void f(String str) {
        this.f291602c = str;
    }

    @Override // w63.m
    public void g(Runnable runnable) {
        synchronized (this.f291600a) {
            this.C = runnable;
            m2.j("MicroMsg.Media.X264MP4MuxRecorder", "!!!!!stop, stopCallback: %s!!!", runnable);
            if (this.f291608i != null && (this.f291607h != null || this.E)) {
                e1 e1Var = this.f291615p;
                if (e1Var != null && e1Var.f389237a == w63.l.Stop) {
                    m2.j("MicroMsg.Media.X264MP4MuxRecorder", "stop, already in stop videoRecordStatus", null);
                    a aVar = this.f291607h;
                    if (aVar != null) {
                        aVar.clear();
                    }
                    if (runnable != null) {
                        x3.h(runnable);
                    }
                    return;
                }
                this.K = null;
                long j16 = this.f291609j;
                if (j16 > 0) {
                    boolean z16 = x8.f182599a;
                    this.f291603d = (int) (SystemClock.elapsedRealtime() - j16);
                }
                if (this.f291615p != null) {
                    m2.j("MicroMsg.MediaEditorIDKeyStat", "markX264StartWait", null);
                    boolean z17 = x8.f182599a;
                    um0.p.f374275b = SystemClock.elapsedRealtime();
                    this.f291615p.a(w63.l.PrepareStop);
                }
                return;
            }
            m2.j("MicroMsg.Media.X264MP4MuxRecorder", "error, yuvRecorder or aacRecorder is null", null);
            if (runnable != null) {
                x3.h(runnable);
            }
        }
    }

    @Override // w63.m
    public String getFilePath() {
        return this.f291602c;
    }

    @Override // w63.m
    public v63.o getFrameDataCallback() {
        return this.K;
    }

    @Override // w63.m
    public String getMd5() {
        String str = this.f291625z;
        boolean z16 = x8.f182599a;
        return str == null ? "" : str;
    }

    @Override // w63.m
    public boolean h() {
        return this.A;
    }

    @Override // w63.m
    public void i(int i16) {
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "overrideDurationMs: %s", Integer.valueOf(i16));
        this.f291605f = i16;
    }

    @Override // w63.m
    public boolean j() {
        return false;
    }

    @Override // w63.m
    public boolean k(int i16) {
        if (this.f291624y) {
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markX264InitFailed", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(985L, 31L, 1L);
            return true;
        }
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "preInit, cameraOrientation", null);
        boolean zB = B(i16);
        this.f291624y = true;
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "initImpl result: %s", Boolean.valueOf(zB));
        return zB;
    }

    @Override // w63.m
    public void l(int i16, int i17, int i18) {
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "resume, cameraOrientation: %s", Integer.valueOf(i16));
        this.f291616q = i16;
        this.f291613n = i17;
        this.f291614o = i18;
        this.F.f320726a.r(i16);
        C();
        e1 e1Var = this.f291615p;
        if (e1Var == null || e1Var.f389237a != w63.l.Pause) {
            return;
        }
        e1Var.a(w63.l.Start);
    }

    @Override // w63.m
    public Point m() {
        return new Point(this.f291613n, this.f291614o);
    }

    @Override // w63.m
    public long n() {
        synchronized (this.f291600a) {
            long j16 = this.f291609j;
            if (j16 <= 0) {
                return 0L;
            }
            boolean z16 = x8.f182599a;
            return SystemClock.elapsedRealtime() - j16;
        }
    }

    @Override // kn0.b
    public void o() {
        if (this.I < 0) {
            return;
        }
        e1 e1Var = this.f291615p;
        w63.l lVar = e1Var.f389237a;
        w63.l lVar2 = w63.l.Start;
        w63.l lVar3 = w63.l.PrepareStop;
        if (lVar == lVar2 || lVar == lVar3) {
            if (lVar == lVar3) {
                e1Var.f389237a = w63.l.WaitStop;
            }
            this.f291622w.a(1L);
            a aVar = this.f291607h;
            if (aVar != null) {
                aVar.f389331j = true;
            }
            int i16 = this.I;
            long jNanoTime = System.nanoTime();
            om0.k kVar = this.F;
            kVar.getClass();
            kVar.d(new om0.g(kVar, i16, false, 0L, false, jNanoTime));
            this.f291621v.a(1L);
        }
    }

    @Override // w63.m
    public wk.c p() {
        a aVar = this.f291607h;
        if (aVar != null) {
            return aVar.I;
        }
        return null;
    }

    @Override // w63.m
    public void pause() {
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "pause", null);
        e1 e1Var = this.f291615p;
        if (e1Var == null || e1Var.f389237a != w63.l.Start) {
            return;
        }
        e1Var.a(w63.l.Pause);
    }

    @Override // w63.m
    public String q() {
        return this.f291620u;
    }

    @Override // w63.m
    public void r(int i16, int i17, int i18, int i19) {
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "setSize, width: %s, height: %s, targetWidth: %s, targetHeight: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
        if (i18 % 16 != 0) {
            i18 = s63.d.a(i18);
        }
        if (i19 % 16 != 0) {
            i19 = s63.d.a(i19);
        }
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "setSize, after align, targetWidth: %d, targetHeight: %d", Integer.valueOf(i18), Integer.valueOf(i19));
        this.f291613n = i16;
        this.f291614o = i17;
    }

    @Override // w63.m
    public void reset() {
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "reset, yuvRecorder: %s, aacRecorder: %s, muxer: %s", this.f291608i, this.f291607h, null);
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "reset, yuvRecorder: %s, aacRecorder: %s", this.f291608i, this.f291607h);
        synchronized (this.f291600a) {
            this.f291608i = null;
        }
        this.f291607h = null;
        this.f291624y = false;
    }

    @Override // w63.m
    public void s(String str) {
        this.f291620u = str;
    }

    @Override // w63.m
    public void setMirror(boolean z16) {
    }

    @Override // w63.m
    public void setMute(boolean z16) {
        this.E = z16;
    }

    @Override // w63.m
    public w63.l t() {
        return this.f291615p.f389237a;
    }

    @Override // w63.m
    public void u(w63.k kVar) {
        this.B = kVar;
    }

    @Override // w63.m
    public void v(boolean z16) {
        this.D = z16;
    }

    @Override // w63.m
    public void w(String str) {
        this.f291619t = str;
    }

    @Override // w63.m
    public int x() {
        return this.f291616q;
    }

    @Override // w63.m
    public int y(int i16, boolean z16, int i17) {
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "start, cameraOrientation: %s, isLandscape: %s, degree: %s", Integer.valueOf(i16), Boolean.valueOf(z16), Integer.valueOf(i17));
        this.f291621v.d();
        int iA = 0;
        this.f291603d = 0;
        this.f291622w.d();
        this.A = z16;
        this.f291615p.a(w63.l.WaitStart);
        if (x8.K0(this.f291602c)) {
            m2.e("MicroMsg.Media.X264MP4MuxRecorder", "start error, mCurRecordPath is null!!", null);
            return -1;
        }
        try {
            this.f291601b = w6.r(this.f291602c);
            String strS = w6.s(this.f291602c);
            if (!strS.endsWith("/")) {
                strS = strS.concat("/");
            }
            this.f291618s = strS + "tempRotate.mp4";
        } catch (Exception e16) {
            m2.e("MicroMsg.Media.X264MP4MuxRecorder", "retrieve file name error: %s", e16.getMessage());
        }
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "mCurRecordPath: %s, tempRotateFilePath: %s", this.f291602c, this.f291618s);
        this.f291616q = i16;
        if (!this.f291624y) {
            B(i16);
            this.f291624y = true;
        }
        synchronized (this.f291600a) {
            um0.h hVar = this.F.f320730e;
            lm0.c cVarG = this.H.g();
            m2.j("MicroMsg.Media.X264MP4MuxRecorder", "start videoEncoder, environment:%s, videoTexture:%s", hVar, Integer.valueOf(this.I));
            if (hVar != null && cVarG != null) {
                this.f291608i.c(hVar, cVarG.f298746e, this.f291610k, this.f291611l);
            }
            this.f291609j = SystemClock.elapsedRealtime();
        }
        if (this.E || this.D) {
            m2.j("MicroMsg.Media.X264MP4MuxRecorder", "start yuvRecorder with mute", null);
            this.f291615p.a(w63.l.Start);
        } else {
            iA = this.f291607h.a(new y(this));
            m2.j("MicroMsg.Media.X264MP4MuxRecorder", "start aacRecorder ret: %s", Integer.valueOf(iA));
            e1 e1Var = this.f291615p;
            if (iA != 0) {
                e1Var.a(w63.l.Error);
            } else {
                e1Var.a(w63.l.Initialized);
            }
        }
        return iA;
    }
}
