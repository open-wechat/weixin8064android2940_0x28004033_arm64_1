package com.tencent.mm.plugin.scanner.ui;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public class n0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.scanner.model.i0 f150260d;

    public n0(ProductUI productUI, com.tencent.mm.plugin.scanner.model.i0 i0Var) {
        this.f150260d = i0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f150260d);
    }
}
