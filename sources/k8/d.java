package k8;

/* loaded from: classes15.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f286958a;

    /* renamed from: b, reason: collision with root package name */
    public int f286959b;

    /* renamed from: c, reason: collision with root package name */
    public int f286960c;

    /* renamed from: d, reason: collision with root package name */
    public long f286961d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f286962e;

    /* renamed from: f, reason: collision with root package name */
    public final j9.p f286963f;

    /* renamed from: g, reason: collision with root package name */
    public final j9.p f286964g;

    /* renamed from: h, reason: collision with root package name */
    public int f286965h;

    /* renamed from: i, reason: collision with root package name */
    public int f286966i;

    public d(j9.p pVar, j9.p pVar2, boolean z16) {
        this.f286964g = pVar;
        this.f286963f = pVar2;
        this.f286962e = z16;
        pVar2.w(12);
        this.f286958a = pVar2.p();
        pVar.w(12);
        this.f286966i = pVar.p();
        j9.a.e(pVar.c() == 1, "first_chunk must be 1");
        this.f286959b = -1;
    }

    public boolean a() {
        int i16 = this.f286959b + 1;
        this.f286959b = i16;
        if (i16 == this.f286958a) {
            return false;
        }
        boolean z16 = this.f286962e;
        j9.p pVar = this.f286963f;
        this.f286961d = z16 ? pVar.q() : pVar.n();
        if (this.f286959b == this.f286965h) {
            j9.p pVar2 = this.f286964g;
            this.f286960c = pVar2.p();
            pVar2.x(4);
            int i17 = this.f286966i - 1;
            this.f286966i = i17;
            this.f286965h = i17 > 0 ? pVar2.p() - 1 : -1;
        }
        return true;
    }
}
