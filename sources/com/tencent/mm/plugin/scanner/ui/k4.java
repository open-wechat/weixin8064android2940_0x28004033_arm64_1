package com.tencent.mm.plugin.scanner.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class k4 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l4 f150240d;

    public k4(l4 l4Var) {
        this.f150240d = l4Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        l4 l4Var = this.f150240d;
        s1VarD.d((com.tencent.mm.modelbase.n1) l4Var.f150246d.f150257f);
        l4Var.f150246d.f150258g = null;
    }
}
