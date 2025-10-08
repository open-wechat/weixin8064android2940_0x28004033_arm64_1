package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class rq implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f160479d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f160480e;

    public rq(SnsTimeLineUI snsTimeLineUI, boolean z16) {
        this.f160480e = snsTimeLineUI;
        this.f160479d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$33");
        SnsTimeLineUI snsTimeLineUI = this.f160480e;
        int firstVisiblePosition = SnsTimeLineUI.e7(snsTimeLineUI).f157757d.getFirstVisiblePosition();
        int lastVisiblePosition = SnsTimeLineUI.e7(snsTimeLineUI).f157757d.getLastVisiblePosition();
        SnsTimeLineUI.W6(snsTimeLineUI, firstVisiblePosition, lastVisiblePosition);
        SnsTimeLineUI.X6(snsTimeLineUI, firstVisiblePosition, lastVisiblePosition);
        if (this.f160479d) {
            SnsTimeLineUI.e7(snsTimeLineUI).B();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$33");
    }
}
