package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes10.dex */
public class ti implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsLabelUI f160652d;

    public ti(SnsLabelUI snsLabelUI) {
        this.f160652d = snsLabelUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$6");
        int i17 = SnsLabelUI.D;
        SnsMethodCalculate.markStartTimeMs("access$1402", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        SnsLabelUI snsLabelUI = this.f160652d;
        snsLabelUI.f157457r = true;
        SnsMethodCalculate.markEndTimeMs("access$1402", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        ((kz2.b) lz2.a.a()).a(SnsLabelUI.O6(snsLabelUI));
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(snsLabelUI, null, snsLabelUI.getString(R.string.jbl), false, false, null);
        SnsMethodCalculate.markStartTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        snsLabelUI.f157460u = r3VarP;
        SnsMethodCalculate.markEndTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$6");
    }
}
