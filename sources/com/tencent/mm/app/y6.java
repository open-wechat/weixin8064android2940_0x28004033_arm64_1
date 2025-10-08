package com.tencent.mm.app;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class y6 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z6 f51269d;

    public y6(z6 z6Var) {
        this.f51269d = z6Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        z6 z6Var = this.f51269d;
        z6Var.f182106g.onClick(dialogInterface, -2);
        z6Var.f51286i = null;
    }
}
