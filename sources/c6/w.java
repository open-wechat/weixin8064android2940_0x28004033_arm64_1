package c6;

import t5.q0;

/* loaded from: classes11.dex */
public final class w {

    /* renamed from: s, reason: collision with root package name */
    public static final String f19741s = t5.a0.e("WorkSpec");

    /* renamed from: a, reason: collision with root package name */
    public String f19742a;

    /* renamed from: b, reason: collision with root package name */
    public q0 f19743b;

    /* renamed from: c, reason: collision with root package name */
    public String f19744c;

    /* renamed from: d, reason: collision with root package name */
    public String f19745d;

    /* renamed from: e, reason: collision with root package name */
    public t5.m f19746e;

    /* renamed from: f, reason: collision with root package name */
    public t5.m f19747f;

    /* renamed from: g, reason: collision with root package name */
    public long f19748g;

    /* renamed from: h, reason: collision with root package name */
    public long f19749h;

    /* renamed from: i, reason: collision with root package name */
    public long f19750i;

    /* renamed from: j, reason: collision with root package name */
    public t5.f f19751j;

    /* renamed from: k, reason: collision with root package name */
    public int f19752k;

    /* renamed from: l, reason: collision with root package name */
    public t5.a f19753l;

    /* renamed from: m, reason: collision with root package name */
    public long f19754m;

    /* renamed from: n, reason: collision with root package name */
    public long f19755n;

    /* renamed from: o, reason: collision with root package name */
    public long f19756o;

    /* renamed from: p, reason: collision with root package name */
    public long f19757p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f19758q;

    /* renamed from: r, reason: collision with root package name */
    public t5.k0 f19759r;

    public w(String str, String str2) {
        this.f19743b = q0.ENQUEUED;
        t5.m mVar = t5.m.f361500b;
        this.f19746e = mVar;
        this.f19747f = mVar;
        this.f19751j = t5.f.f361474i;
        this.f19753l = t5.a.EXPONENTIAL;
        this.f19754m = 30000L;
        this.f19757p = -1L;
        this.f19759r = t5.k0.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f19742a = str;
        this.f19744c = str2;
    }

    public long a() {
        if (this.f19743b == q0.ENQUEUED && this.f19752k > 0) {
            return this.f19755n + Math.min(18000000L, this.f19753l == t5.a.LINEAR ? this.f19754m * this.f19752k : (long) Math.scalb(this.f19754m, this.f19752k - 1));
        }
        if (!c()) {
            long jCurrentTimeMillis = this.f19755n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.f19748g;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j16 = this.f19755n;
        if (j16 == 0) {
            j16 = this.f19748g + jCurrentTimeMillis2;
        }
        long j17 = this.f19750i;
        long j18 = this.f19749h;
        if (j17 != j18) {
            return j16 + j18 + (j16 == 0 ? j17 * (-1) : 0L);
        }
        return j16 + (j16 != 0 ? j18 : 0L);
    }

    public boolean b() {
        return !t5.f.f361474i.equals(this.f19751j);
    }

    public boolean c() {
        return this.f19749h != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w.class != obj.getClass()) {
            return false;
        }
        w wVar = (w) obj;
        if (this.f19748g != wVar.f19748g || this.f19749h != wVar.f19749h || this.f19750i != wVar.f19750i || this.f19752k != wVar.f19752k || this.f19754m != wVar.f19754m || this.f19755n != wVar.f19755n || this.f19756o != wVar.f19756o || this.f19757p != wVar.f19757p || this.f19758q != wVar.f19758q || !this.f19742a.equals(wVar.f19742a) || this.f19743b != wVar.f19743b || !this.f19744c.equals(wVar.f19744c)) {
            return false;
        }
        String str = this.f19745d;
        if (str == null ? wVar.f19745d == null : str.equals(wVar.f19745d)) {
            return this.f19746e.equals(wVar.f19746e) && this.f19747f.equals(wVar.f19747f) && this.f19751j.equals(wVar.f19751j) && this.f19753l == wVar.f19753l && this.f19759r == wVar.f19759r;
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((this.f19742a.hashCode() * 31) + this.f19743b.hashCode()) * 31) + this.f19744c.hashCode()) * 31;
        String str = this.f19745d;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f19746e.hashCode()) * 31) + this.f19747f.hashCode()) * 31;
        long j16 = this.f19748g;
        int i16 = (iHashCode2 + ((int) (j16 ^ (j16 >>> 32)))) * 31;
        long j17 = this.f19749h;
        int i17 = (i16 + ((int) (j17 ^ (j17 >>> 32)))) * 31;
        long j18 = this.f19750i;
        int iHashCode3 = (((((((i17 + ((int) (j18 ^ (j18 >>> 32)))) * 31) + this.f19751j.hashCode()) * 31) + this.f19752k) * 31) + this.f19753l.hashCode()) * 31;
        long j19 = this.f19754m;
        int i18 = (iHashCode3 + ((int) (j19 ^ (j19 >>> 32)))) * 31;
        long j26 = this.f19755n;
        int i19 = (i18 + ((int) (j26 ^ (j26 >>> 32)))) * 31;
        long j27 = this.f19756o;
        int i26 = (i19 + ((int) (j27 ^ (j27 >>> 32)))) * 31;
        long j28 = this.f19757p;
        return ((((i26 + ((int) (j28 ^ (j28 >>> 32)))) * 31) + (this.f19758q ? 1 : 0)) * 31) + this.f19759r.hashCode();
    }

    public String toString() {
        return "{WorkSpec: " + this.f19742a + "}";
    }

    public w(w wVar) {
        this.f19743b = q0.ENQUEUED;
        t5.m mVar = t5.m.f361500b;
        this.f19746e = mVar;
        this.f19747f = mVar;
        this.f19751j = t5.f.f361474i;
        this.f19753l = t5.a.EXPONENTIAL;
        this.f19754m = 30000L;
        this.f19757p = -1L;
        this.f19759r = t5.k0.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f19742a = wVar.f19742a;
        this.f19744c = wVar.f19744c;
        this.f19743b = wVar.f19743b;
        this.f19745d = wVar.f19745d;
        this.f19746e = new t5.m(wVar.f19746e);
        this.f19747f = new t5.m(wVar.f19747f);
        this.f19748g = wVar.f19748g;
        this.f19749h = wVar.f19749h;
        this.f19750i = wVar.f19750i;
        this.f19751j = new t5.f(wVar.f19751j);
        this.f19752k = wVar.f19752k;
        this.f19753l = wVar.f19753l;
        this.f19754m = wVar.f19754m;
        this.f19755n = wVar.f19755n;
        this.f19756o = wVar.f19756o;
        this.f19757p = wVar.f19757p;
        this.f19758q = wVar.f19758q;
        this.f19759r = wVar.f19759r;
    }
}
