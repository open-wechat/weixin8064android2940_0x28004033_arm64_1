package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public class yv implements DialogInterface.OnDismissListener {
    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.SnsWelcomeUI$1");
        rg0.j1.i();
        int iJ1 = com.tencent.mm.sdk.platformtools.x8.j1((Integer) rg0.j1.u().d().l(68385, null), 0) + 1;
        rg0.j1.i();
        rg0.j1.u().d().w(68385, Integer.valueOf(iJ1));
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.SnsWelcomeUI$1");
    }
}
