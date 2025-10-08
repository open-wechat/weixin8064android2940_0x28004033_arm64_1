package e2;

import java.util.List;

/* loaded from: classes12.dex */
public final class d2 extends q1 {

    /* renamed from: d, reason: collision with root package name */
    public final String f217791d;

    /* renamed from: e, reason: collision with root package name */
    public final List f217792e;

    /* renamed from: f, reason: collision with root package name */
    public final int f217793f;

    /* renamed from: g, reason: collision with root package name */
    public final a2.r f217794g;

    /* renamed from: h, reason: collision with root package name */
    public final float f217795h;

    /* renamed from: i, reason: collision with root package name */
    public final a2.r f217796i;

    /* renamed from: m, reason: collision with root package name */
    public final float f217797m;

    /* renamed from: n, reason: collision with root package name */
    public final float f217798n;

    /* renamed from: o, reason: collision with root package name */
    public final int f217799o;

    /* renamed from: p, reason: collision with root package name */
    public final int f217800p;

    /* renamed from: q, reason: collision with root package name */
    public final float f217801q;

    /* renamed from: r, reason: collision with root package name */
    public final float f217802r;

    /* renamed from: s, reason: collision with root package name */
    public final float f217803s;

    /* renamed from: t, reason: collision with root package name */
    public final float f217804t;

    public d2(String str, List list, int i16, a2.r rVar, float f16, a2.r rVar2, float f17, float f18, int i17, int i18, float f19, float f26, float f27, float f28, kotlin.jvm.internal.i iVar) {
        super(null);
        this.f217791d = str;
        this.f217792e = list;
        this.f217793f = i16;
        this.f217794g = rVar;
        this.f217795h = f16;
        this.f217796i = rVar2;
        this.f217797m = f17;
        this.f217798n = f18;
        this.f217799o = i17;
        this.f217800p = i18;
        this.f217801q = f19;
        this.f217802r = f26;
        this.f217803s = f27;
        this.f217804t = f28;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.o.b(kotlin.jvm.internal.i0.a(d2.class), kotlin.jvm.internal.i0.a(obj.getClass()))) {
            return false;
        }
        d2 d2Var = (d2) obj;
        if (!kotlin.jvm.internal.o.b(this.f217791d, d2Var.f217791d) || !kotlin.jvm.internal.o.b(this.f217794g, d2Var.f217794g)) {
            return false;
        }
        if (!(this.f217795h == d2Var.f217795h) || !kotlin.jvm.internal.o.b(this.f217796i, d2Var.f217796i)) {
            return false;
        }
        if (!(this.f217797m == d2Var.f217797m)) {
            return false;
        }
        if (!(this.f217798n == d2Var.f217798n)) {
            return false;
        }
        if (!(this.f217799o == d2Var.f217799o)) {
            return false;
        }
        if (!(this.f217800p == d2Var.f217800p)) {
            return false;
        }
        if (!(this.f217801q == d2Var.f217801q)) {
            return false;
        }
        if (!(this.f217802r == d2Var.f217802r)) {
            return false;
        }
        if (!(this.f217803s == d2Var.f217803s)) {
            return false;
        }
        if (this.f217804t == d2Var.f217804t) {
            return (this.f217793f == d2Var.f217793f) && kotlin.jvm.internal.o.b(this.f217792e, d2Var.f217792e);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((this.f217791d.hashCode() * 31) + this.f217792e.hashCode()) * 31;
        a2.r rVar = this.f217794g;
        int iHashCode2 = (((iHashCode + (rVar != null ? rVar.hashCode() : 0)) * 31) + Float.hashCode(this.f217795h)) * 31;
        a2.r rVar2 = this.f217796i;
        return ((((((((((((((((((iHashCode2 + (rVar2 != null ? rVar2.hashCode() : 0)) * 31) + Float.hashCode(this.f217797m)) * 31) + Float.hashCode(this.f217798n)) * 31) + Integer.hashCode(this.f217799o)) * 31) + Integer.hashCode(this.f217800p)) * 31) + Float.hashCode(this.f217801q)) * 31) + Float.hashCode(this.f217802r)) * 31) + Float.hashCode(this.f217803s)) * 31) + Float.hashCode(this.f217804t)) * 31) + Integer.hashCode(this.f217793f);
    }
}
