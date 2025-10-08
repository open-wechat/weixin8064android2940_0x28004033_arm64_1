package com.tencent.mm.plugin.aa.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class m4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wq4.a f68529d;

    /* renamed from: e */
    public final /* synthetic */ n4 f68530e;

    public m4(n4 n4Var, wq4.a aVar) {
        this.f68530e = n4Var;
        this.f68529d = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f68530e.f68538b.getContext(), this.f68529d.f394326h, false);
    }
}
