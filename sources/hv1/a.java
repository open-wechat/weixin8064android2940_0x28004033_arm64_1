package hv1;

/* loaded from: classes13.dex */
public final class a extends p {
    public final rm0.a K;

    public a(int i16, int i17, int i18, int i19, int i26, int i27) {
        super(i16, i17, i18, i19, i26, i27);
        rm0.c cVar = new rm0.c(i16, i17, this.C, this.D, 2, 2);
        this.K = cVar;
        cVar.f346945o = true;
    }

    @Override // hv1.p, rm0.a
    public void n() {
        super.n();
        rm0.a aVar = this.K;
        if (aVar != null) {
            aVar.n();
        }
    }

    @Override // rm0.a
    public void r(int i16) {
        rm0.a aVar = this.K;
        if (aVar != null) {
            ((rm0.c) aVar).H = i16;
        }
    }
}
