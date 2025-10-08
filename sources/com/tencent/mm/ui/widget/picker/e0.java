package com.tencent.mm.ui.widget.picker;

import android.content.DialogInterface;

/* loaded from: classes12.dex */
public class e0 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ g0 f198862d;

    public e0(g0 g0Var) {
        this.f198862d = g0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        g0 g0Var = this.f198862d;
        g0Var.f198864d = null;
        g0.a(g0Var, false, null);
    }
}
