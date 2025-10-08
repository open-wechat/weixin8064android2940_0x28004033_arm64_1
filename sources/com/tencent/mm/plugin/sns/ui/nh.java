package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class nh implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ph f160029d;

    public nh(ph phVar) {
        this.f160029d = phVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager$showMenuForOCRTranslateResult$1");
        g4Var.clear();
        ph phVar = this.f160029d;
        g4Var.g(1, is4.a.r(phVar.a(), R.string.lwe), R.raw.translate_off_regular);
        g4Var.g(2, is4.a.r(phVar.a(), R.string.lwf), R.raw.language_transfer_regular);
        g4Var.g(3, is4.a.r(phVar.a(), R.string.lwh), R.raw.icons_outlined_feedback_error);
        g4Var.g(4, is4.a.r(phVar.a(), R.string.lwi), R.raw.icons_outlined_download);
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager$showMenuForOCRTranslateResult$1");
    }
}
