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
public class k0 implements m {
    public final VideoTransPara A;
    public boolean B;
    public k H;

    /* renamed from: a, reason: collision with root package name */
    public j f389269a;

    /* renamed from: b, reason: collision with root package name */
    public y0 f389270b;

    /* renamed from: c, reason: collision with root package name */
    public final e1 f389271c;

    /* renamed from: e, reason: collision with root package name */
    public n f389273e;

    /* renamed from: f, reason: collision with root package name */
    public String f389274f;

    /* renamed from: l, reason: collision with root package name */
    public int f389280l;

    /* renamed from: m, reason: collision with root package name */
    public int f389281m;

    /* renamed from: n, reason: collision with root package name */
    public final int f389282n;

    /* renamed from: d, reason: collision with root package name */
    public j0 f389272d = null;

    /* renamed from: g, reason: collision with root package name */
    public String f389275g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f389276h = 0;

    /* renamed from: i, reason: collision with root package name */
    public float f389277i = 0.0f;

    /* renamed from: j, reason: collision with root package name */
    public int f389278j = -1;

    /* renamed from: k, reason: collision with root package name */
    public float f389279k = -1.0f;

    /* renamed from: o, reason: collision with root package name */
    public int f389283o = 480;

    /* renamed from: p, reason: collision with root package name */
    public int f389284p = 640;

    /* renamed from: q, reason: collision with root package name */
    public int f389285q = 0;

    /* renamed from: r, reason: collision with root package name */
    public String f389286r = null;

    /* renamed from: s, reason: collision with root package name */
    public HandlerThread f389287s = null;

    /* renamed from: t, reason: collision with root package name */
    public q3 f389288t = null;

    /* renamed from: u, reason: collision with root package name */
    public int f389289u = -1;

    /* renamed from: v, reason: collision with root package name */
    public int f389290v = -1;

    /* renamed from: w, reason: collision with root package name */
    public boolean f389291w = false;

    /* renamed from: x, reason: collision with root package name */
    public String f389292x = null;

    /* renamed from: y, reason: collision with root package name */
    public String f389293y = null;

    /* renamed from: z, reason: collision with root package name */
    public boolean f389294z = false;
    public int C = -1;
    public boolean D = false;
    public String E = "";
    public boolean F = false;
    public int G = 0;
    public boolean I = false;

    /* renamed from: J, reason: collision with root package name */
    public boolean f389268J = false;
    public final v63.o K = new z(this);

    public k0(VideoTransPara videoTransPara) {
        this.f389280l = 480;
        this.f389281m = 640;
        this.f389282n = 1600000;
        this.B = false;
        this.A = videoTransPara;
        this.f389280l = videoTransPara.f66753d;
        this.f389281m = videoTransPara.f66754e;
        int i16 = videoTransPara.f66756g;
        this.f389282n = i16;
        int i17 = v63.w.f379439d.f379372d;
        if (i17 == -1) {
            this.f389282n = i16;
        } else {
            this.f389282n = i17;
        }
        this.f389271c = new e1();
        this.B = false;
    }

    public static void z(k0 k0Var, Runnable runnable) {
        j0 j0Var;
        k0Var.f389271c.a(l.WaitStop);
        y0 y0Var = k0Var.f389270b;
        if (y0Var != null) {
            int i16 = y0Var.f389389a;
            float fA = (y0Var.f389390b * 1000.0f) / k0Var.f389270b.a();
            m2.j("MicroMsg.MMSightFFMpegRecorder", "stop, bufID %d, frameCount %d, duration %dms, %.6ffps", Integer.valueOf(i16), Integer.valueOf(k0Var.f389270b.f389390b), Long.valueOf(k0Var.f389270b.a()), Float.valueOf(fA));
            k0Var.f389276h = (int) k0Var.f389270b.a();
            k0Var.f389277i = fA;
            k0Var.f389270b.c();
            j0 j0Var2 = k0Var.f389272d;
            if (j0Var2 != null) {
                j0Var2.f389259g = fA;
                j0Var2.f389260h = k0Var.f389276h;
                j0Var2.f389266q = runnable;
                j0Var2.f389261i = true;
                j0Var2.b();
            }
        }
        j jVar = k0Var.f389269a;
        if (jVar != null && !k0Var.I) {
            jVar.f(new c0(k0Var));
        }
        k0Var.f389271c.a(l.Stop);
        k0Var.E = w6.q(k0Var.f389275g);
        if (k0Var.f389272d == null) {
            m2.e("MicroMsg.MMSightFFMpegRecorder", "encodeRunnable is null!, directly call stopcallback", null);
            k0Var.reset();
            x3.h(runnable);
        }
        if (!k0Var.I || (j0Var = k0Var.f389272d) == null) {
            return;
        }
        j0Var.f389262m = true;
    }

