package th4;

import android.content.DialogInterface;
import mh4.g1;
import rg0.j1;

/* loaded from: classes9.dex */
public final class g implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ k f364590d;

    public g(k kVar) {
        this.f364590d = kVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        sh4.h hVar;
        g1 g1Var;
        sh4.h hVar2;
        g1 g1Var2;
        k kVar = this.f364590d;
        n nVar = kVar.f364603n;
        if (nVar != null && (hVar2 = nVar.f364619n) != null && (g1Var2 = hVar2.f356485i) != null) {
            j1.d().d(g1Var2);
            hVar2.f356485i = null;
        }
        o oVar = kVar.f364604o;
        if (oVar != null && (hVar = oVar.f364628i) != null && (g1Var = hVar.f356485i) != null) {
            j1.d().d(g1Var);
            hVar.f356485i = null;
        }
        kVar.f364606q = 0L;
    }
}
