package eg4;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class b implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ e f221196d;

    public b(e eVar) {
        this.f221196d = eVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        e eVar = this.f221196d;
        Dialog dialog = eVar.f221199f;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        eVar.f221199f.dismiss();
    }
}
