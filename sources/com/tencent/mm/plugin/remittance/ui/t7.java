package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class t7 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RemittanceResendMsgUI f148653d;

    public t7(RemittanceResendMsgUI remittanceResendMsgUI) {
        this.f148653d = remittanceResendMsgUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceResendMsgUI", "click AlertDialog", null);
        this.f148653d.finish();
    }
}
