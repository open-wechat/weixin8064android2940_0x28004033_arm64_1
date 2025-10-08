package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class a4 extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 {

    /* renamed from: s, reason: collision with root package name */
    public final js3.e0 f153023s;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f153024t;

    public a4(Context context, js3.e0 e0Var, ViewGroup viewGroup) {
        super(context, e0Var, viewGroup);
        this.f153023s = e0Var;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void D() {
        SnsMethodCalculate.markStartTimeMs("setPadding", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSeparatorComponent");
        if (this.f155313n == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingSeparatorComponent", "setPadding but contentView is null", null);
        }
        ViewGroup.LayoutParams layoutParams = this.f155313n.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            nx3.d0 d0Var = this.f155307e;
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins((int) d0Var.f315128h, (int) d0Var.f315126f, (int) d0Var.f315129i, (int) d0Var.f315127g);
        }
        this.f155313n.setLayoutParams(layoutParams);
        SnsMethodCalculate.markEndTimeMs("setPadding", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSeparatorComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public View i() {
        SnsMethodCalculate.markStartTimeMs("customLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSeparatorComponent");
        FrameLayout frameLayout = new FrameLayout(this.f155306d);
        this.f153024t = frameLayout;
        SnsMethodCalculate.markEndTimeMs("customLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSeparatorComponent");
        return frameLayout;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSeparatorComponent");
        if (this.f153024t == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingSeparatorComponent", "fillItem but layout is null", null);
            SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSeparatorComponent");
            return;
        }
        js3.e0 e0Var = this.f153023s;
        if (e0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingSeparatorComponent", "fillItem but info is null", null);
        }
        try {
            this.f153024t.setBackgroundColor(Color.parseColor(e0Var.F));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingSeparatorComponent", "fillItem but exp is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSeparatorComponent");
    }
}
