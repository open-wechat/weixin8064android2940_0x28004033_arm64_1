package com.tencent.mm.ui.widget.dialog;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class m0 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f198513d;

    public m0(i1 i1Var) {
        this.f198513d = i1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        i1 i1Var = this.f198513d;
        if (i1Var.N1) {
            return;
        }
        i1Var.f198453d.onDismiss();
    }
}
