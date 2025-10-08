package f9;

/* loaded from: classes15.dex */
public final class i implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final int f227432d;

    /* renamed from: e, reason: collision with root package name */
    public final d f227433e;

    public i(int i16, d dVar) {
        this.f227432d = i16;
        this.f227433e = dVar;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return this.f227432d - ((i) obj).f227432d;
    }
}
