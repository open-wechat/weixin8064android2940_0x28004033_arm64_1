package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.text.Spanned;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Spanned f155418d;

    /* renamed from: e */
    public final /* synthetic */ e9 f155419e;

    public d9(e9 e9Var, Spanned spanned) {
        this.f155419e = e9Var;
        this.f155418d = spanned;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent$1$1$1$2");
        i9.L(this.f155419e.f155439a.f155453a.f155505f).setText(this.f155418d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent$1$1$1$2");
    }
}
