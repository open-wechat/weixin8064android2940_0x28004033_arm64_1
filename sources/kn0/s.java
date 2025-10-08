package kn0;

import android.graphics.Point;
import android.opengl.EGLContext;
import android.os.SystemClock;
import android.util.Pair;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.LinkedList;
import java.util.Objects;
import rd5.t0;
import rd5.u0;
import w63.e1;

/* loaded from: classes13.dex */
public class s implements b {

    /* renamed from: a0 */
    public static final Object f291688a0 = new Object();
    public String A;
    public boolean B;
    public int C;
    public w63.k D;
    public Runnable E;
    public boolean F;
    public boolean G;
    public final v40.z H;
    public final om0.k I;

    /* renamed from: J */
    public final EGLContext f291689J;
    public int K;
    public long L;
    public long M;
    public boolean N;
    public double O;
    public long P;
    public long Q;
    public long R;
    public boolean S;
    public int T;
    public int U;
    public boolean V;
    public boolean W;
    public di5.a X;
    public final Runnable Y;
    public final v63.o Z;

    /* renamed from: a */
    public final Object f291690a;

    /* renamed from: b */
    public String f291691b;

    /* renamed from: c */
    public String f291692c;

    /* renamed from: d */
    public int f291693d;

    /* renamed from: e */
    public float f291694e;

    /* renamed from: f */
    public int f291695f;

    /* renamed from: g */
    public float f291696g;

    /* renamed from: h */
    public a f291697h;

    /* renamed from: i */
    public jm0.b f291698i;

    /* renamed from: j */
    public int f291699j;

    /* renamed from: k */
    public int f291700k;

    /* renamed from: l */
    public int f291701l;

    /* renamed from: m */
    public int f291702m;

    /* renamed from: n */
    public int f291703n;

    /* renamed from: o */
    public e1 f291704o;

    /* renamed from: p */
    public int f291705p;

    /* renamed from: q */
    public com.tencent.mm.plugin.sight.base.h f291706q;

    /* renamed from: r */
    public boolean f291707r;

    /* renamed from: s */
    public String f291708s;

    /* renamed from: t */
    public String f291709t;

    /* renamed from: u */
    public String f291710u;

    /* renamed from: v */
    public final v63.c f291711v;

    /* renamed from: w */
    public final v63.c f291712w;

    /* renamed from: x */
    public VideoTransPara f291713x;

    /* renamed from: y */
    public boolean f291714y;

    /* renamed from: z */
    public boolean f291715z;

    public s(VideoTransPara videoTransPara, pm0.c cVar, EGLContext eGLContext, int i16, v40.z zVar) {
        this.f291690a = new Object();
        this.f291692c = "";
        this.f291693d = 0;
        this.f291694e = 0.0f;
        this.f291695f = -1;
        this.f291696g = -1.0f;
        this.f291699j = 480;
        this.f291700k = 640;
        this.f291701l = 1600000;
        this.f291702m = 480;
        this.f291703n = 640;
        this.f291706q = null;
        this.f291707r = false;
        this.f291708s = null;
        this.f291709t = null;
        this.f291710u = null;
        this.f291711v = new v63.c("yuvRecorderWriteData");
        this.f291712w = new v63.c("frameCountCallback");
        this.f291714y = false;
        this.f291715z = false;
        this.A = "";
        this.B = false;
        this.C = 0;
        this.E = null;
        this.F = false;
        this.G = false;
        this.H = null;
        this.I = null;
        this.f291689J = null;
        this.K = -1;
        this.L = 0L;
        this.M = 0L;
        this.N = false;
        this.O = 0.0d;
        this.P = 0L;
        this.Q = 0L;
        this.R = 0L;
        this.S = false;
        new LinkedList();
        this.T = 0;
        this.U = 0;
        this.V = false;
        this.W = false;
        this.Y = new f(this);
        this.Z = new g(this);
        z(videoTransPara);
        this.H = zVar;
        this.f291689J = eGLContext;
        this.I = new om0.k(cVar);
        this.K = i16;
        m2.o("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] textureId : " + i16, new Object[0]);
    }

    public boolean A() {
        e1 e1Var = this.f291704o;
        w63.l lVar = e1Var.f389237a;
        w63.l lVar2 = w63.l.Start;
        w63.l lVar3 = w63.l.PrepareStop;
        if (lVar != lVar2 && lVar != lVar3) {
            return false;
        }
        if (lVar == lVar3) {
            e1Var.f389237a = w63.l.WaitStop;
            m2.o("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] forward one more frame", new Object[0]);
        }
        a aVar = this.f291697h;
        if (aVar != null) {
            aVar.f389331j = true;
        }
        this.f291712w.a(1L);
        this.f291711v.a(1L);
        return true;
    }

