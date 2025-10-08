package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class d5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f148358d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148359e;

    public d5(RemittanceDetailUI remittanceDetailUI, boolean z16) {
        this.f148359e = remittanceDetailUI;
        this.f148358d = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        if (this.f148358d) {
            this.f148359e.finish();
        }
    }
}
