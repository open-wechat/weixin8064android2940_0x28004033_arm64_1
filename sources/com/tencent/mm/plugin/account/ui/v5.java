package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class v5 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelsimple.v0 f69886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LoginPasswordUI f69887e;

    public v5(LoginPasswordUI loginPasswordUI, com.tencent.mm.modelsimple.v0 v0Var) {
        this.f69887e = loginPasswordUI;
        this.f69886d = v0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69886d);
        LoginPasswordUI loginPasswordUI = this.f69887e;
        loginPasswordUI.getClass();
        rg0.j1.d().s(701, loginPasswordUI);
        rg0.j1.d().s(252, loginPasswordUI);
    }
}
