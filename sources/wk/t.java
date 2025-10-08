package wk;

import android.media.MediaRecorder;
import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import rg0.j1;

/* loaded from: classes13.dex */
public class t implements b {

    /* renamed from: x */
    public static final Object f392644x = new Object();

    /* renamed from: y */
    public static final Object f392645y = new Object();

    /* renamed from: e */
    public a f392650e;

    /* renamed from: k */
    public volatile boolean f392656k;

    /* renamed from: o */
    public MediaRecorder f392660o;

    /* renamed from: q */
    public final sn.c f392662q;

    /* renamed from: r */
    public s f392663r;

    /* renamed from: s */
    public long f392664s;

    /* renamed from: a */
    public int f392646a = 0;

    /* renamed from: b */
    public String f392647b = null;

    /* renamed from: c */
    public final Object f392648c = new Object();

    /* renamed from: d */
    public bl.f f392649d = null;

    /* renamed from: f */
    public uv0.f f392651f = null;

    /* renamed from: g */
    public uv0.g f392652g = null;

    /* renamed from: h */
    public long f392653h = 0;

    /* renamed from: i */
    public long f392654i = 0;

    /* renamed from: j */
    public int f392655j = 0;

    /* renamed from: l */
    public int f392657l = 8000;

    /* renamed from: m */
    public int f392658m = 16000;

    /* renamed from: n */
    public boolean f392659n = false;

    /* renamed from: p */
    public w f392661p = null;

    /* renamed from: t */
    public final r f392665t = new r(this, 1500);

    /* renamed from: u */
    public final eo.j f392666u = new eo.j();

    /* renamed from: v */
    public final v f392667v = new n(this);

    /* renamed from: w */
    public boolean f392668w = false;

