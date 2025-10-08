package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class f5 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qu0.g f69522d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g5 f69523e;

    public f5(g5 g5Var, qu0.g gVar) {
        this.f69523e = g5Var;
        this.f69522d = gVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69522d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        g5 g5Var = this.f69523e;
        s1VarD.s(701, g5Var.f69551d.f69598d);
        rg0.j1.d().s(252, g5Var.f69551d.f69598d);
    }
}
