package com.tencent.mm.ui.chatting.component.biz;

import android.content.DialogInterface;
import android.view.ViewTreeObserver;

/* loaded from: classes6.dex */
public class h0 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ i0 f187101d;

    public h0(i0 i0Var) {
        this.f187101d = i0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        i0 i0Var = this.f187101d;
        ViewTreeObserver viewTreeObserver = i0Var.f187108m;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                i0Var.f187108m = i0Var.f187107i.getViewTreeObserver();
            }
            i0Var.f187108m.removeGlobalOnLayoutListener(i0Var);
            i0Var.f187108m = null;
        }
        i0Var.getClass();
        i0Var.f187102d = null;
        i0Var.getClass();
    }
}
