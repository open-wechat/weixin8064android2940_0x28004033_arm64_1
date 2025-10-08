package com.tencent.mm.plugin.wallet_core.utils;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class d0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j0 f170831d;

    /* renamed from: e */
    public final /* synthetic */ n f170832e;

    /* renamed from: f */
    public final /* synthetic */ k0 f170833f;

    public d0(k0 k0Var, j0 j0Var, n nVar) {
        this.f170833f = k0Var;
        this.f170831d = j0Var;
        this.f170832e = nVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        n nVar = this.f170832e;
        this.f170831d.a(nVar.f170910b);
        k0.a(this.f170833f, nVar.f170910b);
    }
}
