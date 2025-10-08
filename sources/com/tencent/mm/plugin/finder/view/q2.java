package com.tencent.mm.plugin.finder.view;

import android.content.DialogInterface;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public class q2 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ w2 f124816d;

    public q2(w2 w2Var) {
        this.f124816d = w2Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        w2 w2Var = this.f124816d;
        ViewTreeObserver viewTreeObserver = w2Var.f125221n;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                w2Var.f125221n = w2Var.f125220m.getViewTreeObserver();
            }
            w2Var.f125221n.removeGlobalOnLayoutListener(w2Var);
            w2Var.f125221n = null;
        }
        if (!w2Var.f125222o) {
            w2Var.f125214d = null;
        }
        v2 v2Var = w2Var.f125225r;
        if (v2Var != null) {
            v2Var.onDismiss();
        }
        w2Var.f125233z.removeAllViews();
        w2Var.D.clear();
    }
}
