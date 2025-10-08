package uu3;

import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class e3 {

    /* renamed from: a, reason: collision with root package name */
    public int f375763a;

    /* renamed from: b, reason: collision with root package name */
    public int f375764b;

    /* renamed from: c, reason: collision with root package name */
    public int f375765c;

    /* renamed from: d, reason: collision with root package name */
    public int f375766d;

    /* renamed from: e, reason: collision with root package name */
    public int f375767e;

    /* renamed from: f, reason: collision with root package name */
    public int f375768f;

    /* renamed from: g, reason: collision with root package name */
    public int f375769g;

    /* renamed from: h, reason: collision with root package name */
    public int f375770h;

    /* renamed from: i, reason: collision with root package name */
    public float f375771i;

    /* renamed from: j, reason: collision with root package name */
    public float f375772j;

    /* renamed from: n, reason: collision with root package name */
    public float f375776n;

    /* renamed from: o, reason: collision with root package name */
    public float f375777o;

    /* renamed from: q, reason: collision with root package name */
    public int f375779q;

    /* renamed from: r, reason: collision with root package name */
    public int f375780r;

    /* renamed from: k, reason: collision with root package name */
    public int f375773k = -2;

    /* renamed from: l, reason: collision with root package name */
    public int f375774l = -2;

    /* renamed from: m, reason: collision with root package name */
    public int f375775m = 1;

    /* renamed from: p, reason: collision with root package name */
    public float f375778p = -1.0f;

    /* renamed from: s, reason: collision with root package name */
    public int f375781s = 16777215;

    /* renamed from: t, reason: collision with root package name */
    public int f375782t = 16777215;

    public final int a() {
        SnsMethodCalculate.markStartTimeMs("getH", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        int i16 = this.f375774l;
        SnsMethodCalculate.markEndTimeMs("getH", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        return i16;
    }

    public final int b() {
        SnsMethodCalculate.markStartTimeMs("getMMinHeight", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        int i16 = this.f375780r;
        SnsMethodCalculate.markEndTimeMs("getMMinHeight", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        return i16;
    }

    public final int c() {
        SnsMethodCalculate.markStartTimeMs("getMMinWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        int i16 = this.f375779q;
        SnsMethodCalculate.markEndTimeMs("getMMinWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        return i16;
    }

    public final int d() {
        SnsMethodCalculate.markStartTimeMs("getPaddingBottom", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        int i16 = this.f375767e;
        SnsMethodCalculate.markEndTimeMs("getPaddingBottom", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        return i16;
    }

    public final int e() {
        SnsMethodCalculate.markStartTimeMs("getPaddingLeft", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        int i16 = this.f375770h;
        SnsMethodCalculate.markEndTimeMs("getPaddingLeft", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        return i16;
    }

    public final int f() {
        SnsMethodCalculate.markStartTimeMs("getPaddingRight", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        int i16 = this.f375769g;
        SnsMethodCalculate.markEndTimeMs("getPaddingRight", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        return i16;
    }

    public final int g() {
        SnsMethodCalculate.markStartTimeMs("getPaddingTop", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        int i16 = this.f375768f;
        SnsMethodCalculate.markEndTimeMs("getPaddingTop", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        return i16;
    }

    public final int h() {
        SnsMethodCalculate.markStartTimeMs("getW", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        int i16 = this.f375773k;
        SnsMethodCalculate.markEndTimeMs("getW", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        return i16;
    }

    public final void i(int i16) {
        SnsMethodCalculate.markStartTimeMs("setH", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        this.f375774l = i16;
        SnsMethodCalculate.markEndTimeMs("setH", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
    }

    public final void j(int i16) {
        SnsMethodCalculate.markStartTimeMs("setW", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        this.f375773k = i16;
        SnsMethodCalculate.markEndTimeMs("setW", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
    }

    public final ViewGroup.MarginLayoutParams k() {
        SnsMethodCalculate.markStartTimeMs("toMarginLayoutParams", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(this.f375773k, this.f375774l);
        marginLayoutParams.leftMargin = this.f375766d;
        marginLayoutParams.rightMargin = this.f375765c;
        marginLayoutParams.topMargin = this.f375764b;
        marginLayoutParams.bottomMargin = this.f375763a;
        SnsMethodCalculate.markEndTimeMs("toMarginLayoutParams", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        return marginLayoutParams;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        String str = "LayoutParamsInfo(marginBottom=" + this.f375763a + ", marginTop=" + this.f375764b + ", marginRight=" + this.f375765c + ", marginLeft=" + this.f375766d + ", paddingBottom=" + this.f375767e + ", paddingTop=" + this.f375768f + ", paddingRight=" + this.f375769g + ", paddingLeft=" + this.f375770h + ", w=" + this.f375773k + ", h=" + this.f375774l + ", mOrder=" + this.f375775m + ", mFlexGrow=" + this.f375776n + ", mFlexShrink=" + this.f375777o + ", mAlignSelf=-1, mFlexBasisPercent=" + this.f375778p + ", mMinWidth=" + this.f375779q + ", mMinHeight=" + this.f375780r + ", mMaxWidth=" + this.f375781s + ", mMaxHeight=" + this.f375782t + ", mWrapBefore=false)";
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
        return str;
    }
}
