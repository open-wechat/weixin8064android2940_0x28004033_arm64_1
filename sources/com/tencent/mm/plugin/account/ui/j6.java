package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class j6 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelsimple.v0 f69630d;

    /* renamed from: e */
    public final /* synthetic */ k6 f69631e;

    public j6(k6 k6Var, com.tencent.mm.modelsimple.v0 v0Var) {
        this.f69631e = k6Var;
        this.f69630d = v0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69630d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        k6 k6Var = this.f69631e;
        s1VarD.s(701, k6Var.f69655d);
        rg0.j1.d().s(252, k6Var.f69655d);
    }
}
