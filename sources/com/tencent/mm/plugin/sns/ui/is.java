package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class is implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f159339d;

    public is(SnsTimeLineUI snsTimeLineUI) {
        this.f159339d = snsTimeLineUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$70");
        SnsTimeLineUI snsTimeLineUI = this.f159339d;
        if (SnsTimeLineUI.k7(snsTimeLineUI).f160714c != 3) {
            if (i16 == 0) {
                SnsTimeLineUI.k7(snsTimeLineUI).b(3);
            } else {
                SnsTimeLineUI.k7(snsTimeLineUI).b(2);
            }
            SnsTimeLineUI.l7(snsTimeLineUI, SnsTimeLineUI.k7(snsTimeLineUI));
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$70");
    }
}
