package com.tencent.mm.plugin.aa.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class k0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wq4.a f68505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f68506e;

    public k0(n0 n0Var, wq4.a aVar) {
        this.f68506e = n0Var;
        this.f68505d = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f68506e.f68534a.getContext(), this.f68505d.f394326h, false);
    }
}
