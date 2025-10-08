package com.tencent.mm.plugin.aa.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class x5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wq4.a f68664d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y5 f68665e;

    public x5(y5 y5Var, wq4.a aVar) {
        this.f68665e = y5Var;
        this.f68664d = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "click aaPay onInterrupt AAAlertItem", null);
        com.tencent.mm.wallet_core.ui.r1.Y(this.f68665e.f68675a.getContext(), this.f68664d.f394326h, false);
    }
}
