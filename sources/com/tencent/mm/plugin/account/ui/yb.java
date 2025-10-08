package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class yb implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f69976d;

    /* renamed from: e */
    public final /* synthetic */ dc f69977e;

    public yb(dc dcVar, com.tencent.mm.modelbase.n1 n1Var) {
        this.f69977e = dcVar;
        this.f69976d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69976d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        dc dcVar = this.f69977e;
        s1VarD.s(145, dcVar);
        rg0.j1.d().s(132, dcVar);
    }
}
