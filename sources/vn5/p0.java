package vn5;

/* loaded from: classes14.dex */
public final class p0 implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final tn5.a f385175d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f385176e;

    /* renamed from: f, reason: collision with root package name */
    public final int f385177f;

    public p0(tn5.a aVar, Long l16, int i16) {
        this.f385175d = aVar;
        this.f385176e = l16;
        this.f385177f = i16;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        p0 p0Var = (p0) obj;
        int iCompareTo = this.f385176e.compareTo(p0Var.f385176e);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        q0 q0Var = q0.f385179e;
        int i16 = this.f385177f;
        int i17 = p0Var.f385177f;
        return i16 < i17 ? -1 : i16 == i17 ? 0 : 1;
    }
}
