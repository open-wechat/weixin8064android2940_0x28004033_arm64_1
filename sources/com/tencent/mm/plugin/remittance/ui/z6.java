package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class z6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceOSRedirect f148735d;

    public z6(RemittanceOSRedirect remittanceOSRedirect) {
        this.f148735d = remittanceOSRedirect;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f148735d.finish();
    }
}
