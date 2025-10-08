package com.tencent.mm.plugin.aa.ui;

import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.GroupPayPfClickReportStruct;

/* loaded from: classes7.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AAImagPreviewUI f68588d;

    public t(AAImagPreviewUI aAImagPreviewUI) {
        this.f68588d = aAImagPreviewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        AAImagPreviewUI aAImagPreviewUI = this.f68588d;
        co.a.makeText(aAImagPreviewUI.getContext(), aAImagPreviewUI.getContext().getString(R.string.gab), 1).show();
        GroupPayPfClickReportStruct groupPayPfClickReportStruct = new GroupPayPfClickReportStruct();
        groupPayPfClickReportStruct.f55559d = 15;
        groupPayPfClickReportStruct.k();
    }
}
