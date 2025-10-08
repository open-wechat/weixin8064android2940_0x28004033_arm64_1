package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;

/* loaded from: classes4.dex */
public final class pu implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsUploadV2SayFooter f160296d;

    public pu(SnsUploadV2SayFooter snsUploadV2SayFooter) {
        this.f160296d = snsUploadV2SayFooter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadV2SayFooter$showSmileyPanel$1");
        SnsUploadV2SayFooter snsUploadV2SayFooter = this.f160296d;
        com.tencent.mm.sdk.platformtools.m2.j(SnsUploadV2SayFooter.i(snsUploadV2SayFooter), "showSmileyPanel in run", null);
        SnsMethodCalculate.markStartTimeMs("access$getSmileyPanel$p$s527954705", "com.tencent.mm.plugin.sns.ui.SnsUploadV2SayFooter");
        ChatFooterPanel chatFooterPanel = snsUploadV2SayFooter.f160917g;
        SnsMethodCalculate.markEndTimeMs("access$getSmileyPanel$p$s527954705", "com.tencent.mm.plugin.sns.ui.SnsUploadV2SayFooter");
        chatFooterPanel.setVisibility(0);
        snsUploadV2SayFooter.post(new ou(snsUploadV2SayFooter));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadV2SayFooter$showSmileyPanel$1");
    }
}
