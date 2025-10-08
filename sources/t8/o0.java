package t8;

/* loaded from: classes15.dex */
public final class o0 extends c8.l0 {

    /* renamed from: h, reason: collision with root package name */
    public static final Object f362195h = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final long f362196b;

    /* renamed from: c, reason: collision with root package name */
    public final long f362197c;

    /* renamed from: d, reason: collision with root package name */
    public final long f362198d;

    /* renamed from: e, reason: collision with root package name */
    public final long f362199e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f362200f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f362201g;

    public o0(long j16, long j17, long j18, long j19, long j26, long j27, boolean z16, boolean z17) {
        this.f362196b = j18;
        this.f362197c = j19;
        this.f362198d = j26;
        this.f362199e = j27;
        this.f362200f = z16;
        this.f362201g = z17;
    }

    @Override // c8.l0
    public int a(Object obj) {
        return f362195h.equals(obj) ? 0 : -1;
    }

    @Override // c8.l0
    public c8.j0 e(int i16, c8.j0 j0Var, boolean z16) {
        j9.a.c(i16, 0, 1);
        Object obj = z16 ? f362195h : null;
        long j16 = -this.f362198d;
        j0Var.f20514a = obj;
        j0Var.f20515b = obj;
        j0Var.f20516c = 0;
        j0Var.f20517d = this.f362196b;
        j0Var.f20518e = j16;
        j0Var.f20519f = null;
        j0Var.f20520g = null;
        j0Var.f20521h = null;
        j0Var.f20522i = null;
        j0Var.f20523j = null;
        j0Var.f20524k = -9223372036854775807L;
        return j0Var;
    }

    @Override // c8.l0
    public int f() {
        return 1;
    }

    @Override // c8.l0
    public c8.k0 i(int i16, c8.k0 k0Var, boolean z16, long j16) {
        j9.a.c(i16, 0, 1);
        Object obj = z16 ? f362195h : null;
        long j17 = this.f362197c;
        long j18 = this.f362199e;
        boolean z17 = this.f362201g;
        if (z17) {
            j18 += j16;
            if (j18 > j17) {
                j18 = -9223372036854775807L;
            }
        }
        k0Var.f20547a = obj;
        k0Var.getClass();
        k0Var.f20548b = z17;
        k0Var.f20551e = j18;
        k0Var.f20552f = j17;
        k0Var.f20549c = 0;
        k0Var.f20550d = 0;
        k0Var.f20553g = this.f362198d;
        return k0Var;
    }

    @Override // c8.l0
    public int j() {
        return 1;
    }
}
