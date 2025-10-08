package com.tencent.mm.plugin.sns.ui;

import android.view.KeyEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class wf implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsCommentFooter f160910a;

    public wf(SnsCommentFooter snsCommentFooter) {
        this.f160910a = snsCommentFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        SnsMethodCalculate.markStartTimeMs("append", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$9");
        try {
            SnsCommentFooter.h(this.f160910a).m(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsCommentFooter", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("append", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$9");
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        SnsMethodCalculate.markStartTimeMs("del", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$9");
        SnsCommentFooter snsCommentFooter = this.f160910a;
        if (SnsCommentFooter.h(snsCommentFooter) != null) {
            if (SnsCommentFooter.h(snsCommentFooter).getInputConnection() == null) {
                SnsMethodCalculate.markEndTimeMs("del", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$9");
                return;
            } else {
                SnsCommentFooter.h(snsCommentFooter).getInputConnection().sendKeyEvent(new KeyEvent(0, 67));
                SnsCommentFooter.h(snsCommentFooter).getInputConnection().sendKeyEvent(new KeyEvent(1, 67));
            }
        }
        SnsMethodCalculate.markEndTimeMs("del", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$9");
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onToSendTextEnable", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$9");
        String str = SnsCommentFooter.A1;
        SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        SnsCommentFooter snsCommentFooter = this.f160910a;
        boolean z17 = snsCommentFooter.H;
        SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        if (!z17) {
            snsCommentFooter.setToSendTextColor(z16);
        }
        SnsMethodCalculate.markEndTimeMs("onToSendTextEnable", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$9");
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("performSend", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$9");
        SnsMethodCalculate.markEndTimeMs("performSend", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$9");
    }
}
