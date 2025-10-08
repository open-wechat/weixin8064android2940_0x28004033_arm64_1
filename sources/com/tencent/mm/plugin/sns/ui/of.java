package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;

/* loaded from: classes4.dex */
public class of implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pf f160136d;

    public of(pf pfVar) {
        this.f160136d = pfVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$2$1");
        pf pfVar = this.f160136d;
        int height = pfVar.f160192d.getHeight();
        String str = SnsCommentFooter.A1;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        SnsCommentFooter snsCommentFooter = pfVar.f160192d;
        ChatFooterPanel chatFooterPanel = snsCommentFooter.f157350q;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        if (height < chatFooterPanel.getHeight()) {
            snsCommentFooter.requestLayout();
        }
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        zf zfVar = snsCommentFooter.f157369y1;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        if (zfVar != null) {
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            zf zfVar2 = snsCommentFooter.f157369y1;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            ((SnsCommentDetailUI.AnonymousClass33) zfVar2).a();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$2$1");
    }
}
