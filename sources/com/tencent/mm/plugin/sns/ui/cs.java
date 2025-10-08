package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class cs implements yt {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f158326a;

    public cs(SnsTimeLineUI snsTimeLineUI) {
        this.f158326a = snsTimeLineUI;
    }

    @Override // com.tencent.mm.plugin.sns.ui.yt
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onConfirm", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$65");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "checkShowWelcomeTipsBeforeSelectPhoto onConfirm: ", null);
        SnsTimeLineUI.e7(this.f158326a).l(1);
        SnsMethodCalculate.markEndTimeMs("onConfirm", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$65");
    }
}
