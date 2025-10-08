package h45;

import android.content.DialogInterface;

/* loaded from: classes11.dex */
public class m implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f259090d;

    public m(n nVar) {
        this.f259090d = nVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        o oVar;
        n nVar = this.f259090d;
        if (!nVar.f259091a || (oVar = nVar.f259092b) == null) {
            return;
        }
        ((j) oVar.f259095e).c();
        nVar.f259092b.dismiss();
    }
}
