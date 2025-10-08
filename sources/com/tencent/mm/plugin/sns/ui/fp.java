package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes7.dex */
public class fp implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.sns.model.e3 f158586d;

    public fp(SnsTagDetailUI snsTagDetailUI, com.tencent.mm.plugin.sns.model.e3 e3Var) {
        this.f158586d = e3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        SnsMethodCalculate.markStartTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$8");
        rg0.j1.i();
        rg0.j1.n().f345592b.d(this.f158586d);
        SnsMethodCalculate.markEndTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$8");
    }
}
