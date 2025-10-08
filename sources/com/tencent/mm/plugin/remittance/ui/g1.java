package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class g1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148417d;

    public g1(RemittanceBaseUI remittanceBaseUI) {
        this.f148417d = remittanceBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f148417d.showNormalStWcKb();
    }
}
