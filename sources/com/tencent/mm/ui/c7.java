package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class c7 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelsimple.m1 f186454d;

    /* renamed from: e */
    public final /* synthetic */ d7 f186455e;

    public c7(d7 d7Var, com.tencent.mm.modelsimple.m1 m1Var) {
        this.f186455e = d7Var;
        this.f186454d = m1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.modelbase.s1 s1VarE = nt0.n8.e();
        d7 d7Var = this.f186455e;
        s1VarE.s(384, d7Var.f195395d.f195468i);
        d7Var.f195395d.f195468i = null;
        nt0.n8.e().d(this.f186454d);
    }
}
