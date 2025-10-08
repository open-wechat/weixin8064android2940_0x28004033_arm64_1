package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ir implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f159338d;

    public ir(SnsTimeLineUI snsTimeLineUI) {
        this.f159338d = snsTimeLineUI;
    }

    @Override // java.lang.Runnable
    public void run() throws ClassNotFoundException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$46");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "needDoLongClickDialog", null);
        SnsTimeLineUI.g7(this.f159338d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$46");
    }
}
