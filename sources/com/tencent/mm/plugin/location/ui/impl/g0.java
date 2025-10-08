package com.tencent.mm.plugin.location.ui.impl;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class g0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f136142d;

    public g0(o0 o0Var) {
        this.f136142d = o0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        o0 o0Var = this.f136142d;
        o0Var.X.e(false);
        o0Var.Y.f();
        o0Var.Y.a(2);
        o0Var.f136183p0.c();
        o0Var.f136058d.finish();
    }
}
