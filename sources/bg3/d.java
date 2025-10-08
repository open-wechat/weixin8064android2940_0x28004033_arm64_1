package bg3;

/* loaded from: classes.dex */
public final class d extends e {

    /* renamed from: d, reason: collision with root package name */
    public final int f15692d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15693e;

    /* renamed from: f, reason: collision with root package name */
    public final int f15694f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f15695g;

    public d(int i16, int i17, int i18, boolean z16) {
        super(i16, null);
        this.f15692d = i16;
        this.f15693e = i17;
        this.f15694f = i18;
        this.f15695g = z16;
    }

    public static d j(d dVar, int i16, int i17, int i18, boolean z16, int i19, Object obj) {
        if ((i19 & 1) != 0) {
            i16 = dVar.f15692d;
        }
        if ((i19 & 2) != 0) {
            i17 = dVar.f15693e;
        }
        if ((i19 & 4) != 0) {
            i18 = dVar.f15694f;
        }
        if ((i19 & 8) != 0) {
            z16 = dVar.f15695g;
        }
        dVar.getClass();
        return new d(i16, i17, i18, z16);
    }

    @Override // pb3.d
    public Object F0() {
        return j(this, 0, 0, 0, false, 15, null);
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        e other = (e) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return equals(other);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        e other = (e) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.i(this.f15692d, other.i());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f15692d == dVar.f15692d && this.f15693e == dVar.f15693e && this.f15694f == dVar.f15694f && this.f15695g == dVar.f15695g;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f15693e;
    }

    @Override // c75.c
    public int h() {
        return 1;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f15692d) * 31) + Integer.hashCode(this.f15693e)) * 31) + Integer.hashCode(this.f15694f)) * 31) + Boolean.hashCode(this.f15695g);
    }

    @Override // bg3.e
    public int i() {
        return this.f15692d;
    }

    @Override // pb3.d
    public boolean q0(Object obj) {
        e other = (e) obj;
        kotlin.jvm.internal.o.g(other, "other");
        if (other instanceof d) {
            if (this.f15693e == ((d) other).f15693e) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "Label(id=" + this.f15692d + ", title=" + this.f15693e + ", marginTop=" + this.f15694f + ", hasChildren=" + this.f15695g + ')';
    }

    @Override // pb3.d
    public String v() {
        return String.valueOf(this.f15693e);
    }
}
