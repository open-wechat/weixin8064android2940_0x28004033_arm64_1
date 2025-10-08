package bg3;

/* loaded from: classes.dex */
public final class a extends e {

    /* renamed from: d, reason: collision with root package name */
    public final int f15675d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15676e;

    public a(int i16, int i17) {
        super(i16, null);
        this.f15675d = i16;
        this.f15676e = i17;
    }

    @Override // pb3.d
    public Object F0() {
        return new a(this.f15675d, this.f15676e);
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
        return kotlin.jvm.internal.o.i(this.f15675d, other.i());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f15675d == aVar.f15675d && this.f15676e == aVar.f15676e;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f15675d;
    }

    @Override // c75.c
    public int h() {
        return 2;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f15675d) * 31) + Integer.hashCode(this.f15676e);
    }

    @Override // bg3.e
    public int i() {
        return this.f15675d;
    }

    @Override // pb3.d
    public boolean q0(Object obj) {
        e other = (e) obj;
        kotlin.jvm.internal.o.g(other, "other");
        if (other instanceof a) {
            if (this.f15676e == ((a) other).f15676e) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "Gap(id=" + this.f15675d + ", height=" + this.f15676e + ')';
    }

    @Override // pb3.d
    public String v() {
        return String.valueOf(this.f15675d);
    }
}
