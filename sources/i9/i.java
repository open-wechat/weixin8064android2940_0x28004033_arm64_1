package i9;

/* loaded from: classes8.dex */
public final class i implements h9.j {

    /* renamed from: a */
    public final c f268432a;

    /* renamed from: b */
    public final h9.j f268433b;

    /* renamed from: c */
    public final h9.j f268434c;

    /* renamed from: d */
    public final h9.h f268435d;

    /* renamed from: e */
    public final int f268436e;

    /* renamed from: f */
    public final g f268437f;

    public i(c cVar, h9.j jVar, h9.j jVar2, h9.h hVar, int i16, g gVar) {
        this.f268432a = cVar;
        this.f268433b = jVar;
        this.f268434c = jVar2;
        this.f268435d = hVar;
        this.f268436e = i16;
        this.f268437f = gVar;
    }

    @Override // h9.j
    /* renamed from: a */
    public h createDataSource() {
        e eVar;
        c cVar = this.f268432a;
        h9.k kVarCreateDataSource = this.f268433b.createDataSource();
        h9.k kVarCreateDataSource2 = this.f268434c.createDataSource();
        h9.h hVar = this.f268435d;
        if (hVar != null) {
            f fVar = (f) hVar;
            eVar = new e(fVar.f268411a, fVar.f268412b, 20480);
        } else {
            eVar = null;
        }
        return new h(cVar, kVarCreateDataSource, kVarCreateDataSource2, eVar, this.f268436e, this.f268437f);
    }
}
