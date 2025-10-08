package com.tencent.mm.ui.widget.dialog;

import android.content.DialogInterface;
import android.view.ViewTreeObserver;

/* loaded from: classes6.dex */
public class n0 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f198520d;

    public n0(i1 i1Var) {
        this.f198520d = i1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        i1 i1Var = this.f198520d;
        ViewTreeObserver viewTreeObserver = i1Var.C1;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                i1Var.C1 = i1Var.B1.getViewTreeObserver();
            }
            i1Var.C1.removeGlobalOnLayoutListener(i1Var);
            i1Var.C1 = null;
        }
        if (i1Var.M1) {
            return;
        }
        i1Var.f198459g = null;
    }
}
