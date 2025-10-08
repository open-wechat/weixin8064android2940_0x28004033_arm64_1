package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class qf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsCommentFooter f160371d;

    public qf(SnsCommentFooter snsCommentFooter) {
        this.f160371d = snsCommentFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$3");
        String str = SnsCommentFooter.A1;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f160371d.m(false);
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$3");
    }
}
