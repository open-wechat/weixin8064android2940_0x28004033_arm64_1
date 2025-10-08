package com.tencent.mm.plugin.sns.ui.widget;

import android.view.KeyEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a */
    public final /* synthetic */ AbsSnsUploadSayFooter f161252a;

    public d(AbsSnsUploadSayFooter absSnsUploadSayFooter) {
        this.f161252a = absSnsUploadSayFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        SnsMethodCalculate.markStartTimeMs("append", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter$4");
        try {
            AbsSnsUploadSayFooter absSnsUploadSayFooter = this.f161252a;
            int i16 = AbsSnsUploadSayFooter.f160915t;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
            d55.g gVar = absSnsUploadSayFooter.f160918h;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
            gVar.m(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsUpload.AbsSayFooter", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("append", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter$4");
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        SnsMethodCalculate.markStartTimeMs("del", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter$4");
        int i16 = AbsSnsUploadSayFooter.f160915t;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        AbsSnsUploadSayFooter absSnsUploadSayFooter = this.f161252a;
        d55.g gVar = absSnsUploadSayFooter.f160918h;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        gVar.getInputConnection().sendKeyEvent(new KeyEvent(0, 67));
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        d55.g gVar2 = absSnsUploadSayFooter.f160918h;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        gVar2.getInputConnection().sendKeyEvent(new KeyEvent(1, 67));
        SnsMethodCalculate.markEndTimeMs("del", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter$4");
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onToSendTextEnable", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter$4");
        SnsMethodCalculate.markEndTimeMs("onToSendTextEnable", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter$4");
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("performSend", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter$4");
        SnsMethodCalculate.markEndTimeMs("performSend", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter$4");
    }
}
