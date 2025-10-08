package com.tencent.mm.plugin.fav.ui;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes13.dex */
public final class u8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r9 f95806d;

    public u8(r9 r9Var) {
        this.f95806d = r9Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        r9 r9Var = this.f95806d;
        Activity context = r9Var.getContext();
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = r9Var.f95722m;
        if (cVar != null) {
            ob.g(context, 4105, cVar, r9Var.f95726q);
        } else {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
    }
}
