package com.tencent.mm.plugin.aa.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class r4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wq4.a f68573d;

    /* renamed from: e */
    public final /* synthetic */ s4 f68574e;

    public r4(s4 s4Var, wq4.a aVar) {
        this.f68574e = s4Var;
        this.f68573d = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f68574e.f68584b.getContext(), this.f68573d.f394326h, false);
    }
}
