package h63;

import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class n {

    /* renamed from: a */
    public final q3 f259385a;

    /* renamed from: b */
    public final q3 f259386b;

    /* renamed from: c */
    public final q3 f259387c;

    /* renamed from: d */
    public final q3 f259388d;

    /* renamed from: e */
    public final boolean f259389e;

    /* renamed from: f */
    public long f259390f;

    /* renamed from: g */
    public long f259391g;

    /* renamed from: h */
    public long f259392h;

    /* renamed from: i */
    public final g f259393i;

    /* renamed from: j */
    public int f259394j;

    /* renamed from: l */
    public final o f259396l;

    /* renamed from: n */
    public a f259398n;

    /* renamed from: p */
    public final n3 f259400p;

    /* renamed from: q */
    public final n3 f259401q;

    /* renamed from: r */
    public final n3 f259402r;

    /* renamed from: k */
    public boolean f259395k = false;

    /* renamed from: m */
    public boolean f259397m = false;

    /* renamed from: o */
    public int f259399o = -1;

    public n(q3 q3Var, ee5.b bVar, Looper looper, Looper looper2, boolean z16, int i16) {
        k kVar = new k(this);
        this.f259400p = kVar;
        l lVar = new l(this);
        this.f259401q = lVar;
        m mVar = new m(this);
        this.f259402r = mVar;
        this.f259385a = q3Var;
        this.f259389e = z16;
        g gVar = new g(z16, i16);
        this.f259393i = gVar;
        q3 q3Var2 = new q3(bVar, kVar);
        this.f259388d = q3Var2;
        q3Var2.setLogging(false);
        this.f259396l = new o(gVar, q3Var);
        this.f259386b = new q3(looper, lVar);
        if (looper2 != null) {
            this.f259398n = new a(gVar, q3Var);
            q3 q3Var3 = new q3(looper2, mVar);
            this.f259387c = q3Var3;
            q3Var3.setLogging(false);
        }
    }

    public String a() {
        return this.f259393i.c() + "_" + Process.myTid();
    }

    public final void b(q3 q3Var, long j16, long j17) {
        if (d.a(this.f259394j)) {
            m2.s("MicroMsg.VideoPlayerImpl", "isEnd state=%s", Integer.valueOf(this.f259394j));
            return;
        }
        if (q3Var.isQuit()) {
            m2.s("MicroMsg.VideoPlayerImpl", "handler has quit", null);
            return;
        }
        q3Var.removeMessages(2);
        long jElapsedRealtime = (j16 + j17) - SystemClock.elapsedRealtime();
        if (jElapsedRealtime <= 0) {
            q3Var.sendEmptyMessage(2);
        } else {
            q3Var.sendEmptyMessageDelayed(2, jElapsedRealtime);
        }
    }

    public final void c() {
        m2.j("MicroMsg.VideoPlayerImpl", "%s seek done", a());
        this.f259396l.t(5);
        a aVar = this.f259398n;
        g gVar = this.f259393i;
        if (aVar != null) {
            aVar.f();
            gVar.f259338f = this.f259398n.s((int) gVar.f259335c);
            this.f259398n.t(5);
        }
        e(7);
        d(4);
        this.f259385a.obtainMessage(3, 0, 0).sendToTarget();
        gVar.f259337e = gVar.f259335c * 1000;
        gVar.f259335c = -1L;
    }

    public void d(int i16) {
        m2.j("MicroMsg.VideoPlayerImpl", "%s set state old %d new %d", a(), Integer.valueOf(this.f259394j), Integer.valueOf(i16));
        this.f259394j = i16;
        this.f259393i.f259339g = 0L;
    }

    public final void e(int i16) {
        String strA = a();
        Integer numValueOf = Integer.valueOf(i16);
        g gVar = this.f259393i;
        m2.j("MicroMsg.VideoPlayerImpl", "%s update positions state %d timeline[%d %d %d]", strA, numValueOf, Long.valueOf(gVar.f259333a), Long.valueOf(gVar.f259334b), Long.valueOf(gVar.f259336d));
        if (i16 == 3) {
            long j16 = gVar.f259334b;
            if (j16 > 0) {
                gVar.f259336d += j16 - gVar.f259333a;
                gVar.f259334b = 0L;
            }
            gVar.f259333a = SystemClock.elapsedRealtime();
        } else if (i16 != 4) {
            if (i16 == 5) {
                gVar.f259336d = gVar.f259335c;
                gVar.f259333a = SystemClock.elapsedRealtime();
                gVar.f259334b = 0L;
                gVar.f259338f = 0L;
                gVar.f259337e = 0L;
            } else if (i16 == 6) {
                gVar.f259336d = gVar.f259335c;
                gVar.f259334b = 0L;
                gVar.f259333a = 0L;
                gVar.f259338f = 0L;
                gVar.f259337e = 0L;
            } else if (i16 == 7) {
                gVar.f259336d = gVar.f259335c;
                gVar.f259334b = 0L;
                gVar.f259333a = 0L;
            }
        } else if (gVar.f259333a <= 0) {
            gVar.f259334b = 0L;
        } else {
            gVar.f259334b = SystemClock.elapsedRealtime();
        }
        this.f259391g = gVar.f259333a;
        this.f259392h = gVar.f259336d;
        m2.j("MicroMsg.VideoPlayerImpl", "%s update positions end state[%d] ms[%d, %d]", a(), Integer.valueOf(i16), Long.valueOf(this.f259391g), Long.valueOf(this.f259392h));
    }
}
