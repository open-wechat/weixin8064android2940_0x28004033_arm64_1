package fl0;

/* loaded from: classes11.dex */
public final class d1 {

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f231037e;

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f231038f;

    /* renamed from: a, reason: collision with root package name */
    public String f231039a;

    /* renamed from: b, reason: collision with root package name */
    public String f231040b;

    /* renamed from: c, reason: collision with root package name */
    public long f231041c;

    /* renamed from: d, reason: collision with root package name */
    public int f231042d;

    static {
        new c1(null);
        oh5.i iVar = oh5.i.f319903d;
        f231037e = oh5.h.b(iVar, b1.f231024d);
        f231038f = oh5.h.b(iVar, a1.f231012d);
    }

    public d1(String str, String str2, long j16, int i16, kotlin.jvm.internal.i iVar) {
        str = (i16 & 1) != 0 ? "" : str;
        str2 = (i16 & 2) != 0 ? "" : str2;
        j16 = (i16 & 4) != 0 ? 0L : j16;
        this.f231039a = str;
        this.f231040b = str2;
        this.f231041c = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(d1.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.matrix.battery.BinderTracker.PendingTimer");
        d1 d1Var = (d1) obj;
        return kotlin.jvm.internal.o.b(this.f231039a, d1Var.f231039a) && kotlin.jvm.internal.o.b(this.f231040b, d1Var.f231040b) && this.f231041c == d1Var.f231041c && this.f231042d == d1Var.f231042d;
    }

    public int hashCode() {
        return this.f231042d;
    }
}
