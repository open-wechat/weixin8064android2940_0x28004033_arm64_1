package com.tencent.mm.plugin.wallet_index.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ OrderHandlerUI f171142d;

    public i(OrderHandlerUI orderHandlerUI) {
        this.f171142d = orderHandlerUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f171142d.finish();
    }
}
