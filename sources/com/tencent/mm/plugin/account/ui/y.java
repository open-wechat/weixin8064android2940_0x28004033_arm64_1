package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class y implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelsimple.v0 f69962d;

    /* renamed from: e */
    public final /* synthetic */ z f69963e;

    public y(z zVar, com.tencent.mm.modelsimple.v0 v0Var) {
        this.f69963e = zVar;
        this.f69962d = v0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69962d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        z zVar = this.f69963e;
        s1VarD.s(701, zVar.f69983d);
        rg0.j1.d().s(252, zVar.f69983d);
    }
}
