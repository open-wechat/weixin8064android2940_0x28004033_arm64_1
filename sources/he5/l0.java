package he5;

/* loaded from: classes14.dex */
public class l0 extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final String f261006e;

    public l0(int i16, String str) {
        super(i16);
        this.f261006e = str;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return this.f261006e.compareTo(((l0) obj).f261006e);
    }

    @Override // he5.m0
    public boolean equals(Object obj) {
        return (obj instanceof l0) && this.f261006e.compareTo(((l0) obj).f261006e) == 0;
    }

    @Override // he5.m0
    public int hashCode() {
        return this.f261006e.hashCode();
    }
}
