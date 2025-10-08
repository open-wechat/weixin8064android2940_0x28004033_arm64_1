package ai4;

import android.content.DialogInterface;
import mh4.g1;
import rg0.j1;

/* loaded from: classes9.dex */
public final class h implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ l f3667d;

    public h(l lVar) {
        this.f3667d = lVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        zh4.e eVar;
        g1 g1Var;
        zh4.e eVar2;
        g1 g1Var2;
        l lVar = this.f3667d;
        n nVar = lVar.f3684n;
        if (nVar != null && (eVar2 = nVar.f3695m) != null && (g1Var2 = eVar2.f444935m) != null) {
            j1.d().d(g1Var2);
            eVar2.f444935m = null;
        }
        o oVar = lVar.f3685o;
        if (oVar == null || (eVar = oVar.f3702i) == null || (g1Var = eVar.f444935m) == null) {
            return;
        }
        j1.d().d(g1Var);
        eVar.f444935m = null;
    }
}
