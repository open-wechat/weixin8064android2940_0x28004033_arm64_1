package com.tencent.mm.plugin.wallet_core.utils;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class c0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j0 f170824d;

    /* renamed from: e */
    public final /* synthetic */ n f170825e;

    /* renamed from: f */
    public final /* synthetic */ k0 f170826f;

    public c0(k0 k0Var, j0 j0Var, n nVar) {
        this.f170826f = k0Var;
        this.f170824d = j0Var;
        this.f170825e = nVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        n nVar = this.f170825e;
        this.f170824d.a(nVar.f170911c);
        k0.a(this.f170826f, nVar.f170911c);
    }
}
