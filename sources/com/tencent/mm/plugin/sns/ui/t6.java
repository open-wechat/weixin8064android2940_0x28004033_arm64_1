package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class t6 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ u6 f160637d;

    public t6(u6 u6Var) {
        this.f160637d = u6Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        SnsMethodCalculate.markStartTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.NewSightWidget$9$1");
        u6 u6Var = this.f160637d;
        i6 i6Var = u6Var.f160687d;
        i6Var.Y = null;
        i6.p(i6Var, false);
        SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        Runnable runnable = u6Var.f160687d.f158776p0;
        SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        com.tencent.mm.sdk.platformtools.x3.l(runnable);
        SnsMethodCalculate.markEndTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.NewSightWidget$9$1");
    }
}
