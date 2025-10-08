package e2;

/* loaded from: classes12.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f217805a;

    /* renamed from: b, reason: collision with root package name */
    public final float f217806b;

    /* renamed from: c, reason: collision with root package name */
    public final float f217807c;

    /* renamed from: d, reason: collision with root package name */
    public final float f217808d;

    /* renamed from: e, reason: collision with root package name */
    public final float f217809e;

    /* renamed from: f, reason: collision with root package name */
    public final o1 f217810f;

    /* renamed from: g, reason: collision with root package name */
    public final long f217811g;

    /* renamed from: h, reason: collision with root package name */
    public final int f217812h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f217813i;

    public e(String str, float f16, float f17, float f18, float f19, o1 o1Var, long j16, int i16, boolean z16, kotlin.jvm.internal.i iVar) {
        this.f217805a = str;
        this.f217806b = f16;
        this.f217807c = f17;
        this.f217808d = f18;
        this.f217809e = f19;
        this.f217810f = o1Var;
        this.f217811g = j16;
        this.f217812h = i16;
        this.f217813i = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!kotlin.jvm.internal.o.b(this.f217805a, eVar.f217805a) || !i3.h.a(this.f217806b, eVar.f217806b) || !i3.h.a(this.f217807c, eVar.f217807c)) {
            return false;
        }
        if (!(this.f217808d == eVar.f217808d)) {
            return false;
        }
        if ((this.f217809e == eVar.f217809e) && kotlin.jvm.internal.o.b(this.f217810f, eVar.f217810f) && a2.y.c(this.f217811g, eVar.f217811g)) {
            return (this.f217812h == eVar.f217812h) && this.f217813i == eVar.f217813i;
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.f217805a.hashCode() * 31) + Float.hashCode(this.f217806b)) * 31) + Float.hashCode(this.f217807c)) * 31) + Float.hashCode(this.f217808d)) * 31) + Float.hashCode(this.f217809e)) * 31) + this.f217810f.hashCode()) * 31;
        int i16 = a2.y.f778k;
        return ((((iHashCode + Long.hashCode(this.f217811g)) * 31) + Integer.hashCode(this.f217812h)) * 31) + Boolean.hashCode(this.f217813i);
    }
}
