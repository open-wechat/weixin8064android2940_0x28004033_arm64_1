package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class hc implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelsimple.z0 f69583d;

    /* renamed from: e */
    public final /* synthetic */ tc f69584e;

    public hc(tc tcVar, com.tencent.mm.modelsimple.z0 z0Var) {
        this.f69584e = tcVar;
        this.f69583d = z0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69583d);
        rg0.j1.d().s(126, this.f69584e);
    }
}
