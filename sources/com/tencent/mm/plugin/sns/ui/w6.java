package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.NewSnsLabelUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class w6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NewSnsLabelUI f160894d;

    public w6(NewSnsLabelUI.ReturnSnsObjectDetailEventListener returnSnsObjectDetailEventListener, NewSnsLabelUI newSnsLabelUI) {
        this.f160894d = newSnsLabelUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI$ReturnSnsObjectDetailEventListener$1");
        this.f160894d.finish();
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI$ReturnSnsObjectDetailEventListener$1");
    }
}
