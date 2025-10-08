package com.tencent.mm.plugin.aa.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class o0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wq4.v f68542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f68543e;

    public o0(r0 r0Var, wq4.v vVar) {
        this.f68543e = r0Var;
        this.f68542d = vVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AARemittanceUI", "click aaPay doPay", null);
        r0 r0Var = this.f68543e;
        AARemittanceUI.Y6(r0Var.f68568a, this.f68542d);
        AARemittanceUI aARemittanceUI = r0Var.f68568a;
        aARemittanceUI.H = com.tencent.mm.wallet_core.ui.b2.j(aARemittanceUI, false, false, null);
    }
}
