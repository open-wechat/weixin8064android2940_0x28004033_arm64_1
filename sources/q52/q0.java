package q52;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class q0 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ u0 f333251d;

    /* renamed from: e */
    public final /* synthetic */ String f333252e;

    public q0(u0 u0Var, String str) {
        this.f333251d = u0Var;
        this.f333252e = str;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        u0 u0Var = this.f333251d;
        u0Var.getClass();
        u0Var.f333290i = null;
        if (u0Var.f333300s) {
            r65.d.b(new p0(this.f333252e, u0Var));
        }
        u0Var.f333300s = false;
    }
}
