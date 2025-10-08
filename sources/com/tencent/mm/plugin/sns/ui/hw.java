package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class hw implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsWsFoldDetailUI f158725d;

    public hw(SnsWsFoldDetailUI snsWsFoldDetailUI) {
        this.f158725d = snsWsFoldDetailUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI$7");
        g4Var.f(1, this.f158725d.getString(R.string.f46478x1));
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI$7");
    }
}
