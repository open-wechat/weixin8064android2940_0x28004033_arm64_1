package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class cr implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f158325d;

    public cr(SnsTimeLineUI snsTimeLineUI) {
        this.f158325d = snsTimeLineUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$40");
        SnsTimeLineUI snsTimeLineUI = this.f158325d;
        String string = snsTimeLineUI.getString(R.string.hba);
        SnsTimeLineUI snsTimeLineUI2 = this.f158325d;
        tw4.e1.z(snsTimeLineUI, string, "", snsTimeLineUI2.getString(R.string.hbb), snsTimeLineUI2.getString(R.string.f46319sg), new ar(this), new br(this));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$40");
    }
}
