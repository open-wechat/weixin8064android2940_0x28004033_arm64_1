package an3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.scanner.box.BaseBoxDialogView;

/* loaded from: classes6.dex */
public final class c0 implements DialogInterface.OnShowListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f4651d;

    public c0(j0 j0Var) {
        this.f4651d = j0Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        j0 j0Var = this.f4651d;
        BaseBoxDialogView baseBoxDialogView = j0Var.f4676q;
        if (baseBoxDialogView != null) {
            baseBoxDialogView.j();
        }
        k0 k0Var = j0Var.f4675p;
        if (k0Var != null) {
            ((m0) k0Var).onShow(dialogInterface);
        }
    }
}
