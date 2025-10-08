package com.tencent.mm.plugin.wallet_index.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class g implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ OrderHandlerUI f171139d;

    public g(OrderHandlerUI orderHandlerUI) {
        this.f171139d = orderHandlerUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f171139d.finish();
    }
}