    public final boolean A(int i16) {
        int i17;
        int i18;
        int i19;
        int i26;
        int iC;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z17 = v63.w.f379439d.f379373e;
        this.f389291w = z17;
        this.f389285q = i16;
        if (z17) {
            int i27 = (i16 == 0 || i16 == 180) ? this.f389283o : this.f389284p;
            int i28 = (i16 == 0 || i16 == 180) ? this.f389284p : this.f389283o;
            int i29 = (i16 == 0 || i16 == 180) ? this.f389280l : this.f389281m;
            i17 = (i16 == 0 || i16 == 180) ? this.f389281m : this.f389280l;
            i18 = i27;
            i19 = i28;
            i26 = i29;
        } else {
            int i36 = (i16 == 0 || i16 == 180) ? this.f389283o : this.f389284p;
            int i37 = (i16 == 0 || i16 == 180) ? this.f389284p : this.f389283o;
            i26 = this.f389280l;
            i17 = this.f389281m;
            int i38 = i36;
            i19 = i37;
            i18 = i38;
        }
        int i39 = this.f389282n;
        VideoTransPara videoTransPara = this.A;
        int iInitDataBufferForMMSightLock = SightVideoJNI.initDataBufferForMMSightLock(i18, i19, i16, i26, i17, videoTransPara.f66755f, i39, videoTransPara.f66764r, 8, videoTransPara.f66763q, 23.0f, videoTransPara.N, z17, true, videoTransPara.f66757h, false, false, false);
        if (iInitDataBufferForMMSightLock < 0) {
            m2.e("MicroMsg.MMSightFFMpegRecorder", "init failed!", null);
            v63.x.c();
            return false;
        }
        this.C = iInitDataBufferForMMSightLock;
        y0 y0Var = new y0(this.f389291w, i16, i26, i17, false);
        this.f389270b = y0Var;
        int iB = y0Var.b(iInitDataBufferForMMSightLock, i16);
        int i46 = CaptureMMProxy.getInstance() != null ? CaptureMMProxy.getInstance().getInt(y2.USERINFO_LOCAL_SIGHT_AUDIO_RECORDER_TYPE_INT_SYNC, -1) : -1;
        if (i46 < 0) {
            p pVar = new p(videoTransPara.f66761o, videoTransPara.f66760n, videoTransPara.f66762p, com.tencent.mm.plugin.sight.base.c.a(true, videoTransPara.K == 1));
            this.f389269a = pVar;
            pVar.b(this.I);
            int iC2 = this.f389269a.c(iInitDataBufferForMMSightLock, com.tencent.mm.plugin.sight.base.e.a(this.f389275g));
            if (iB < 0 || iC2 < 0) {
                m2.e("MicroMsg.MMSightFFMpegRecorder", "init yuv or aac recorder error!! %d %d", Integer.valueOf(iB), Integer.valueOf(iC2));
                if (iC2 < 0 && iB >= 0) {
                    m2.s("MicroMsg.MMSightFFMpegRecorder", "aac init error, try mediarecorder now", null);
                    this.f389269a.clear();
                    w wVar = new w(videoTransPara.f66761o, videoTransPara.f66760n, videoTransPara.f66762p);
                    this.f389269a = wVar;
                    wVar.b(this.I);
                    int iC3 = this.f389269a.c(iInitDataBufferForMMSightLock, com.tencent.mm.plugin.sight.base.e.a(this.f389275g));
                    m2.s("MicroMsg.MMSightFFMpegRecorder", "MMSightAACMediaRecorder init ret: %s", Integer.valueOf(iC3));
                    if (iC3 >= 0) {
                        return true;
                    }
                }
                SightVideoJNI.releaseBigSightDataBufferLock(iInitDataBufferForMMSightLock);
                v63.x.c();
                return false;
            }
        } else {
            if (i46 == 1) {
                p pVar2 = new p(videoTransPara.f66761o, videoTransPara.f66760n, videoTransPara.f66762p, com.tencent.mm.plugin.sight.base.c.a(true, videoTransPara.K == 1));
                this.f389269a = pVar2;
                pVar2.b(this.I);
                iC = this.f389269a.c(iInitDataBufferForMMSightLock, com.tencent.mm.plugin.sight.base.e.a(this.f389275g));
            } else if (i46 == 2) {
                w wVar2 = new w(videoTransPara.f66761o, videoTransPara.f66760n, videoTransPara.f66762p);
                this.f389269a = wVar2;
                wVar2.b(this.I);
                iC = this.f389269a.c(iInitDataBufferForMMSightLock, com.tencent.mm.plugin.sight.base.e.a(this.f389275g));
            } else {
                iC = 0;
            }
            if (iB < 0 || iC < 0) {
                m2.e("MicroMsg.MMSightFFMpegRecorder", "init yuv or aac recorder error!! %d %d", Integer.valueOf(iB), Integer.valueOf(iC));
                SightVideoJNI.releaseBigSightDataBufferLock(iInitDataBufferForMMSightLock);
                v63.x.c();
                return false;
            }
        }
        m2.j("MicroMsg.MMSightFFMpegRecorder", "initImpl used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return true;
    }

    public final void B() {
        m2.j("MicroMsg.MMSightFFMpegRecorder", "ashutest::pcm ready", null);
        j0 j0Var = this.f389272d;
        if (j0Var != null && !j0Var.f389264o) {
            m2.e("MicroMsg.MMSightFFMpegRecorder", "ashutest::OnPcmReady, last encode thread[%s] status error!!! MUST NOT BE HERE", j0Var);
            synchronized (this.f389272d.f389265p) {
                C(this.f389272d.f389257e);
            }
        }
        e1 e1Var = this.f389271c;
        if (e1Var.f389237a != l.Initialized) {
            m2.s("MicroMsg.MMSightFFMpegRecorder", "ashutest::not MediaStatus.Initialized, maybe canceled by user", null);
            return;
        }
        e1Var.a(l.Start);
        j0 j0Var2 = new j0(this);
        this.f389272d = j0Var2;
        j0Var2.f389257e = this.C;
        StringBuilder sb6 = new StringBuilder("SightCustomAsyncMediaRecorder_encode_");
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime());
        ot4.d.c(j0Var2, sb6.toString(), 5);
    }