    public final boolean B(int i16) {
        com.tencent.mm.plugin.sight.base.h hVar;
        this.W = false;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        VideoTransPara videoTransPara = this.f291713x;
        this.f291701l = videoTransPara.f66756g;
        hm0.d dVar = new hm0.d(videoTransPara.f66752J == 1);
        if (dVar.f263316i) {
            m2.e("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] encodeConfig  InitError", null);
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markMediaCodecYUVInitError", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(985L, 26L, 1L);
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(dVar.f263321n, "video/hevc");
        this.f291707r = zB;
        if (zB) {
            qy1.d dVarG = qy1.d.g();
            iw1.c0 c0Var = iw1.c0.clicfg_expt_test_1;
            String strJ = dVarG.j("clicfg_c2c_capture_hevc_bitrate_ratio", "0.75", true, true);
            if (!x8.K0(strJ)) {
                try {
                    this.f291701l = (int) (this.f291701l * Float.parseFloat(strJ));
                } catch (Exception e16) {
                    m2.e("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] init failed, stringRatio: " + strJ + " error: " + e16.getMessage(), null);
                }
            }
        }
        int i17 = this.f291699j;
        int i18 = this.f291700k;
        int i19 = this.f291701l;
        float f16 = this.f291713x.f66755f;
        boolean zA = com.tencent.mm.plugin.sight.base.c.a(false, this.f291707r);
        synchronized (com.tencent.mm.plugin.sight.base.h.f152662c) {
            hVar = new com.tencent.mm.plugin.sight.base.h(SightVideoJNI.initDataBufferForCapture(i17, i18, false, i19, f16, -1, -1, -1, -1.0f, -1, false, false, zA, com.tencent.mm.plugin.sight.base.c.b()));
        }
        this.f291706q = hVar;
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] init, bufId: %s", this.f291706q);
        com.tencent.mm.plugin.sight.base.h hVar2 = this.f291706q;
        if (hVar2 != null) {
            if (hVar2.f152663a >= 0) {
                this.f291705p = i16;
                this.f291700k = s63.d.a(this.f291700k);
                this.f291699j = s63.d.a(this.f291699j);
                if (this.f291707r && dVar.f263321n.equals("video/hevc")) {
                    m2.j("MicroMsg.MediaEditorIDKeyStat", "markCaptureUseHwHevc", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 181L, 1L, false);
                }
                m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] mTargetRate " + this.f291701l + "  videoParams.fps: " + this.f291713x.f66755f + " mTargetHeight:" + this.f291700k + " mTargetWidth:" + this.f291699j + ", minQP:" + this.f291713x.D + ", maxQP:" + this.f291713x.E, null);
                dVar.f263311d = this.f291701l;
                VideoTransPara videoTransPara2 = this.f291713x;
                dVar.f263312e = videoTransPara2.f66755f;
                dVar.f263310c = this.f291700k;
                dVar.f263309b = this.f291699j;
                dVar.f263319l = videoTransPara2.E;
                dVar.f263318k = videoTransPara2.D;
                try {
                    jm0.l lVar = new jm0.l(dVar, new j(this, 1000 / r10));
                    this.f291698i = lVar;
                    this.V = false;
                    this.I.c(lVar.c(), this.f291689J, false, new k(this));
                    Object obj = f291688a0;
                    synchronized (obj) {
                        try {
                        } catch (Exception e17) {
                            m2.n("MicroMsg.Media.MediaCodecMP4MuxRecorder", e17, "[" + hashCode() + "] initSurfaceLock wait error", new Object[0]);
                        }
                        if (!this.V) {
                            obj.wait(500L);
                        }
                    }
                    this.I.f320731f = new m(this);
                    D();
                    VideoTransPara videoTransPara3 = this.f291713x;
                    a aVar = new a(videoTransPara3.f66761o, videoTransPara3.f66760n, videoTransPara3.f66762p, com.tencent.mm.plugin.sight.base.c.a(false, this.f291707r));
                    this.f291697h = aVar;
                    aVar.f389332k = this.F;
                    int iN = aVar.n(this.f291706q, com.tencent.mm.plugin.sight.base.e.a(this.f291692c));
                    m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] initImpl used %sms, ret:%s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Integer.valueOf(iN));
                    if (iN == 0) {
                        return true;
                    }
                    m2.j("MicroMsg.MediaEditorIDKeyStat", "markMediaCodecAACRecorderInitFailed", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(985L, 16L, 1L);
                    return false;
                } catch (Exception e18) {
                    C();
                    m2.n("MicroMsg.Media.MediaCodecMP4MuxRecorder", e18, "[" + hashCode() + "] init encoder error", new Object[0]);
                    r4.G().putBoolean("mediacodec_create_error", true);
                    m2.j("MicroMsg.MediaEditorIDKeyStat", "markMediaCodecInitFailed", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(985L, 14L, 1L);
                    return false;
                }
            }
        }
        m2.e("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] init failed!", null);
        m2.j("MicroMsg.MediaEditorIDKeyStat", "markMediaCodecInitFailed", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(985L, 14L, 1L);
        return false;
    }

