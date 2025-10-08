package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class v6 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ RemittanceMsgAlertActivity f148680d;

    public v6(RemittanceMsgAlertActivity remittanceMsgAlertActivity) {
        this.f148680d = remittanceMsgAlertActivity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f148680d.finish();
    }
}
