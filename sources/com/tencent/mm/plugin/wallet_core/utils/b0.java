package com.tencent.mm.plugin.wallet_core.utils;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class b0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j0 f170817d;

    /* renamed from: e */
    public final /* synthetic */ n f170818e;

    /* renamed from: f */
    public final /* synthetic */ k0 f170819f;

    public b0(k0 k0Var, j0 j0Var, n nVar) {
        this.f170819f = k0Var;
        this.f170817d = j0Var;
        this.f170818e = nVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        n nVar = this.f170818e;
        this.f170817d.a(nVar.f170910b);
        k0.a(this.f170819f, nVar.f170910b);
    }
}
