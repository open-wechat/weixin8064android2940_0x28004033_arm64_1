package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class k3 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelsimple.v0 f69651d;

    /* renamed from: e */
    public final /* synthetic */ LoginFaceUI f69652e;

    public k3(LoginFaceUI loginFaceUI, com.tencent.mm.modelsimple.v0 v0Var) {
        this.f69652e = loginFaceUI;
        this.f69651d = v0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69651d);
        LoginFaceUI loginFaceUI = this.f69652e;
        loginFaceUI.getClass();
        rg0.j1.d().s(701, loginFaceUI);
        rg0.j1.d().s(252, loginFaceUI);
    }
}
