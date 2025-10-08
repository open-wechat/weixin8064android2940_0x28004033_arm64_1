package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class ub implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelsimple.v0 f69866d;

    public ub(vb vbVar, com.tencent.mm.modelsimple.v0 v0Var) {
        this.f69866d = v0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69866d);
    }
}
