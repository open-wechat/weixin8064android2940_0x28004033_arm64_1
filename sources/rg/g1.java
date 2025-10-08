package rg;

/* loaded from: classes11.dex */
public final class g1 {

    /* renamed from: f, reason: collision with root package name */
    public static final f1 f345286f = new f1(null);

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f345287g;

    /* renamed from: h, reason: collision with root package name */
    public static final oh5.g f345288h;

    /* renamed from: a, reason: collision with root package name */
    public String f345289a;

    /* renamed from: b, reason: collision with root package name */
    public String f345290b;

    /* renamed from: c, reason: collision with root package name */
    public int f345291c;

    /* renamed from: d, reason: collision with root package name */
    public Object f345292d;

    /* renamed from: e, reason: collision with root package name */
    public int f345293e;

    static {
        oh5.i iVar = oh5.i.f319903d;
        f345287g = oh5.h.b(iVar, e1.f345267d);
        f345288h = oh5.h.b(iVar, d1.f345258d);
    }

    public g1(String str, String str2, int i16, Object obj, int i17, kotlin.jvm.internal.i iVar) {
        str = (i17 & 1) != 0 ? "" : str;
        str2 = (i17 & 2) != 0 ? "" : str2;
        i16 = (i17 & 4) != 0 ? 0 : i16;
        obj = (i17 & 8) != 0 ? null : obj;
        this.f345289a = str;
        this.f345290b = str2;
        this.f345291c = i16;
        this.f345292d = obj;
    }

    public final String a() {
        if (!(this.f345290b.length() == 0) && !kotlin.jvm.internal.o.b(this.f345290b, "null")) {
            return this.f345290b;
        }
        return this.f345289a + '-' + this.f345291c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(g1.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.matrix.battery.LooperTaskMonitorFeatureKt.PendingTimer");
        g1 g1Var = (g1) obj;
        return kotlin.jvm.internal.o.b(this.f345289a, g1Var.f345289a) && kotlin.jvm.internal.o.b(this.f345290b, g1Var.f345290b) && this.f345291c == g1Var.f345291c && kotlin.jvm.internal.o.b(this.f345292d, g1Var.f345292d) && this.f345293e == g1Var.f345293e;
    }

    public int hashCode() {
        return this.f345293e;
    }
}
