package com.tencent.mm.plugin.label.ui.searchContact;

import android.content.DialogInterface;
import dv0.j0;
import rg0.j1;

/* loaded from: classes.dex */
public final class j implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f134882d;

    public j(j0 j0Var) {
        this.f134882d = j0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        j1.n().f345592b.d(this.f134882d);
    }
}