    public final boolean C(int i16) {
        j0 j0Var = this.f389272d;
        if (j0Var == null || j0Var.f389264o) {
            return false;
        }
        if (!j0Var.f389261i) {
            j0Var.f389266q = null;
            j0Var.f389263n = true;
            j0Var.f389262m = true;
            j0Var.b();
        }
        synchronized (this.f389272d.f389265p) {
            SightVideoJNI.releaseBigSightDataBufferLock(i16);
            int i17 = this.f389272d.f389257e;
            if (i17 != i16) {
                SightVideoJNI.releaseBigSightDataBufferLock(i17);
            }
        }
        return true;
    }

    @Override // w63.m
    public String a() {
        return this.f389274f;
    }

    @Override // w63.m
    public String b() {
        return this.f389292x;
    }

    @Override // w63.m
    public float c() {
        return this.f389277i;
    }

    @Override // w63.m
    public void cancel() {
        m2.j("MicroMsg.MMSightFFMpegRecorder", "cancel", null);
        l lVar = l.WaitStop;
        e1 e1Var = this.f389271c;
        e1Var.a(lVar);
        clear();
        e1Var.a(l.Stop);
    }

    @Override // w63.m
    public void clear() {
        int i16;
        y0 y0Var = this.f389270b;
        if (y0Var != null) {
            i16 = y0Var.f389389a;
            if (i16 < 0) {
                return;
            } else {
                y0Var.c();
            }
        } else {
            i16 = -1;
        }
        j jVar = this.f389269a;
        if (jVar != null) {
            jVar.f(null);
        }
        j0 j0Var = this.f389272d;
        if (j0Var != null) {
            boolean z16 = j0Var.f389263n;
        }
        if (i16 >= 0 && !C(i16)) {
            SightVideoJNI.releaseRecorderBufferRef("clear");
            SightVideoJNI.releaseBigSightDataBufferLock(i16);
        }
        HandlerThread handlerThread = this.f389287s;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    @Override // w63.m
    public int d() {
        return Math.round(this.f389276h / 1000.0f);
    }

    @Override // w63.m
    public void e(float f16) {
        m2.j("MicroMsg.MMSightFFMpegRecorder", "overrideFps: %s", Float.valueOf(f16));
        this.f389279k = f16;
    }

    @Override // w63.m
    public void f(String str) {
        this.f389275g = str;
    }

    @Override // w63.m
    public void g(Runnable runnable) {
        q3 q3Var;
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(this.f389272d == null);
        j0 j0Var = this.f389272d;
        objArr[1] = Boolean.valueOf(j0Var != null && j0Var.f389261i);
        j0 j0Var2 = this.f389272d;
        objArr[2] = Boolean.valueOf(j0Var2 != null && j0Var2.f389262m);
        m2.j("MicroMsg.MMSightFFMpegRecorder", "stop, encodeThread null ? %B, has trigger finish ? %B, has finish callback ? %B", objArr);
        j0 j0Var3 = this.f389272d;
        if (j0Var3 != null && j0Var3.f389261i) {
            synchronized (j0Var3.f389265p) {
                reset();
                x3.h(runnable);
            }
        } else {
            m2.j("MicroMsg.MMSightFFMpegRecorder", "stopOnCameraDataThread: %s, writeCameraDataHandler: %s", Boolean.valueOf(this.f389268J), this.f389288t);
            if (!this.f389268J || (q3Var = this.f389288t) == null) {
                ot4.d.b(new b0(this, runnable), "MMSightFFMpegRecorder_stop");
            } else {
                q3Var.post(new a0(this, runnable));
            }
        }
    }

    @Override // w63.m
    public String getFilePath() {
        return this.f389275g;
    }

    @Override // w63.m
    public v63.o getFrameDataCallback() {
        return this.K;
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
        m2.j("MicroMsg.MMSightFFMpegRecorder", "overrideDurationMs: %s", Integer.valueOf(i16));
        this.f389278j = i16;
    }

    @Override // w63.m
    public boolean j() {
        return this.D;
    }

    @Override // w63.m
    public boolean k(int i16) {
        if (this.B) {
            return true;
        }
        m2.j("MicroMsg.MMSightFFMpegRecorder", "preInit, cameraOrientation: %s", Integer.valueOf(i16));
        boolean zA = A(i16);
        this.B = true;
        m2.j("MicroMsg.MMSightFFMpegRecorder", "initImpl result: %s", Boolean.valueOf(zA));
        return zA;
    }

    @Override // w63.m
    public void l(int i16, int i17, int i18) {
        m2.j("MicroMsg.MMSightFFMpegRecorder", "resume, cameraOrientation: %s", Integer.valueOf(i16));
        e1 e1Var = this.f389271c;
        if (e1Var == null || e1Var.f389237a != l.Pause) {
            return;
        }
        y0 y0Var = this.f389270b;
        if (y0Var != null) {
            m2.j("MicroMsg.MMSightX264YUVRecorder", "resume, newRotate: %s, frameWidth: %s, frameHeight: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
            y0Var.f389397i = i16;
        }
        e1Var.a(l.Start);
    }

    @Override // w63.m
    public Point m() {
        return new Point(this.f389283o, this.f389284p);
    }

    @Override // w63.m
    public long n() {
        return this.f389270b.a();
    }

    @Override // w63.m
    public wk.c p() {
        j jVar = this.f389269a;
        if (jVar != null) {
            return jVar.e();
        }
        return null;
    }

    @Override // w63.m
    public void pause() {
        m2.j("MicroMsg.MMSightFFMpegRecorder", "pause", null);
        e1 e1Var = this.f389271c;
        if (e1Var == null || e1Var.f389237a != l.Start) {
            return;
        }
        e1Var.a(l.Pause);
    }

    @Override // w63.m
    public String q() {
        return this.f389293y;
    }

    @Override // w63.m
    public void r(int i16, int i17, int i18, int i19) {
        m2.j("MicroMsg.MMSightFFMpegRecorder", "setSize, width: %s, height: %s", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f389280l = i18;
        this.f389281m = i19;
        this.f389283o = i16;
        this.f389284p = i17;
        x.f389385d.m(Integer.valueOf(((i16 * i17) * 3) / 2));
    }

    @Override // w63.m
    public void reset() {
        m2.j("MicroMsg.MMSightFFMpegRecorder", "reset", null);
        this.f389271c.f389237a = l.Stop;
        this.D = false;
        j jVar = this.f389269a;
        if (jVar != null) {
            jVar.clear();
        }
        y0 y0Var = this.f389270b;
        if (y0Var != null) {
            SightVideoJNI.releaseBigSightDataBufferLock(y0Var.f389389a);
            y0Var.f389389a = -1;
            synchronized (y0.class) {
                y0Var.f389390b = 0;
            }
            y0Var.f389391c = 0L;
        }
        clear();
    }

    @Override // w63.m
    public void s(String str) {
        this.f389293y = str;
    }

    @Override // w63.m
    public void setMute(boolean z16) {
    }

    @Override // w63.m
    public l t() {
        return this.f389271c.f389237a;
    }

    @Override // w63.m
    public void u(k kVar) {
        this.H = kVar;
    }

    @Override // w63.m
    public void v(boolean z16) {
        this.I = z16;
    }

    @Override // w63.m
    public void w(String str) {
        this.f389292x = str;
    }

    @Override // w63.m
    public int x() {
        return this.f389285q;
    }

    @Override // w63.m
    public int y(int i16, boolean z16, int i17) {
        e1 e1Var = this.f389271c;
        m2.j("MicroMsg.MMSightFFMpegRecorder", "request start, last status %s, cameraOrientation: %s, isLandscape: %s, degree: %s", e1Var.f389237a, Integer.valueOf(i16), Boolean.valueOf(z16), Integer.valueOf(i17));
        this.F = z16;
        this.f389276h = 0;
        this.G = i17;
        e1Var.a(l.WaitStart);
        Object[] objArr = new Object[3];
        objArr[0] = this.f389275g;
        objArr[1] = Boolean.valueOf(this.f389272d == null);
        j0 j0Var = this.f389272d;
        objArr[2] = Boolean.valueOf(j0Var == null || j0Var.f389264o);
        m2.j("MicroMsg.MMSightFFMpegRecorder", "initialize: filePath[%s], encodeThread null[%B], encodeThreadFinish[%B]", objArr);
        j0 j0Var2 = this.f389272d;
        if (j0Var2 != null && !j0Var2.f389264o) {
            m2.s("MicroMsg.MMSightFFMpegRecorder", "ERROR, status, wait last encode thread finish!!! MUST NOT BE HERE", null);
            return -1;
        }
        if (x8.K0(this.f389275g)) {
            m2.e("MicroMsg.MMSightFFMpegRecorder", "start error, mCurRecordPath is null!!", null);
            return -1;
        }
        this.f389274f = w6.r(this.f389275g);
        m2.j("MicroMsg.MMSightFFMpegRecorder", "mCurRecordPath: %s", this.f389275g);
        this.f389285q = i16;
        m2.j("MicroMsg.MMSightFFMpegRecorder", "start, cameraOrientation: %s", Integer.valueOf(i16));
        if (!this.B) {
            A(i16);
            this.B = true;
        }
        y0 y0Var = this.f389270b;
        if (0 == y0Var.f389391c) {
            y0Var.f389391c = System.currentTimeMillis();
        }
        int iA = !this.I ? this.f389269a.a(new d0(this)) : 0;
        m2.j("MicroMsg.MMSightFFMpegRecorder", "start aac recorder ret: %d", Integer.valueOf(iA));
        int i18 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("BigSightWriteCameraData", 0);
        this.f389287s = handlerThreadA;
        handlerThreadA.start();
        this.f389288t = new e0(this, this.f389287s.getLooper());
        this.D = false;
        if (iA != 0) {
            e1Var.a(l.Error);
        } else {
            e1Var.a(l.Initialized);
        }
        v63.x.a();
        m2.j("MicroMsg.MMSightRecorderIDKeyStat", "markFFMpegCapture", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(440L, 1L, 1L, false);
        if (this.I) {
            B();
        }
        return iA;
    }
}
