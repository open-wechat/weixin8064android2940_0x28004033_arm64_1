package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class zb implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelsimple.v0 f69994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ac f69995e;

    public zb(ac acVar, com.tencent.mm.modelsimple.v0 v0Var) {
        this.f69995e = acVar;
        this.f69994d = v0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69994d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        ac acVar = this.f69995e;
        s1VarD.s(701, acVar.f69412d);
        rg0.j1.d().s(252, acVar.f69412d);
    }
}
