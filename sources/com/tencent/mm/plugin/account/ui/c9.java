package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class c9 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelsimple.v0 f69456d;

    public c9(i9 i9Var, com.tencent.mm.modelsimple.v0 v0Var) {
        this.f69456d = v0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69456d);
    }
}
