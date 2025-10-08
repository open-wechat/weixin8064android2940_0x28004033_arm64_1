package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class em implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.sns.model.e3 f158484d;

    /* renamed from: e */
    public final /* synthetic */ SnsPermissionUI f158485e;

    public em(SnsPermissionUI snsPermissionUI, com.tencent.mm.plugin.sns.model.e3 e3Var) {
        this.f158485e = snsPermissionUI;
        this.f158484d = e3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        SnsMethodCalculate.markStartTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI$2");
        int i16 = SnsPermissionUI.f157573s;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        this.f158485e.onStop();
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        rg0.j1.i();
        rg0.j1.n().f345592b.d(this.f158484d);
        SnsMethodCalculate.markEndTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI$2");
    }
}
