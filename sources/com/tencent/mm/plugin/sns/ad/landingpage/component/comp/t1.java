package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class t1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2 f153221d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f153222e;

    public t1(g2 g2Var, kotlin.jvm.internal.h0 h0Var) {
        this.f153221d = g2Var;
        this.f153222e = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$mOnBulletCommentClickListener$1$onClick$1$onCallback$1$1");
        g2.O(this.f153221d, (TextView) this.f153222e.f292782d, true);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$mOnBulletCommentClickListener$1$onClick$1$onCallback$1$1");
    }
}
