package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class x0 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f153250d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f153251e;

    public x0(e1 e1Var, View view) {
        this.f153251e = e1Var;
        this.f153250d = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        int height;
        int width;
        int width2;
        int height2;
        e1 e1Var = this.f153251e;
        SnsMethodCalculate.markStartTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent$4");
        try {
            height = view.getHeight();
            width = view.getWidth();
            width2 = e1Var.f153066z.getWidth();
            height2 = e1Var.f153066z.getHeight();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingGeneralVideoComponent", "onLayoutChange, exp=" + e16.toString(), null);
        }
        if (width > 1 && height > 1 && width2 != 0 && height2 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingGeneralVideoComponent", "onLayoutChange, video.w=" + view.getWidth() + ", h=" + view.getHeight() + ", container.w=" + width2 + ", h=" + height2 + ", container.padding=" + pw3.l0.F(e1Var.f153066z), null);
            ImageView thumbView = e1Var.A.getThumbView();
            if (thumbView != null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, height);
                layoutParams.addRule(13);
                thumbView.setLayoutParams(layoutParams);
            }
            View view2 = this.f153250d;
            if (height == height2) {
                view2.removeOnLayoutChangeListener(this);
                SnsMethodCalculate.markEndTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent$4");
                return;
            }
            if (height >= width && height2 >= width2 && Math.abs(height - height2) <= 2) {
                ViewGroup.LayoutParams layoutParams2 = e1Var.f153066z.getLayoutParams();
                layoutParams2.height = height;
                e1Var.f153066z.setLayoutParams(layoutParams2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingGeneralVideoComponent", "onLayoutChange, reset VideoContainer.height", null);
            }
            view2.removeOnLayoutChangeListener(this);
            SnsMethodCalculate.markEndTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent$4");
            return;
        }
        SnsMethodCalculate.markEndTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent$4");
    }
}
