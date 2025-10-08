package hy4;

/* loaded from: classes7.dex */
public final class f implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fz4.n f265717a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f265718b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f265719c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f265720d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f265721e;

    public f(fz4.n nVar, p pVar, i iVar, m mVar, n nVar2) {
        this.f265717a = nVar;
        this.f265718b = pVar;
        this.f265719c = iVar;
        this.f265720d = mVar;
        this.f265721e = nVar2;
    }

    @Override // hy4.n
    public final void next() {
        fz4.n nVar = this.f265717a;
        p pVar = this.f265718b;
        nVar.c(pVar.f265746c, new e(nVar, this.f265719c, this.f265720d, pVar, this.f265721e));
    }
}
