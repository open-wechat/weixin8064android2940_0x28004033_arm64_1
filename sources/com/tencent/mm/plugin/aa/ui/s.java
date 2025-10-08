package com.tencent.mm.plugin.aa.ui;

import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.GroupPayPfClickReportStruct;

/* loaded from: classes7.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AAImagPreviewUI f68577d;

    public s(AAImagPreviewUI aAImagPreviewUI) {
        this.f68577d = aAImagPreviewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        AAImagPreviewUI aAImagPreviewUI = this.f68577d;
        if (com.tencent.mm.vfs.w6.k(aAImagPreviewUI.f68253h)) {
            String str = mt4.c.d() + "img_" + rj.k.e(aAImagPreviewUI.f68253h) + System.currentTimeMillis() + ResourcesUtils.JPG;
            com.tencent.mm.vfs.w6.c(aAImagPreviewUI.f68253h, str);
            mt4.c.f(str, aAImagPreviewUI.getContext());
            co.a.makeText(aAImagPreviewUI.getContext(), aAImagPreviewUI.getContext().getString(R.string.frx, mt4.c.d()), 1).show();
            if (aAImagPreviewUI.f68251f == 2) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 4, 13, Integer.valueOf(aAImagPreviewUI.f68261s));
            }
        } else {
            co.a.makeText(aAImagPreviewUI.getContext(), aAImagPreviewUI.getContext().getString(R.string.gaa), 1).show();
        }
        GroupPayPfClickReportStruct groupPayPfClickReportStruct = new GroupPayPfClickReportStruct();
        groupPayPfClickReportStruct.f55559d = 15;
        groupPayPfClickReportStruct.k();
    }
}
