package com.tencent.mm.plugin.aa.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class i4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wq4.a f68489d;

    /* renamed from: e */
    public final /* synthetic */ j4 f68490e;

    public i4(j4 j4Var, wq4.a aVar) {
        this.f68490e = j4Var;
        this.f68489d = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f68490e.f68500b.getContext(), this.f68489d.f394326h, false);
    }
}
