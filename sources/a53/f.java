package a53;

import android.content.res.Resources;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class f implements o4 {

    /* renamed from: d */
    public final /* synthetic */ k f1233d;

    /* renamed from: e */
    public final /* synthetic */ l43.k f1234e;

    public f(k kVar, l43.k kVar2) {
        this.f1233d = kVar;
        this.f1234e = kVar2;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) throws Resources.NotFoundException {
        g4Var.clear();
        l43.k kVar = this.f1234e;
        k kVar2 = this.f1233d;
        k.K3(kVar2, g4Var, kVar2.L3(kVar));
    }
}
