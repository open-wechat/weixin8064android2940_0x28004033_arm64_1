package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class hr implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f158720d;

    public hr(SnsTimeLineUI snsTimeLineUI) {
        this.f158720d = snsTimeLineUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$45");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "selectImageOrVideo", null);
        SnsTimeLineUI.f7(this.f158720d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$45");
    }
}
