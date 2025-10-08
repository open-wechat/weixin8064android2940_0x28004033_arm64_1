package kn0;

import android.graphics.Point;
import android.os.HandlerThread;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import rd5.t0;
import w63.e1;
import w63.y0;

/* loaded from: classes13.dex */
public class o0 implements b {
    public final VideoTransPara B;
    public boolean C;
    public w63.k I;
    public final boolean N;

    /* renamed from: a */
    public a f291660a;

    /* renamed from: b */
    public y0 f291661b;

    /* renamed from: c */
    public final e1 f291662c;

    /* renamed from: e */
    public w63.n f291664e;

    /* renamed from: f */
    public String f291665f;

    /* renamed from: l */
    public final int f291671l;

    /* renamed from: m */
    public final int f291672m;

    /* renamed from: n */
    public final int f291673n;

    /* renamed from: d */
    public n0 f291663d = null;

    /* renamed from: g */
    public String f291666g = "";

    /* renamed from: h */
    public int f291667h = 0;

    /* renamed from: i */
    public float f291668i = 0.0f;

    /* renamed from: j */
    public int f291669j = -1;

    /* renamed from: k */
    public float f291670k = -1.0f;

    /* renamed from: o */
    public int f291674o = 480;

    /* renamed from: p */
    public int f291675p = 640;

    /* renamed from: q */
    public int f291676q = 0;

    /* renamed from: r */
    public String f291677r = null;

    /* renamed from: s */
    public HandlerThread f291678s = null;

    /* renamed from: t */
    public q3 f291679t = null;

    /* renamed from: u */
    public int f291680u = -1;

    /* renamed from: v */
    public int f291681v = -1;

    /* renamed from: w */
    public boolean f291682w = false;

    /* renamed from: x */
    public boolean f291683x = false;

    /* renamed from: y */
    public String f291684y = null;

    /* renamed from: z */
    public String f291685z = null;
    public boolean A = false;
    public com.tencent.mm.plugin.sight.base.h D = null;
    public boolean E = false;
    public String F = "";
    public boolean G = false;
    public int H = 0;

    /* renamed from: J */
    public boolean f291659J = false;
    public long K = 0;
    public long L = 0;
    public boolean M = false;
    public final v63.o O = new d0(this);

    public o0(VideoTransPara videoTransPara) {
        boolean zNa;
        this.f291671l = 480;
        this.f291672m = 640;
        this.f291673n = 1600000;
        this.C = false;
        this.N = false;
        this.B = videoTransPara;
        int i16 = videoTransPara.f66753d;
        this.f291671l = i16;
        int i17 = videoTransPara.f66754e;
        this.f291672m = i17;
        int i18 = videoTransPara.f66756g;
        this.f291673n = i18;
        this.f291662c = new e1();
        this.C = false;
        if (videoTransPara.K == 1) {
            m2.j("MicroMsg.WechatSight.PacketMuxerController", "x264YUVMP4MuxRecorderUseFFMpeg hevc", null);
            zNa = true;
        } else {
            zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_face_use_ffmpeg_muxer, false);
            m2.j("MicroMsg.WechatSight.PacketMuxerController", "x264YUVMP4MuxRecorderUseFFMpeg:%s", Boolean.valueOf(zNa));
        }
        this.N = zNa;
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "create X264YUVMP4MuxRecorder, targetWidth: %s, targetHeight: %s, targetRate: %s, enableHevc:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(videoTransPara.K));
        m2.j("MicroMsg.MediaEditorIDKeyStat", "markX264Capture", null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.B(985L, 30L, 1L);
        if (videoTransPara.K == 1) {
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markCaptureUseSwHevc", null);
            g0Var.idkeyStat(985L, 182L, 1L, false);
        }
    }

