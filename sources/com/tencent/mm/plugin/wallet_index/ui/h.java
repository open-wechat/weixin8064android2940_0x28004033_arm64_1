package com.tencent.mm.plugin.wallet_index.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ OrderHandlerUI f171141d;

    public h(OrderHandlerUI orderHandlerUI) {
        this.f171141d = orderHandlerUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f171141d.finish();
    }
}
