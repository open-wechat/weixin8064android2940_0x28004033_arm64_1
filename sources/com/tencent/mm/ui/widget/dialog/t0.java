package com.tencent.mm.ui.widget.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.ViewTreeObserver;

/* loaded from: classes6.dex */
public class t0 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f198603d;

    public t0(i1 i1Var) {
        this.f198603d = i1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        i1 i1Var = this.f198603d;
        ViewTreeObserver viewTreeObserver = i1Var.C1;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                i1Var.C1 = i1Var.B1.getViewTreeObserver();
            }
            i1Var.C1.removeGlobalOnLayoutListener(i1Var);
            i1Var.C1 = null;
        }
        Dialog dialog = i1Var.f198459g;
        if (dialog != null) {
            d.b(dialog);
        }
        if (i1Var.M1) {
            return;
        }
        i1Var.f198459g = null;
    }
}
