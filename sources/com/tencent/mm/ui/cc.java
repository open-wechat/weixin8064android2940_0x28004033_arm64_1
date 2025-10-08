package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class cc implements DialogInterface.OnDismissListener {
    public cc(dc dcVar) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 36L, 1L, false);
        com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("update_has_new_package", false);
    }
}
