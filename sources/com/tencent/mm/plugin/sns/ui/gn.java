package com.tencent.mm.plugin.sns.ui;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class gn implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ SnsSightPlayerUI f158648d;

    public gn(SnsSightPlayerUI snsSightPlayerUI) {
        this.f158648d = snsSightPlayerUI;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$11");
        SnsSightPlayerUI snsSightPlayerUI = this.f158648d;
        snsSightPlayerUI.f157601u.getViewTreeObserver().removeOnPreDrawListener(this);
        com.tencent.mm.ui.tools.n3 n3Var = snsSightPlayerUI.K;
        ViewGroup viewGroup = snsSightPlayerUI.f157601u;
        SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        ImageView imageView = snsSightPlayerUI.F;
        SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        n3Var.c(viewGroup, imageView, null);
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$11");
        return true;
    }
}
