package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class jh implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelsimple.v0 f69642d;

    public jh(SimpleLoginUI simpleLoginUI, com.tencent.mm.modelsimple.v0 v0Var) {
        this.f69642d = v0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69642d);
    }
}