    public final void C() {
        if (this.W) {
            return;
        }
        this.W = true;
        try {
            m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] start release recorder", null);
            this.E = null;
            this.f291704o.a(w63.l.WaitStop);
            synchronized (this.f291690a) {
                m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] start release videoEncoder", null);
                jm0.b bVar = this.f291698i;
                if (bVar != null) {
                    bVar.b();
                    this.f291698i.e();
                    this.f291698i = null;
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 160L, 1L, false);
                }
                m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] end release videoEncoder", null);
            }
            a aVar = this.f291697h;
            if (aVar != null) {
                aVar.f(new r(this));
                this.f291697h.clear();
                this.f291697h = null;
            }
            m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] release buf-id ? %s", this.f291706q);
            this.f291706q.c();
            this.f291704o.a(w63.l.Stop);
            om0.k kVar = this.I;
            if (kVar != null) {
                kVar.e();
            }
            this.L = 0L;
            this.M = 0L;
            this.O = 0.0d;
            this.P = 0L;
            this.Q = 0L;
            this.R = 0L;
            this.N = false;
            this.f291714y = false;
        } catch (Exception e16) {
            m2.n("MicroMsg.Media.MediaCodecMP4MuxRecorder", e16, "[" + hashCode() + "] clear error: %s", e16.getMessage());
        }
    }

    public final void D() {
        int i16 = this.f291699j;
        int i17 = this.f291700k;
        om0.k kVar = this.I;
        kVar.f320726a.t(i16, i17);
        int i18 = this.f291705p;
        pm0.c cVar = kVar.f320726a;
        cVar.r(i18);
        cVar.u(this.f291702m, this.f291703n);
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] outputWidth: %s, outputHeight: %s, cameraPreviewWidth: %s, cameraPreviewHeight: %s, getDataRotate: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(this.f291702m), Integer.valueOf(this.f291703n), Integer.valueOf(this.f291705p));
    }

    public final void E(boolean z16, boolean z17, boolean z18, long j16) {
        if (this.K >= 0) {
            if (A() || !z17) {
                Pair pairF = F();
                if (((Boolean) pairF.second).booleanValue()) {
                    int i16 = this.K;
                    long jLongValue = ((Long) pairF.first).longValue();
                    om0.k kVar = this.I;
                    kVar.getClass();
                    kVar.d(new om0.g(kVar, i16, z18, j16, z16, jLongValue));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.util.Pair F() {
        /*
            r12 = this;
            long r0 = r12.Q
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L22
            long r0 = java.lang.System.nanoTime()
            long r4 = r12.Q
            long r0 = r0 - r4
            long r4 = r12.P
            long r4 = r4 + r0
            r12.P = r4
            long r4 = r12.R
            float r4 = (float) r4
            float r0 = (float) r0
            r1 = 1232348160(0x49742400, float:1000000.0)
            float r0 = r0 / r1
            float r4 = r4 + r0
            long r0 = (long) r4
            r12.R = r0
            r12.Q = r2
        L22:
            long r0 = r12.M
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L38
            long r0 = java.lang.System.nanoTime()
            long r4 = r12.M
            long r0 = r0 - r4
            long r4 = r12.L
            long r0 = r0 + r4
            long r4 = r12.P
            long r0 = r0 - r4
            r12.P = r2
            goto L39
        L38:
            r0 = r2
        L39:
            boolean r4 = r12.N
            r5 = 1
            if (r4 == 0) goto L67
            w63.e1 r4 = r12.f291704o
            w63.l r4 = r4.f389237a
            w63.l r6 = w63.l.WaitStop
            if (r4 == r6) goto L5e
            long r6 = r12.L
            int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r4 == 0) goto L5e
            long r6 = r0 - r6
            double r6 = (double) r6
            double r8 = r12.O
            r10 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r8 = r8 * r10
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 < 0) goto L5c
            goto L5e
        L5c:
            r4 = 0
            goto L70
        L5e:
            r12.L = r0
            long r6 = java.lang.System.nanoTime()
            r12.M = r6
            goto L6f
        L67:
            r12.L = r0
            long r6 = java.lang.System.nanoTime()
            r12.M = r6
        L6f:
            r4 = r5
        L70:
            r6 = 1000(0x3e8, double:4.94E-321)
            long r8 = r0 / r6
            int r2 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r2 != 0) goto L92
            int r2 = r12.T
            int r2 = r2 + r5
            r12.T = r2
            com.tencent.mm.plugin.sight.base.h r2 = r12.f291706q
            com.tencent.mm.modelcontrol.VideoTransPara r3 = r12.f291713x
            int r3 = r3.f66755f
            float r3 = (float) r3
            r10 = 1148846080(0x447a0000, float:1000.0)
            float r10 = r10 / r3
            int r3 = java.lang.Math.round(r10)
            int r3 = r3 * (-1)
            long r10 = (long) r3
            long r10 = r10 * r6
            r2.f(r10)
        L92:
            int r2 = r12.T
            int r2 = r2 + r5
            r12.T = r2
            if (r4 == 0) goto L9e
            com.tencent.mm.plugin.sight.base.h r2 = r12.f291706q
            r2.f(r8)
        L9e:
            android.util.Pair r2 = new android.util.Pair
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            r2.<init>(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kn0.s.F():android.util.Pair");
    }

    @Override // w63.m
    public String a() {
        return this.f291691b;
    }

    @Override // w63.m
    public String b() {
        return this.f291709t;
    }

    @Override // w63.m
    public float c() {
        return this.f291694e;
    }

    @Override // w63.m
    public void cancel() {
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] cancel", null);
        C();
    }

    @Override // w63.m
    public void clear() {
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] clear", null);
        C();
    }

    @Override // w63.m
    public int d() {
        return Math.round(this.f291693d / 1000.0f);
    }

    @Override // w63.m
    public void e(float f16) {
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] overrideFps: %s", Float.valueOf(f16));
        this.f291696g = f16;
    }

    @Override // w63.m
    public void f(String str) {
        this.f291692c = str;
    }

    @Override // w63.m
    public void g(Runnable runnable) {
        this.E = runnable;
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] !!!!!stop, stopCallback: %s !!!", runnable);
        if (this.f291698i == null || (this.f291697h == null && !this.G)) {
            m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] error, yuvRecorder or aacRecorder is null", null);
            if (runnable != null) {
                x3.h(runnable);
                return;
            }
            return;
        }
        e1 e1Var = this.f291704o;
        if (e1Var != null && e1Var.f389237a == w63.l.Stop) {
            m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] stop, already in stop videoRecordStatus", null);
            a aVar = this.f291697h;
            if (aVar != null) {
                aVar.clear();
            }
            if (runnable != null) {
                x3.h(runnable);
                return;
            }
            return;
        }
        m2.j("MicroMsg.MediaEditorIDKeyStat", "markMediaCodecStartWait", null);
        boolean z16 = x8.f182599a;
        um0.p.f374275b = SystemClock.elapsedRealtime();
        if (this.f291704o != null) {
            u0 u0Var = t0.f344539d;
            Runnable runnable2 = this.Y;
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            Objects.requireNonNull(runnable2);
            t0Var.w(runnable2, 1500L, "record_stop_timeout");
            this.f291704o.a(w63.l.PrepareStop);
        }
        if (this.Q > 0) {
            this.R = (long) (this.R + ((System.nanoTime() - this.Q) / 1000000.0f));
        }
        jm0.l lVar = (jm0.l) this.f291698i;
        lVar.getClass();
        this.f291693d = (int) (SystemClock.elapsedRealtime() - lVar.f280984p);
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] stop, mDurationMS:%s, accumulatePauseTime:%s", Integer.valueOf(this.f291693d), Long.valueOf(this.R));
        long j16 = this.R;
        if (j16 > 0) {
            this.f291693d = (int) (this.f291693d - j16);
        }
    }

    @Override // w63.m
    public String getFilePath() {
        return this.f291692c;
    }

    @Override // w63.m
    public v63.o getFrameDataCallback() {
        return this.Z;
    }

    @Override // w63.m
    public String getMd5() {
        String str = this.A;
        boolean z16 = x8.f182599a;
        return str == null ? "" : str;
    }

    @Override // w63.m
    public boolean h() {
        return this.B;
    }

    @Override // w63.m
    public void i(int i16) {
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] overrideDurationMs: %s", Integer.valueOf(i16));
        this.f291695f = i16;
    }

    @Override // w63.m
    public boolean j() {
        return false;
    }

    @Override // w63.m
    public boolean k(int i16) {
        if (this.f291714y) {
            return true;
        }
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] preInit, cameraOrientation %d", Integer.valueOf(i16));
        boolean zB = B(i16);
        this.f291714y = true;
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] initImpl result: %s", Boolean.valueOf(zB));
        return zB;
    }

    @Override // w63.m
    public void l(int i16, int i17, int i18) {
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] resume, cameraOrientation: %s, cameraPreviewWidth:%s, cameraPreviewHeight:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        this.f291705p = i16;
        this.f291702m = i17;
        this.f291703n = i18;
        this.I.f320726a.r(i16);
        D();
        e1 e1Var = this.f291704o;
        if (e1Var == null || e1Var.f389237a != w63.l.Pause) {
            return;
        }
        e1Var.a(w63.l.Start);
        a aVar = this.f291697h;
        if (aVar != null) {
            m2.j("MicroMsg.MMSightAACMediaCodecRecorder", "resume, pauseTime:%s", Long.valueOf(aVar.D));
            aVar.B = false;
            long j16 = aVar.D;
            if (j16 > 0) {
                long j17 = aVar.C;
                boolean z16 = x8.f182599a;
                aVar.C = j17 + (SystemClock.elapsedRealtime() - j16);
            }
            aVar.D = 0L;
            aVar.f389331j = true;
        }
    }

    @Override // w63.m
    public Point m() {
        return new Point(this.f291702m, this.f291703n);
    }

    @Override // w63.m
    public long n() {
        jm0.b bVar = this.f291698i;
        if (bVar == null) {
            return 0L;
        }
        boolean z16 = x8.f182599a;
        return SystemClock.elapsedRealtime() - ((jm0.l) bVar).f280984p;
    }

    @Override // kn0.b
    public void o() {
        E(true, true, false, 0L);
    }

    @Override // w63.m
    public wk.c p() {
        a aVar = this.f291697h;
        if (aVar != null) {
            return aVar.I;
        }
        return null;
    }

    @Override // w63.m
    public void pause() {
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] pause", null);
        e1 e1Var = this.f291704o;
        if (e1Var == null || e1Var.f389237a != w63.l.Start) {
            return;
        }
        e1Var.a(w63.l.Pause);
        a aVar = this.f291697h;
        if (aVar != null) {
            aVar.f389331j = false;
            aVar.B = true;
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aVar.D = jElapsedRealtime;
            m2.j("MicroMsg.MMSightAACMediaCodecRecorder", "pause, time:%s", Long.valueOf(jElapsedRealtime));
        }
        this.Q = System.nanoTime();
    }

    @Override // w63.m
    public String q() {
        return this.f291710u;
    }

    @Override // w63.m
    public void r(int i16, int i17, int i18, int i19) {
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] setSize, width: %s, height: %s, targetWidth: %s, targetHeight: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
        if (i18 % 16 != 0) {
            i18 = s63.d.a(i18);
        }
        if (i19 % 16 != 0) {
            i19 = s63.d.a(i19);
        }
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] setSize, after align, targetWidth: %d, targetHeight: %d", Integer.valueOf(i18), Integer.valueOf(i19));
        this.f291702m = i16;
        this.f291703n = i17;
        w63.x.f389385d.m(Integer.valueOf(((i16 * i17) * 3) / 2));
    }

    @Override // w63.m
    public void reset() {
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] reset", null);
        C();
    }

    @Override // w63.m
    public void s(String str) {
        this.f291710u = str;
    }

    @Override // w63.m
    public void setMirror(boolean z16) {
        this.I.f320726a.m(z16);
    }

    @Override // w63.m
    public void setMute(boolean z16) {
        this.G = z16;
    }

    @Override // w63.m
    public w63.l t() {
        return this.f291704o.f389237a;
    }

    @Override // w63.m
    public void u(w63.k kVar) {
        this.D = kVar;
    }

    @Override // w63.m
    public void v(boolean z16) {
        this.F = z16;
    }

    @Override // w63.m
    public void w(String str) {
        this.f291709t = str;
    }

    @Override // w63.m
    public int x() {
        return this.f291705p;
    }

    @Override // w63.m
    public int y(int i16, boolean z16, int i17) {
        a aVar;
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] start, cameraOrientation: %s, isLandscape: %s, degree: %s", Integer.valueOf(i16), Boolean.valueOf(z16), Integer.valueOf(i17));
        this.f291711v.d();
        int iA = 0;
        this.f291693d = 0;
        this.L = 0L;
        this.f291715z = true;
        this.f291712w.d();
        this.B = z16;
        this.C = i17;
        this.L = 0L;
        this.M = 0L;
        this.O = 0.0d;
        this.P = 0L;
        this.Q = 0L;
        this.R = 0L;
        this.O = 1000.0f / this.f291713x.f66755f;
        this.f291704o.a(w63.l.WaitStart);
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] start, checkDropFrameByPts: %s, perFrmaeDuration:%s", Boolean.valueOf(this.N), Double.valueOf(this.O));
        if (x8.K0(this.f291692c)) {
            m2.e("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] start error, mCurRecordPath is null!!", null);
            return -1;
        }
        try {
            this.f291691b = w6.r(this.f291692c);
            String strS = w6.s(this.f291692c);
            if (!strS.endsWith("/")) {
                strS = strS.concat("/");
            }
            this.f291708s = strS + hashCode() + "tempRotate.mp4";
            m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] tempRotateFilePath:" + this.f291708s, null);
        } catch (Exception e16) {
            m2.e("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] retrieve file name error: %s", e16.getMessage());
        }
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] mCurRecordPath: %s, tempRotateFilePath: %s", this.f291692c, this.f291708s);
        this.f291705p = i16;
        D();
        if (!this.f291714y) {
            B(i16);
            this.f291714y = true;
        }
        D();
        if (this.G || this.F || (aVar = this.f291697h) == null) {
            m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] start yuvRecorder with mute", null);
            this.f291704o.a(w63.l.Start);
        } else {
            iA = aVar.a(new n(this));
            m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] start aacRecorder ret: %s", Integer.valueOf(iA));
            if (iA != 0) {
                this.f291704o.a(w63.l.Error);
            } else {
                this.f291704o.a(w63.l.Initialized);
            }
        }
        return iA;
    }

    public final void z(VideoTransPara videoTransPara) {
        this.f291713x = videoTransPara;
        this.f291699j = videoTransPara.f66753d;
        this.f291700k = videoTransPara.f66754e;
        this.f291704o = new e1();
        m2.j("MicroMsg.MediaEditorIDKeyStat", "markMediaCodecCapture", null);
        um0.p.f374275b = -1L;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(985L, 13L, 1L);
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] create MediaCodecMP4MuxRecorder, targetWidth: %s, targetHeight: %s", Integer.valueOf(this.f291699j), Integer.valueOf(this.f291700k));
    }

    public s(VideoTransPara videoTransPara, pm0.c cVar, EGLContext eGLContext, int i16) {
        this.f291690a = new Object();
        this.f291692c = "";
        this.f291693d = 0;
        this.f291694e = 0.0f;
        this.f291695f = -1;
        this.f291696g = -1.0f;
        this.f291699j = 480;
        this.f291700k = 640;
        this.f291701l = 1600000;
        this.f291702m = 480;
        this.f291703n = 640;
        this.f291706q = null;
        this.f291707r = false;
        this.f291708s = null;
        this.f291709t = null;
        this.f291710u = null;
        this.f291711v = new v63.c("yuvRecorderWriteData");
        this.f291712w = new v63.c("frameCountCallback");
        this.f291714y = false;
        this.f291715z = false;
        this.A = "";
        this.B = false;
        this.C = 0;
        this.E = null;
        this.F = false;
        this.G = false;
        this.H = null;
        this.I = null;
        this.f291689J = null;
        this.K = -1;
        this.L = 0L;
        this.M = 0L;
        this.N = false;
        this.O = 0.0d;
        this.P = 0L;
        this.Q = 0L;
        this.R = 0L;
        this.S = false;
        new LinkedList();
        this.T = 0;
        this.U = 0;
        this.V = false;
        this.W = false;
        this.Y = new f(this);
        this.Z = new g(this);
        z(videoTransPara);
        this.f291689J = eGLContext;
        this.I = new om0.k(cVar);
        this.K = i16;
        m2.o("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] textureId : " + i16, new Object[0]);
    }
}
