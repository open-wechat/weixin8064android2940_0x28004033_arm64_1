package br3;

/* loaded from: classes11.dex */
public class c implements j {

    /* renamed from: a */
    public final int f17505a;

    /* renamed from: b */
    public final int f17506b;

    /* renamed from: c */
    public final int f17507c;

    /* renamed from: d */
    public final l f17508d;

    /* renamed from: e */
    public final /* synthetic */ e f17509e;

    public c(e eVar, int i16) {
        this.f17509e = eVar;
        eVar.e(i16);
        this.f17505a = eVar.b();
        int iB = eVar.b();
        eVar.e(eVar.d() + 8);
        int iB2 = eVar.b();
        this.f17506b = iB2;
        int iB3 = eVar.b();
        this.f17507c = iB3;
        int iB4 = eVar.b();
        eVar.e(eVar.d() + 12);
        if (iB != 2) {
            if (iB == 3) {
                this.f17508d = new b(this, eVar, iB2, iB3);
                return;
            } else if (iB != 11) {
                return;
            }
        }
        l[] lVarArr = new l[iB3 / iB4];
    }
}
