package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class pf implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsCommentFooter f160192d;

    public pf(SnsCommentFooter snsCommentFooter) {
        this.f160192d = snsCommentFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$2");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "showSmileyPanel in run", null);
        String str = SnsCommentFooter.A1;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        SnsCommentFooter snsCommentFooter = this.f160192d;
        snsCommentFooter.m(true);
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        snsCommentFooter.post(new of(this));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$2");
    }
}
