package k8;

/* loaded from: classes15.dex */
public final class f implements e {

    /* renamed from: a, reason: collision with root package name */
    public final int f286967a;

    /* renamed from: b, reason: collision with root package name */
    public final int f286968b;

    /* renamed from: c, reason: collision with root package name */
    public final j9.p f286969c;

    public f(b bVar) {
        j9.p pVar = bVar.P0;
        this.f286969c = pVar;
        pVar.w(12);
        this.f286967a = pVar.p();
        this.f286968b = pVar.p();
    }

    @Override // k8.e
    public int a() {
        int i16 = this.f286967a;
        return i16 == 0 ? this.f286969c.p() : i16;
    }

    @Override // k8.e
    public int b() {
        return this.f286968b;
    }

    @Override // k8.e
    public boolean c() {
        return this.f286967a != 0;
    }
}
