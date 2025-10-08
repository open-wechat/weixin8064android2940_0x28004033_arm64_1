package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class m8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f148518d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceUI f148519e;

    public m8(RemittanceUI remittanceUI, boolean z16) {
        this.f148519e = remittanceUI;
        this.f148518d = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        if (this.f148518d) {
            this.f148519e.finish();
        }
    }
}
