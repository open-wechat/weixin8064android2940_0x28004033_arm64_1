package k8;

/* loaded from: classes15.dex */
public final class g implements e {

    /* renamed from: a, reason: collision with root package name */
    public final j9.p f286970a;

    /* renamed from: b, reason: collision with root package name */
    public final int f286971b;

    /* renamed from: c, reason: collision with root package name */
    public final int f286972c;

    /* renamed from: d, reason: collision with root package name */
    public int f286973d;

    /* renamed from: e, reason: collision with root package name */
    public int f286974e;

    public g(b bVar) {
        j9.p pVar = bVar.P0;
        this.f286970a = pVar;
        pVar.w(12);
        this.f286972c = pVar.p() & 255;
        this.f286971b = pVar.p();
    }

    @Override // k8.e
    public int a() {
        j9.p pVar = this.f286970a;
        int i16 = this.f286972c;
        if (i16 == 8) {
            return pVar.m();
        }
        if (i16 == 16) {
            return pVar.r();
        }
        int i17 = this.f286973d;
        this.f286973d = i17 + 1;
        if (i17 % 2 != 0) {
            return this.f286974e & 15;
        }
        int iM = pVar.m();
        this.f286974e = iM;
        return (iM & 240) >> 4;
    }

    @Override // k8.e
    public int b() {
        return this.f286971b;
    }

    @Override // k8.e
    public boolean c() {
        return false;
    }
}
