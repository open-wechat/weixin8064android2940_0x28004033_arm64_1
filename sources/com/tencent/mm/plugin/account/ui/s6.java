package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class s6 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelsimple.v0 f69814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LoginUI f69815e;

    public s6(LoginUI loginUI, com.tencent.mm.modelsimple.v0 v0Var) {
        this.f69815e = loginUI;
        this.f69814d = v0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69814d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        LoginUI loginUI = this.f69815e;
        s1VarD.s(252, loginUI);
        rg0.j1.d().s(701, loginUI);
    }
}
