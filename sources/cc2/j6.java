package cc2;

import android.content.DialogInterface;
import dz0.qa;

/* loaded from: classes.dex */
public final class j6 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l6 f22361d;

    public j6(l6 l6Var) {
        this.f22361d = l6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        f12.a1 a1Var = (f12.a1) ((qa) bv4.n0.c(qa.class));
        l6 l6Var = this.f22361d;
        a1Var.Ra(l6Var);
        com.tencent.mm.ui.widget.dialog.y0 y0Var = l6Var.f22416h2;
        if (y0Var != null) {
            y0Var.onDismiss();
        }
        com.tencent.mm.ui.widget.dialog.d.b(l6Var.f198459g);
    }
}
