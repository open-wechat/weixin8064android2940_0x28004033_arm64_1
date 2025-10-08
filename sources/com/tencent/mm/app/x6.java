package com.tencent.mm.app;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class x6 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z6 f51256d;

    public x6(z6 z6Var) {
        this.f51256d = z6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        z6 z6Var = this.f51256d;
        z6Var.f182106g.onClick(dialogInterface, -2);
        z6Var.f51286i = null;
    }
}
