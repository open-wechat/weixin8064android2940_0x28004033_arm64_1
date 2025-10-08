package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class wg implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f69934d;

    public wg(SetPwdUI setPwdUI, com.tencent.mm.modelbase.n1 n1Var) {
        this.f69934d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69934d);
    }
}
