package com.tencent.mm.ui.widget.dialog;

import android.content.DialogInterface;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public class x1 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f198650d;

    public x1(v1 v1Var) {
        this.f198650d = v1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        v1 v1Var = this.f198650d;
        ViewTreeObserver viewTreeObserver = v1Var.f198623n;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                v1Var.f198623n = v1Var.f198622m.getViewTreeObserver();
            }
            v1Var.f198623n.removeGlobalOnLayoutListener(v1Var);
            v1Var.f198623n = null;
        }
        if (!v1Var.f198624o) {
            v1Var.f198616d = null;
        }
        e2 e2Var = v1Var.f198628s;
        if (e2Var != null) {
            e2Var.onDismiss();
        }
        f2 f2Var = v1Var.f198629t;
        if (f2Var != null && !v1Var.f198630u) {
            f2Var.onDismiss();
        }
        v1Var.B.setTranslationX(0.0f);
        v1Var.B.setVisibility(0);
        v1Var.C.removeAllViews();
        v1Var.D.clear();
    }
}
