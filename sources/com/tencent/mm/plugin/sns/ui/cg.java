package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class cg implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsCommentUI f158307d;

    public cg(SnsCommentUI snsCommentUI) {
        this.f158307d = snsCommentUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$2");
        int i16 = SnsCommentUI.f157382p;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        SnsCommentUI snsCommentUI = this.f158307d;
        int i17 = snsCommentUI.f157386h;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        if (i17 == 0) {
            ho.c.l();
        }
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        int i18 = snsCommentUI.f157386h;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        int iM = i18 == 2 ? 200 : ho.c.m();
        d55.h hVarG = d55.h.g(SnsCommentUI.K6(snsCommentUI));
        hVarG.f1004f = 0;
        hVarG.f1003e = iM;
        hVarG.f999a = true;
        hVarG.d(new bg(this));
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$2");
        return false;
    }
}
