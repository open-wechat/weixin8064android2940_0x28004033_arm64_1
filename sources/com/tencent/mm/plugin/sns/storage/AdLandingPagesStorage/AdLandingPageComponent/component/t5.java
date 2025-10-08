package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes4.dex */
public class t5 extends a2 {

    /* renamed from: s, reason: collision with root package name */
    public FrameLayout f155774s;

    /* renamed from: t, reason: collision with root package name */
    public MMWebView f155775t;

    public t5(Context context, nx3.s0 s0Var, ViewGroup viewGroup) {
        super(context, s0Var, viewGroup);
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageH5Component");
        this.f155774s = (FrameLayout) this.f155313n;
        MMWebView mMWebViewA = y45.d2.a(this.f155306d);
        this.f155775t = mMWebViewA;
        this.f155774s.addView(mMWebViewA);
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageH5Component");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public View i() {
        SnsMethodCalculate.markStartTimeMs("customLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageH5Component");
        FrameLayout frameLayout = new FrameLayout(this.f155306d);
        SnsMethodCalculate.markEndTimeMs("customLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageH5Component");
        return frameLayout;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageH5Component");
        this.f155775t.setVerticalScrollBarEnabled(false);
        this.f155775t.setHorizontalScrollBarEnabled(false);
        this.f155775t.getSettings().E(true);
        MMWebView mMWebView = this.f155775t;
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageH5Component");
        nx3.s0 s0Var = (nx3.s0) this.f155307e;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageH5Component");
        mMWebView.loadUrl(s0Var.F);
        this.f155775t.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f155775t.setVisibility(0);
        FrameLayout frameLayout = this.f155774s;
        int paddingLeft = frameLayout.getPaddingLeft();
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageH5Component");
        nx3.s0 s0Var2 = (nx3.s0) this.f155307e;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageH5Component");
        int i16 = (int) s0Var2.f315126f;
        int paddingRight = this.f155774s.getPaddingRight();
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageH5Component");
        nx3.s0 s0Var3 = (nx3.s0) this.f155307e;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageH5Component");
        frameLayout.setPadding(paddingLeft, i16, paddingRight, (int) s0Var3.f315127g);
        this.f155774s.setLayoutParams(new LinearLayout.LayoutParams(this.f155315p, this.f155316q));
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageH5Component");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageH5Component");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageH5Component");
        return Integer.MAX_VALUE;
    }
}
