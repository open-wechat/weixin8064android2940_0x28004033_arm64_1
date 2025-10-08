package qo2;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class b implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ i f338382d;

    public b(i iVar) {
        this.f338382d = iVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        i iVar = this.f338382d;
        if (iVar.f338400r) {
            a[] aVarArr = a.f338381d;
            iVar.d(5);
        }
        iVar.f338400r = false;
    }
}
