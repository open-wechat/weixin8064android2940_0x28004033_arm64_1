package lv3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes12.dex */
public final class a implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ EdgeAlphaFrameLayout f300876d;

    public a(EdgeAlphaFrameLayout edgeAlphaFrameLayout) {
        this.f300876d = edgeAlphaFrameLayout;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        SnsMethodCalculate.markStartTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout$2");
        EdgeAlphaFrameLayout edgeAlphaFrameLayout = this.f300876d;
        int i36 = EdgeAlphaFrameLayout.f153708v;
        SnsMethodCalculate.markStartTimeMs("access$getLColor$p", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        float f16 = edgeAlphaFrameLayout.f153711f;
        SnsMethodCalculate.markEndTimeMs("access$getLColor$p", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        SnsMethodCalculate.markStartTimeMs("access$getLAlpha$p", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        EdgeAlphaFrameLayout edgeAlphaFrameLayout2 = this.f300876d;
        float f17 = edgeAlphaFrameLayout2.f153712g;
        SnsMethodCalculate.markEndTimeMs("access$getLAlpha$p", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        SnsMethodCalculate.markStartTimeMs("access$getTColor$p", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        float f18 = edgeAlphaFrameLayout2.f153713h;
        SnsMethodCalculate.markEndTimeMs("access$getTColor$p", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        SnsMethodCalculate.markStartTimeMs("access$getTAlpha$p", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        float f19 = edgeAlphaFrameLayout2.f153714i;
        SnsMethodCalculate.markEndTimeMs("access$getTAlpha$p", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        SnsMethodCalculate.markStartTimeMs("access$getRColor$p", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        float f26 = edgeAlphaFrameLayout2.f153715m;
        SnsMethodCalculate.markEndTimeMs("access$getRColor$p", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        SnsMethodCalculate.markStartTimeMs("access$getRAlpha$p", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        float f27 = edgeAlphaFrameLayout2.f153716n;
        SnsMethodCalculate.markEndTimeMs("access$getRAlpha$p", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        SnsMethodCalculate.markStartTimeMs("access$getBColor$p", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        float f28 = edgeAlphaFrameLayout2.f153717o;
        SnsMethodCalculate.markEndTimeMs("access$getBColor$p", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        SnsMethodCalculate.markStartTimeMs("access$getBAlpha$p", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        float f29 = edgeAlphaFrameLayout2.f153718p;
        SnsMethodCalculate.markEndTimeMs("access$getBAlpha$p", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout");
        edgeAlphaFrameLayout.a(f16, f17, f18, f19, f26, f27, f28, f29);
        SnsMethodCalculate.markEndTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout$2");
    }
}
