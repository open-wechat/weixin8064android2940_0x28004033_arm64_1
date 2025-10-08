package com.tencent.mm.plugin.sns.ui;

import android.view.KeyEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class bo implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsSightUploadSayFooter f158235a;

    public bo(SnsSightUploadSayFooter snsSightUploadSayFooter) {
        this.f158235a = snsSightUploadSayFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        SnsMethodCalculate.markStartTimeMs("append", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter$5");
        try {
            SnsSightUploadSayFooter.i(this.f158235a).m(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsSightUploadSayFooter", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("append", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter$5");
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        SnsMethodCalculate.markStartTimeMs("del", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter$5");
        SnsSightUploadSayFooter snsSightUploadSayFooter = this.f158235a;
        SnsSightUploadSayFooter.i(snsSightUploadSayFooter).getInputConnection().sendKeyEvent(new KeyEvent(0, 67));
        SnsSightUploadSayFooter.i(snsSightUploadSayFooter).getInputConnection().sendKeyEvent(new KeyEvent(1, 67));
        SnsMethodCalculate.markEndTimeMs("del", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter$5");
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onToSendTextEnable", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter$5");
        SnsMethodCalculate.markEndTimeMs("onToSendTextEnable", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter$5");
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("performSend", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter$5");
        SnsMethodCalculate.markEndTimeMs("performSend", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter$5");
    }
}
