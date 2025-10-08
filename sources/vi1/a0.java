package vi1;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes9.dex */
public final class a0 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ d0 f382127d;

    public a0(d0 d0Var) {
        this.f382127d = d0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        d0 d0Var = this.f382127d;
        ViewTreeObserver viewTreeObserver = d0Var.f382138i;
        if (viewTreeObserver != null) {
            boolean z16 = false;
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                z16 = true;
            }
            if (!z16) {
                View view = d0Var.f382139m;
                d0Var.f382138i = view != null ? view.getViewTreeObserver() : null;
            }
            ViewTreeObserver viewTreeObserver2 = d0Var.f382138i;
            if (viewTreeObserver2 != null) {
                viewTreeObserver2.removeGlobalOnLayoutListener(d0Var);
            }
            d0Var.f382138i = null;
        }
        Dialog dialog = d0Var.f382137h;
        if (dialog != null) {
            com.tencent.mm.ui.widget.dialog.d.b(dialog);
        }
        d0Var.getClass();
        d0Var.f382137h = null;
    }
}
