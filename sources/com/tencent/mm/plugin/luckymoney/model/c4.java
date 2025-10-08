package com.tencent.mm.plugin.luckymoney.model;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class c4 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ e4 f136550d;

    public c4(e4 e4Var) {
        this.f136550d = e4Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f136550d.e();
    }
}