    public t(sn.c cVar) {
        this.f392656k = false;
        this.f392664s = -1L;
        m2.j("MicroMsg.MMAudioRecorder", "MMAudioRecorder recMode: " + cVar, null);
        this.f392662q = cVar;
        boolean z16 = w0.f392700b;
        sn.c cVar2 = sn.c.AMR;
        if (!z16) {
            m2.j("MicroMsg.MMAudioRecorder", "can't use silk encode, force to use amr mode now", null);
            this.f392662q = cVar2;
        }
        if (this.f392662q == cVar2) {
            this.f392660o = new fo.e();
        } else {
            b();
        }
        this.f392664s = -1L;
        this.f392656k = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a() {
        /*
            r6 = this;
            sn.c r0 = sn.c.AMR
            r1 = 0
            sn.c r2 = r6.f392662q
            if (r2 != r0) goto L11
            android.media.MediaRecorder r0 = r6.f392660o
            if (r0 != 0) goto Lc
            return r1
        Lc:
            int r0 = r0.getMaxAmplitude()
            return r0
        L11:
            wk.s r0 = r6.f392663r
            wk.s r2 = wk.s.RECORDING
            if (r0 != r2) goto L4a
            int r0 = r6.f392646a
            long r2 = r6.f392664s
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 <= 0) goto L2e
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r4 = r4 - r2
            r2 = 500(0x1f4, double:2.47E-321)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 <= 0) goto L47
        L2e:
            int r2 = r6.f392646a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "MicroMsg.MMAudioRecorder"
            java.lang.String r4 = "mCurAmplitude:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r2 = android.os.SystemClock.elapsedRealtime()
            r6.f392664s = r2
        L47:
            r6.f392646a = r1
            return r0
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: wk.t.a():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wk.t.b():void");
    }

    public void c() throws IllegalStateException, IOException {
        if (this.f392662q == sn.c.AMR) {
            MediaRecorder mediaRecorder = this.f392660o;
            if (mediaRecorder != null) {
                mediaRecorder.prepare();
                return;
            }
            return;
        }
        if (this.f392663r == s.INITIALIZING && this.f392647b != null) {
            this.f392663r = s.READY;
        } else {
            this.f392663r = s.ERROR;
            d();
        }
    }

    public void d() throws IllegalStateException {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m2.j("MicroMsg.MMAudioRecorder", "release curState:%s, pcmRecorder:%s", this.f392663r, this.f392661p);
        if (this.f392662q == sn.c.AMR) {
            MediaRecorder mediaRecorder = this.f392660o;
            if (mediaRecorder != null) {
                mediaRecorder.release();
                return;
            }
            return;
        }
        if (this.f392663r == s.RECORDING) {
            h();
        }
        synchronized (f392645y) {
            this.f392656k = false;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new j(this));
        m2.j("MicroMsg.MMAudioRecorder", "release finished cost:%s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    public void e(a aVar) {
        if (this.f392662q != sn.c.AMR) {
            if (this.f392663r == s.INITIALIZING) {
                this.f392650e = aVar;
                return;
            } else {
                m2.e("MicroMsg.MMAudioRecorder", "setOnErrorListener on wrong state", null);
                return;
            }
        }
        MediaRecorder mediaRecorder = this.f392660o;
        if (mediaRecorder == null) {
            return;
        }
        this.f392650e = aVar;
        mediaRecorder.setOnErrorListener(new i(this));
    }

    public void f(String str) throws IllegalStateException {
        if (this.f392662q == sn.c.AMR) {
            MediaRecorder mediaRecorder = this.f392660o;
            if (mediaRecorder == null) {
                return;
            }
            mediaRecorder.setOutputFile(str);
            this.f392647b = str;
            return;
        }
        if (this.f392663r != s.INITIALIZING) {
            m2.e("MicroMsg.MMAudioRecorder", "set output path on wrong state", null);
            this.f392663r = s.ERROR;
            return;
        }
        this.f392647b = str;
        w wVar = this.f392661p;
        if (wVar != null) {
            wVar.F = str;
        }
    }

    public void g() throws IllegalStateException {
        if (this.f392662q == sn.c.AMR) {
            MediaRecorder mediaRecorder = this.f392660o;
            if (mediaRecorder != null) {
                mediaRecorder.start();
                return;
            }
            return;
        }
        m2.j("MicroMsg.MMAudioRecorder", "Start record now state: " + this.f392663r + " recMode: " + this.f392662q, null);
        if (this.f392663r == s.READY) {
            this.f392654i = System.currentTimeMillis();
            this.f392655j = 0;
            this.f392663r = s.RECORDING;
            if (AccUtil.INSTANCE.isAccessibilityEnabled()) {
                this.f392665t.c(0L, 300L);
            }
            synchronized (f392644x) {
                this.f392661p.k();
            }
        } else {
            j1.i();
            j1.u().f345454a.f(27, 1);
            m2.e("MicroMsg.MMAudioRecorder", "start() called on illegal state", null);
            this.f392663r = s.ERROR;
        }
        this.f392656k = false;
    }

    public boolean h() throws IllegalStateException {
        boolean z16;
        if (this.f392662q == sn.c.AMR) {
            m2.j("MicroMsg.MMAudioRecorder", "stop sysMediaRecorder: %s", this.f392660o);
            MediaRecorder mediaRecorder = this.f392660o;
            if (mediaRecorder != null) {
                mediaRecorder.stop();
                this.f392660o.release();
                this.f392660o = null;
            }
            return true;
        }
        eo.j jVar = new eo.j();
        m2.j("MicroMsg.MMAudioRecorder", "stop now state: " + this.f392663r, null);
        if (this.f392663r == s.INITIALIZING) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(357L, 53L, 1L, true);
            if (!this.f392668w) {
                g0Var.idkeyStat(357L, 54L, 1L, true);
            }
            this.f392668w = true;
        }
        if (this.f392663r != s.RECORDING) {
            m2.e("MicroMsg.MMAudioRecorder", "stop() called on illegal state", null);
            this.f392663r = s.ERROR;
            return true;
        }
        synchronized (f392644x) {
            if (this.f392661p != null) {
                this.f392656k = true;
            } else {
                this.f392656k = false;
            }
        }
        long jA = jVar.a();
        this.f392663r = s.STOPPED;
        long jA2 = jVar.a();
        synchronized (f392645y) {
            z16 = this.f392656k;
        }
        if (z16) {
            ((rd5.t0) rd5.t0.f344539d).g(new o(this));
        }
        synchronized (this.f392648c) {
            bl.f fVar = this.f392649d;
            if (fVar != null) {
                fVar.d();
            }
            uv0.f fVar2 = this.f392651f;
            if (fVar2 != null) {
                fVar2.getClass();
                m2.j("MicroMsg.SpeexEncoderWorker", "stop ", null);
                new q3(Looper.getMainLooper()).post(new uv0.e(fVar2));
            }
        }
        long j16 = this.f392654i;
        boolean z17 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        m2.j("MicroMsg.MMAudioRecorder", "toNow " + jCurrentTimeMillis + " startTickCnt: " + this.f392654i + " pcmDataReadedCnt: " + this.f392655j, null);
        if (jCurrentTimeMillis > 2000 && this.f392655j == 0) {
            j1.i();
            j1.u().f345454a.f(27, 1);
            m2.j("MicroMsg.MMAudioRecorder", "16k not suppourt", null);
        }
        m2.j("MicroMsg.MMAudioRecorder", "Wait Stop Time Media:" + jA + " Read:" + jA2 + " Thr:" + jVar.a(), null);
        return false;
    }
}