    public final void A() {
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "ashutest::pcm ready", null);
        n0 n0Var = this.f291663d;
        if (n0Var != null && !n0Var.f291654o) {
            m2.e("MicroMsg.X264YUVMP4MuxRecorder", "ashutest::OnPcmReady, last encode thread[%s] status error!!! MUST NOT BE HERE", n0Var);
            synchronized (this.f291663d.f291655p) {
                C(this.f291663d.f291647e);
            }
        }
        e1 e1Var = this.f291662c;
        if (e1Var.f389237a != w63.l.Initialized) {
            m2.s("MicroMsg.X264YUVMP4MuxRecorder", "ashutest::not MediaStatus.Initialized, maybe canceled by user", null);
            return;
        }
        e1Var.a(w63.l.Start);
        n0 n0Var2 = new n0(this);
        this.f291663d = n0Var2;
        n0Var2.f291647e = this.D.f152663a;
        ((t0) t0.f344539d).g(this.f291663d);
    }

    public final void B() {
        int i16;
        y0 y0Var = this.f291661b;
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
        Object[] objArr = new Object[3];
        boolean z16 = false;
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Boolean.valueOf(this.f291663d == null);
        n0 n0Var = this.f291663d;
        if (n0Var != null && n0Var.f291653n) {
            z16 = true;
        }
        objArr[2] = Boolean.valueOf(z16);
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "ashutest::clear bufID %d, encodeRunnable null ? %B, markCancel %B", objArr);
        if (i16 >= 0 && !C(i16)) {
            SightVideoJNI.releaseRecorderBufferRefLock("clear");
            SightVideoJNI.releaseBigSightDataBufferLock(i16);
        }
        a aVar = this.f291660a;
        if (aVar != null) {
            aVar.f(null);
        }
        HandlerThread handlerThread = this.f291678s;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    public final boolean C(int i16) {
        n0 n0Var = this.f291663d;
        if (n0Var == null || n0Var.f291654o) {
            return false;
        }
        if (!n0Var.f291651i) {
            n0Var.f291656q = null;
            n0Var.f291653n = true;
            n0Var.f291652m = true;
            n0Var.b();
        }
        synchronized (this.f291663d.f291655p) {
            SightVideoJNI.releaseBigSightDataBufferLock(i16);
            int i17 = this.f291663d.f291647e;
            if (i17 != i16) {
                SightVideoJNI.releaseBigSightDataBufferLock(i17);
            }
        }
        return true;
    }

    @Override // w63.m
    public String a() {
        return this.f291665f;
    }

    @Override // w63.m
    public String b() {
        return this.f291684y;
    }

    @Override // w63.m
    public float c() {
        return this.f291668i;
    }

    @Override // w63.m
    public void cancel() {
        m2.o("MicroMsg.X264YUVMP4MuxRecorder", "cancel", new Object[0]);
        w63.l lVar = w63.l.WaitStop;
        e1 e1Var = this.f291662c;
        e1Var.a(lVar);
        q3 q3Var = this.f291679t;
        if (q3Var != null) {
            q3Var.removeMessages(1);
        }
        clear();
        e1Var.a(w63.l.Stop);
    }

    @Override // w63.m
    public void clear() {
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "clear, hasWriteCameraData:%s", Boolean.valueOf(this.E));
        if (this.E) {
            ((t0) t0.f344539d).g(new e0(this));
        } else {
            B();
        }
        this.K = 0L;
        this.L = 0L;
    }

    @Override // w63.m
    public int d() {
        return Math.round(this.f291667h / 1000.0f);
    }

    @Override // w63.m
    public void e(float f16) {
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "overrideFps: %s", Float.valueOf(f16));
        this.f291670k = f16;
    }

    @Override // w63.m
    public void f(String str) {
        this.f291666g = str;
    }

    @Override // w63.m
    public void g(Runnable runnable) {
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(this.f291663d == null);
        n0 n0Var = this.f291663d;
        objArr[1] = Boolean.valueOf(n0Var != null && n0Var.f291651i);
        n0 n0Var2 = this.f291663d;
        objArr[2] = Boolean.valueOf(n0Var2 != null && n0Var2.f291652m);
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "stop, encodeThread null ? %B, has trigger finish ? %B, has finish callback ? %B", objArr);
        n0 n0Var3 = this.f291663d;
        if (n0Var3 == null || !n0Var3.f291651i) {
            m2.j("MicroMsg.X264YUVMP4MuxRecorder", "stopOnCameraDataThread: %s, writeCameraDataHandler: %s", Boolean.FALSE, this.f291679t);
            ((t0) t0.f344539d).g(new f0(this, runnable));
        } else {
            synchronized (n0Var3.f291655p) {
                reset();
                x3.h(runnable);
            }
        }
    }

    @Override // w63.m
    public String getFilePath() {
        return this.f291666g;
    }

    @Override // w63.m
    public v63.o getFrameDataCallback() {
        return this.O;
    }

    @Override // w63.m
    public String getMd5() {
        String str = this.F;
        boolean z16 = x8.f182599a;
        return str == null ? "" : str;
    }

    @Override // w63.m
    public boolean h() {
        return this.G;
    }

    @Override // w63.m
    public void i(int i16) {
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "overrideDurationMs: %s", Integer.valueOf(i16));
        this.f291669j = i16;
    }

    @Override // w63.m
    public boolean j() {
        return this.E;
    }

    @Override // w63.m
    public boolean k(int i16) {
        if (this.C) {
            return true;
        }
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "preInit, cameraOrientation: %s", Integer.valueOf(i16));
        boolean z16 = z(i16);
        this.C = true;
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "initImpl result: %s", Boolean.valueOf(z16));
        return z16;
    }

    @Override // w63.m
    public void l(int i16, int i17, int i18) {
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "resume, cameraOrientation: %s, lastPauseTimeMs:%s", Integer.valueOf(i16), Long.valueOf(this.L));
        e1 e1Var = this.f291662c;
        if (e1Var == null || e1Var.f389237a != w63.l.Pause) {
            return;
        }
        y0 y0Var = this.f291661b;
        if (y0Var != null) {
            m2.j("MicroMsg.MMSightX264YUVRecorder", "resume, newRotate: %s, frameWidth: %s, frameHeight: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
            y0Var.f389397i = i16;
        }
        e1Var.a(w63.l.Start);
        if (this.L > 0) {
            this.K += System.currentTimeMillis() - this.L;
        }
    }

    @Override // w63.m
    public Point m() {
        return new Point(this.f291674o, this.f291675p);
    }

    @Override // w63.m
    public long n() {
        return this.f291661b.a();
    }

    @Override // kn0.b
    public void o() {
    }

    @Override // w63.m
    public wk.c p() {
        a aVar = this.f291660a;
        if (aVar != null) {
            return aVar.I;
        }
        return null;
    }

    @Override // w63.m
    public void pause() {
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "pause", null);
        e1 e1Var = this.f291662c;
        if (e1Var == null || e1Var.f389237a != w63.l.Start) {
            return;
        }
        e1Var.a(w63.l.Pause);
        this.L = System.currentTimeMillis();
    }

    @Override // w63.m
    public String q() {
        return this.f291685z;
    }

    @Override // w63.m
    public void r(int i16, int i17, int i18, int i19) {
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "setSize, width: %s, height: %s, targetWidth: %s, targetHeight: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
        this.f291674o = i16;
        this.f291675p = i17;
        w63.x.f389385d.m(Integer.valueOf(((i16 * i17) * 3) / 2));
    }

    @Override // w63.m
    public void reset() {
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "reset", null);
        this.f291662c.f389237a = w63.l.Stop;
        q3 q3Var = this.f291679t;
        if (q3Var != null) {
            q3Var.removeMessages(1);
        }
        a aVar = this.f291660a;
        if (aVar != null) {
            aVar.clear();
        }
        y0 y0Var = this.f291661b;
        if (y0Var != null) {
            SightVideoJNI.releaseBigSightDataBufferLock(y0Var.f389389a);
            y0Var.f389389a = -1;
            synchronized (y0.class) {
                y0Var.f389390b = 0;
            }
            y0Var.f389391c = 0L;
        }
        clear();
        this.E = false;
    }

    @Override // w63.m
    public void s(String str) {
        this.f291685z = str;
    }

    @Override // w63.m
    public void setMirror(boolean z16) {
        this.f291683x = z16;
        y0 y0Var = this.f291661b;
        if (y0Var != null) {
            y0Var.f389395g = z16;
        }
    }

    @Override // w63.m
    public void setMute(boolean z16) {
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "setMute:%s", Boolean.valueOf(z16));
        this.M = z16;
    }

    @Override // w63.m
    public w63.l t() {
        return this.f291662c.f389237a;
    }

    @Override // w63.m
    public void u(w63.k kVar) {
        this.I = kVar;
    }

    @Override // w63.m
    public void v(boolean z16) {
        this.f291659J = z16;
    }

    @Override // w63.m
    public void w(String str) {
        this.f291684y = str;
    }

    @Override // w63.m
    public int x() {
        return this.f291676q;
    }

    @Override // w63.m
    public int y(int i16, boolean z16, int i17) {
        a aVar;
        e1 e1Var = this.f291662c;
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "request start, last status %s, cameraOrientation: %s, isLandscape: %s, degree: %s, bufId:%S", e1Var.f389237a, Integer.valueOf(i16), Boolean.valueOf(z16), Integer.valueOf(i17), this.D);
        this.G = z16;
        this.K = 0L;
        this.L = 0L;
        this.f291667h = 0;
        this.H = i17;
        e1Var.a(w63.l.WaitStart);
        Object[] objArr = new Object[3];
        objArr[0] = this.f291666g;
        objArr[1] = Boolean.valueOf(this.f291663d == null);
        n0 n0Var = this.f291663d;
        objArr[2] = Boolean.valueOf(n0Var == null || n0Var.f291654o);
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "initialize: filePath[%s], encodeThread null[%B], encodeThreadFinish[%B]", objArr);
        n0 n0Var2 = this.f291663d;
        if (n0Var2 != null && !n0Var2.f291654o) {
            m2.s("MicroMsg.X264YUVMP4MuxRecorder", "ERROR, status, wait last encode thread finish!!! MUST NOT BE HERE", null);
            return -1;
        }
        if (x8.K0(this.f291666g)) {
            m2.e("MicroMsg.X264YUVMP4MuxRecorder", "start error, mCurRecordPath is null!!", null);
            return -1;
        }
        this.f291665f = w6.r(this.f291666g);
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "mCurRecordPath: %s", this.f291666g);
        this.f291676q = i16;
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "start, cameraOrientation: %s, mute:%s", Integer.valueOf(i16), Boolean.valueOf(this.M));
        if (!this.C) {
            z(i16);
            this.C = true;
        }
        y0 y0Var = this.f291661b;
        if (0 == y0Var.f389391c) {
            y0Var.f389391c = System.currentTimeMillis();
        }
        int iA = (this.f291659J || (aVar = this.f291660a) == null) ? 0 : aVar.a(new h0(this));
        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "start aac recorder ret: %d", Integer.valueOf(iA));
        int i18 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("BigSightWriteCameraData", 5);
        this.f291678s = handlerThreadA;
        handlerThreadA.start();
        this.f291679t = new i0(this, this.f291678s.getLooper());
        this.E = false;
        if (iA != 0) {
            e1Var.a(w63.l.Error);
        } else {
            e1Var.a(w63.l.Initialized);
        }
        if (this.f291659J || this.M) {
            A();
        }
        return iA;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x002c A[PHI: r1
  0x002c: PHI (r1v6 int) = (r1v4 int), (r1v27 int), (r1v27 int) binds: [B:65:0x0038, B:56:0x0028, B:57:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean z(int r27) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kn0.o0.z(int):boolean");
    }
}
