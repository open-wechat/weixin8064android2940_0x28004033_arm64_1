package u2;

/* loaded from: classes12.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f369015d = new g(0.0f, new ji5.e(0.0f, 0.0f), 0);

    /* renamed from: a, reason: collision with root package name */
    public final float f369016a;

    /* renamed from: b, reason: collision with root package name */
    public final ji5.f f369017b;

    /* renamed from: c, reason: collision with root package name */
    public final int f369018c;

    public g(float f16, ji5.f range, int i16) {
        kotlin.jvm.internal.o.g(range, "range");
        this.f369016a = f16;
        this.f369017b = range;
        this.f369018c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return ((this.f369016a > gVar.f369016a ? 1 : (this.f369016a == gVar.f369016a ? 0 : -1)) == 0) && kotlin.jvm.internal.o.b(this.f369017b, gVar.f369017b) && this.f369018c == gVar.f369018c;
    }

    public int hashCode() {
        return (((Float.hashCode(this.f369016a) * 31) + this.f369017b.hashCode()) * 31) + this.f369018c;
    }

    public String toString() {
        return "ProgressBarRangeInfo(current=" + this.f369016a + ", range=" + this.f369017b + ", steps=" + this.f369018c + ')';
    }
}
