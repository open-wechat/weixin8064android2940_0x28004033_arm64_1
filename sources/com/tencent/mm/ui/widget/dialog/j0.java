package com.tencent.mm.ui.widget.dialog;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class j0 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f198495d;

    public j0(i1 i1Var) {
        this.f198495d = i1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        i1 i1Var = this.f198495d;
        y0 y0Var = i1Var.f198453d;
        if (y0Var != null && !i1Var.N1) {
            y0Var.onDismiss();
        }
        Dialog dialog = i1Var.f198459g;
        if (dialog != null) {
            d.b(dialog);
        }
    }
}
