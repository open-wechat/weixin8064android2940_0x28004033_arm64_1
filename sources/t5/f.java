package t5;

/* loaded from: classes11.dex */
public final class f {

    /* renamed from: i, reason: collision with root package name */
    public static final f f361474i = new f(new e());

    /* renamed from: a, reason: collision with root package name */
    public b0 f361475a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f361476b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f361477c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f361478d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f361479e;

    /* renamed from: f, reason: collision with root package name */
    public long f361480f;

    /* renamed from: g, reason: collision with root package name */
    public long f361481g;

    /* renamed from: h, reason: collision with root package name */
    public h f361482h;

    public f() {
        this.f361475a = b0.NOT_REQUIRED;
        this.f361480f = -1L;
        this.f361481g = -1L;
        this.f361482h = new h();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f361476b == fVar.f361476b && this.f361477c == fVar.f361477c && this.f361478d == fVar.f361478d && this.f361479e == fVar.f361479e && this.f361480f == fVar.f361480f && this.f361481g == fVar.f361481g && this.f361475a == fVar.f361475a) {
            return this.f361482h.equals(fVar.f361482h);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f361475a.hashCode() * 31) + (this.f361476b ? 1 : 0)) * 31) + (this.f361477c ? 1 : 0)) * 31) + (this.f361478d ? 1 : 0)) * 31) + (this.f361479e ? 1 : 0)) * 31;
        long j16 = this.f361480f;
        int i16 = (iHashCode + ((int) (j16 ^ (j16 >>> 32)))) * 31;
        long j17 = this.f361481g;
        return ((i16 + ((int) (j17 ^ (j17 >>> 32)))) * 31) + this.f361482h.hashCode();
    }

    public f(e eVar) {
        b0 b0Var = b0.NOT_REQUIRED;
        this.f361475a = b0Var;
        this.f361480f = -1L;
        this.f361481g = -1L;
        this.f361482h = new h();
        eVar.getClass();
        this.f361476b = false;
        this.f361477c = false;
        this.f361475a = b0Var;
        this.f361478d = false;
        this.f361479e = false;
        this.f361482h = eVar.f361473a;
        this.f361480f = -1L;
        this.f361481g = -1L;
    }

    public f(f fVar) {
        this.f361475a = b0.NOT_REQUIRED;
        this.f361480f = -1L;
        this.f361481g = -1L;
        this.f361482h = new h();
        this.f361476b = fVar.f361476b;
        this.f361477c = fVar.f361477c;
        this.f361475a = fVar.f361475a;
        this.f361478d = fVar.f361478d;
        this.f361479e = fVar.f361479e;
        this.f361482h = fVar.f361482h;
    }
}
