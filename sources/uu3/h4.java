package uu3;

import android.R;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes4.dex */
public final class h4 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f375815d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f375816e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f375817f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f375818g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f375819h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f375820i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f375821m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f375822n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f375823o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f375824p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f375825q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f375826r;

    public h4(View view, int i16, int i17, Map map, int i18, int i19, int i26, int i27, int i28, int i29, int i36, int i37) {
        this.f375815d = view;
        this.f375816e = i16;
        this.f375817f = i17;
        this.f375818g = map;
        this.f375819h = i18;
        this.f375820i = i19;
        this.f375821m = i26;
        this.f375822n = i27;
        this.f375823o = i28;
        this.f375824p = i29;
        this.f375825q = i36;
        this.f375826r = i37;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator value) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils$processColorAnimation$1");
        kotlin.jvm.internal.o.g(value, "value");
        SnsMethodCalculate.markStartTimeMs("beginSectionNoLog", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        SnsMethodCalculate.markEndTimeMs("beginSectionNoLog", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        Object animatedValue = value.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        p4 p4Var = p4.f375976a;
        View view = this.f375815d;
        if (!p4Var.c(view)) {
            TextView textView = view instanceof TextView ? (TextView) view : null;
            if (textView != null) {
                textView.setTextColor(this.f375816e);
            }
            view.setBackground(new ColorDrawable(this.f375817f));
            com.tencent.mm.sdk.platformtools.m2.j("DynamicView.Utils", " currentView.getColorEnable  false ~", null);
            SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils$processColorAnimation$1");
            return;
        }
        boolean z16 = view instanceof TextView;
        Map map = this.f375818g;
        if (z16 && (map.containsKey("color") || map.containsKey("hover-color"))) {
            float f17 = fFloatValue / 100.0f;
            ((TextView) view).setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new int[]{x3.b.c(this.f375821m, this.f375822n, f17), x3.b.c(this.f375819h, this.f375820i, f17)}));
        }
        if (map.containsKey("background-color") || map.containsKey("hover-background-color")) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            float f18 = fFloatValue / 100.0f;
            int iC = x3.b.c(this.f375823o, this.f375824p, f18);
            ColorDrawable colorDrawable = new ColorDrawable(x3.b.c(this.f375825q, this.f375826r, f18));
            ColorDrawable colorDrawable2 = new ColorDrawable(iC);
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, colorDrawable);
            stateListDrawable.addState(new int[0], colorDrawable2);
            if (view != null) {
                view.setBackground(stateListDrawable);
            }
        }
        SnsMethodCalculate.markStartTimeMs("endSectionNoLog", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        SnsMethodCalculate.markEndTimeMs("endSectionNoLog", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils$processColorAnimation$1");
    }
}
