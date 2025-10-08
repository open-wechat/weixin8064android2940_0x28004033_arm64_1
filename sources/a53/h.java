package a53;

import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class h implements o4 {

    /* renamed from: d */
    public final /* synthetic */ k f1237d;

    /* renamed from: e */
    public final /* synthetic */ l43.k f1238e;

    public h(k kVar, l43.k kVar2) {
        this.f1237d = kVar;
        this.f1238e = kVar2;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        k kVar = this.f1237d;
        z43.a aVar = (z43.a) kVar.J3(z43.a.class);
        if (aVar != null) {
            aVar.q1(this.f1238e, kVar.f1241d, g4Var);
        }
    }
}
