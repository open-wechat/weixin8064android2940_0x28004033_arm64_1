package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class cv implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f158332d;

    /* renamed from: e */
    public final /* synthetic */ SnsUserUI f158333e;

    public cv(SnsUserUI snsUserUI, int i16) {
        this.f158333e = snsUserUI;
        this.f158332d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$17");
        com.tencent.mm.plugin.sns.model.l4.ic().S0(this.f158332d);
        SnsUserUI.K6(this.f158333e).O("");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$17");
    }
}
