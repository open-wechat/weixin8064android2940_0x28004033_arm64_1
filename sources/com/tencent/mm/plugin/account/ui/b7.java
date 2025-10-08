package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class b7 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelsimple.v0 f69430d;

    /* renamed from: e */
    public final /* synthetic */ LoginVoiceUI f69431e;

    public b7(LoginVoiceUI loginVoiceUI, com.tencent.mm.modelsimple.v0 v0Var) {
        this.f69431e = loginVoiceUI;
        this.f69430d = v0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69430d);
        LoginVoiceUI loginVoiceUI = this.f69431e;
        loginVoiceUI.getClass();
        rg0.j1.d().s(701, loginVoiceUI);
        rg0.j1.d().s(252, loginVoiceUI);
    }
}
