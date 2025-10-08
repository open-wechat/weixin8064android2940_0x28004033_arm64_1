package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class b4 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelsimple.v0 f69426d;

    /* renamed from: e */
    public final /* synthetic */ c4 f69427e;

    public b4(c4 c4Var, com.tencent.mm.modelsimple.v0 v0Var) {
        this.f69427e = c4Var;
        this.f69426d = v0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69426d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        c4 c4Var = this.f69427e;
        s1VarD.s(701, c4Var.f69451d);
        rg0.j1.d().s(252, c4Var.f69451d);
    }
}
