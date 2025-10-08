package h71;

import java.util.Locale;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class s {

    /* renamed from: v */
    public static final AtomicInteger f259605v = new AtomicInteger(10000);

    /* renamed from: a */
    public Future f259606a;

    /* renamed from: d */
    public t f259609d;

    /* renamed from: i */
    public long f259614i;

    /* renamed from: j */
    public long f259615j;

    /* renamed from: l */
    public boolean f259617l;

    /* renamed from: m */
    public String f259618m;

    /* renamed from: n */
    public String f259619n;

    /* renamed from: o */
    public String f259620o;

    /* renamed from: p */
    public String f259621p;

    /* renamed from: q */
    public String f259622q;

    /* renamed from: t */
    public int f259625t;

    /* renamed from: b */
    public int f259607b = 0;

    /* renamed from: c */
    public int f259608c = 0;

    /* renamed from: e */
    public final Object f259610e = new Object();

    /* renamed from: g */
    public int f259612g = 0;

    /* renamed from: h */
    public int f259613h = -1;

    /* renamed from: k */
    public long f259616k = -1;

    /* renamed from: r */
    public String f259623r = "";

    /* renamed from: s */
    public b f259624s = b.f259553c;

    /* renamed from: f */
    public final int f259611f = f259605v.incrementAndGet();

    /* renamed from: u */
    public final long f259626u = System.currentTimeMillis();

    public final boolean a(int i16) {
        boolean z16;
        synchronized (this.f259610e) {
            z16 = this.f259608c == i16;
        }
        return z16;
    }

    public void b() {
        if (u(1, 2)) {
            t tVar = this.f259609d;
            if (tVar != null) {
                tVar.getClass();
            }
            if (e71.a.a().f219493b) {
                j71.g.p(3, f(), "cancel proceeding, seq=" + this.f259611f, null);
            }
        }
    }

    public void c() {
        if (u(2, 3)) {
            t tVar = this.f259609d;
            if (tVar != null) {
                ((u) tVar).f259627a.countDown();
            }
            if (e71.a.a().f219493b) {
                j71.g.p(3, f(), "cancel success, seq=" + this.f259611f, null);
            }
        }
    }

    public int d() {
        return this.f259612g;
    }

    public synchronized b e() {
        return this.f259624s;
    }

    public String f() {
        return this.f259623r + "VideoRequest";
    }

    public int g() {
        return this.f259613h;
    }

    public long h() {
        return this.f259615j;
    }

    public long i() {
        return this.f259614i;
    }

    public String j() {
        return this.f259622q;
    }

    public int k() {
        return this.f259611f;
    }

    public String l() {
        return this.f259620o;
    }

    public String m() {
        return this.f259618m;
    }

    public String n() {
        return this.f259619n;
    }

    public boolean o() {
        return a(2);
    }

    public boolean p() {
        String str = this.f259622q;
        return str != null && str.toLowerCase().equals("head");
    }

    public void q(int i16) {
        this.f259612g = i16;
    }

    public synchronized void r(int i16) {
    }

    public void s(int i16) {
        int i17 = this.f259607b;
        if ((i17 & i16) == 0) {
            this.f259607b = i17 + i16;
        }
    }

    public boolean t() {
        return a(1);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(super.toString());
        sb6.append("{seq=");
        sb6.append(this.f259611f);
        sb6.append(",priority=");
        sb6.append(this.f259613h);
        sb6.append(",range=[");
        sb6.append(this.f259614i);
        sb6.append(",");
        sb6.append(this.f259615j);
        sb6.append("],uuid=");
        sb6.append(this.f259618m);
        sb6.append(",contentType=");
        sb6.append(this.f259621p);
        sb6.append(",cancelState=");
        sb6.append(this.f259608c);
        sb6.append(",sourceUrl=");
        sb6.append(this.f259620o);
        sb6.append(",videoKey=");
        sb6.append(this.f259619n);
        sb6.append(",task=");
        Future future = this.f259606a;
        sb6.append(future == null ? "null" : future.toString());
        sb6.append("}");
        return sb6.toString();
    }

    public final boolean u(int i16, int i17) {
        synchronized (this.f259610e) {
            if (this.f259608c == i16) {
                this.f259608c = i17;
                return true;
            }
            j71.g.p(5, f(), String.format(Locale.US, "transState error, current %d, condition %d, newState %d", Integer.valueOf(this.f259608c), Integer.valueOf(i16), Integer.valueOf(i17)), null);
            return false;
        }
    }

    public synchronized void v(long j16, b bVar) {
        this.f259616k = j16;
        this.f259624s = bVar;
        if (bVar.equals(b.f259555e)) {
            this.f259612g |= 8;
        }
    }

    public synchronized void w(int i16) {
        this.f259625t += i16;
    }
}
