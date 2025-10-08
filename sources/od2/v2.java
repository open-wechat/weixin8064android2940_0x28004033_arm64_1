package od2;

/* loaded from: classes.dex */
public final class v2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f318631a;

    /* renamed from: b, reason: collision with root package name */
    public final vh0.r f318632b;

    /* renamed from: c, reason: collision with root package name */
    public final int f318633c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f318634d;

    public v2(int i16, vh0.r liveUrlInfo, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(liveUrlInfo, "liveUrlInfo");
        this.f318631a = i16;
        this.f318632b = liveUrlInfo;
        this.f318633c = i17;
        this.f318634d = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v2)) {
            return false;
        }
        v2 v2Var = (v2) obj;
        return this.f318631a == v2Var.f318631a && kotlin.jvm.internal.o.b(this.f318632b, v2Var.f318632b) && this.f318633c == v2Var.f318633c && this.f318634d == v2Var.f318634d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f318631a) * 31) + this.f318632b.hashCode()) * 31) + Integer.hashCode(this.f318633c)) * 31) + Boolean.hashCode(this.f318634d);
    }

    public String toString() {
        return "liveUrlInfo:" + this.f318632b + ", chooser:" + this.f318634d + " mainUrlBlock: " + this.f318633c;
    }
}
