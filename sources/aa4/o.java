package aa4;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class o implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ p f2111d;

    public o(q qVar, p pVar) {
        this.f2111d = pVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        p pVar = this.f2111d;
        if (pVar != null) {
            pVar.onDismiss();
        }
    }
}
