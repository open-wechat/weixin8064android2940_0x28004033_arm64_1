package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class v4 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelsimple.v0 f69884d;

    /* renamed from: e */
    public final /* synthetic */ w4 f69885e;

    public v4(w4 w4Var, com.tencent.mm.modelsimple.v0 v0Var) {
        this.f69885e = w4Var;
        this.f69884d = v0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69884d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        w4 w4Var = this.f69885e;
        s1VarD.s(701, w4Var.f69910d);
        rg0.j1.d().s(252, w4Var.f69910d);
    }
}
