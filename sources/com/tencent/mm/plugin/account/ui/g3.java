package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class g3 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelsimple.v0 f69548d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f69549e;

    public g3(h3 h3Var, com.tencent.mm.modelsimple.v0 v0Var) {
        this.f69549e = h3Var;
        this.f69548d = v0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69548d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        h3 h3Var = this.f69549e;
        s1VarD.s(701, h3Var.f69576d);
        rg0.j1.d().s(252, h3Var.f69576d);
    }
}
