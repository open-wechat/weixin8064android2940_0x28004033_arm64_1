package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;

/* loaded from: classes4.dex */
public final class ou implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsUploadV2SayFooter f160156d;

    public ou(SnsUploadV2SayFooter snsUploadV2SayFooter) {
        this.f160156d = snsUploadV2SayFooter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadV2SayFooter$showSmileyPanel$1$1");
        SnsUploadV2SayFooter snsUploadV2SayFooter = this.f160156d;
        int height = snsUploadV2SayFooter.getHeight();
        SnsMethodCalculate.markStartTimeMs("access$getSmileyPanel$p$s527954705", "com.tencent.mm.plugin.sns.ui.SnsUploadV2SayFooter");
        ChatFooterPanel chatFooterPanel = snsUploadV2SayFooter.f160917g;
        SnsMethodCalculate.markEndTimeMs("access$getSmileyPanel$p$s527954705", "com.tencent.mm.plugin.sns.ui.SnsUploadV2SayFooter");
        if (height < chatFooterPanel.getHeight()) {
            snsUploadV2SayFooter.requestLayout();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadV2SayFooter$showSmileyPanel$1$1");
    }
}
