package com.tencent.mm.plugin.aa.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class v6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wq4.a f68635d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w6 f68636e;

    public v6(w6 w6Var, wq4.a aVar) {
        this.f68636e = w6Var;
        this.f68635d = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "click getPayListDetail onInterrupt Item", null);
        com.tencent.mm.wallet_core.ui.r1.Y(this.f68636e.f68652a.getContext(), this.f68635d.f394326h, false);
    }
}
