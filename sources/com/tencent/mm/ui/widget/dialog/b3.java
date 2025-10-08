package com.tencent.mm.ui.widget.dialog;

import android.content.DialogInterface;
import android.view.ViewTreeObserver;

/* loaded from: classes7.dex */
public class b3 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f198350d;

    public b3(o3 o3Var) {
        this.f198350d = o3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        o3 o3Var = this.f198350d;
        m3 m3Var = o3Var.f198534J;
        if (m3Var != null) {
            m3Var.dismiss();
            dialogInterface.dismiss();
        }
        ViewTreeObserver viewTreeObserver = o3Var.f198542n;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                o3Var.f198542n = o3Var.f198541m.getViewTreeObserver();
            }
            o3Var.f198542n.removeGlobalOnLayoutListener(o3Var);
            o3Var.f198542n = null;
        }
        if (o3Var.f198543o) {
            return;
        }
        o3Var.f198535d = null;
    }
}
