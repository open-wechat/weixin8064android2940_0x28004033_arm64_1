package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class v3 extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 {

    /* renamed from: w, reason: collision with root package name */
    public static final s3 f153239w = new s3(null);

    /* renamed from: s, reason: collision with root package name */
    public final nx3.h0 f153240s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f153241t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f153242u;

    /* renamed from: v, reason: collision with root package name */
    public int f153243v;

    public v3(Context context, nx3.h0 h0Var, ViewGroup viewGroup) {
        super(context, h0Var, viewGroup);
        this.f153240s = h0Var;
        this.f153241t = oh5.h.a(new t3(this));
        this.f153242u = oh5.h.a(new u3(this));
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void D() {
        SnsMethodCalculate.markStartTimeMs("setPadding", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
        View view = this.f155313n;
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            nx3.h0 h0Var = this.f153240s;
            marginLayoutParams.leftMargin = h0Var != null ? (int) h0Var.f315128h : 0;
            marginLayoutParams.topMargin = h0Var != null ? (int) h0Var.f315126f : 0;
            marginLayoutParams.rightMargin = h0Var != null ? (int) h0Var.f315129i : 0;
            marginLayoutParams.bottomMargin = h0Var != null ? (int) h0Var.f315127g : 0;
        }
        SnsMethodCalculate.markEndTimeMs("setPadding", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
    }

    public final TextView L() {
        SnsMethodCalculate.markStartTimeMs("getMTextView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
        TextView textView = (TextView) ((oh5.n) this.f153242u).getValue();
        SnsMethodCalculate.markEndTimeMs("getMTextView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
        return textView;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0103 A[Catch: all -> 0x018f, TryCatch #0 {all -> 0x018f, blocks: (B:3:0x0008, B:7:0x0019, B:10:0x0022, B:11:0x002c, B:13:0x0033, B:15:0x0039, B:73:0x0145, B:75:0x014b, B:78:0x0152, B:83:0x0164, B:90:0x0179, B:93:0x017f, B:94:0x0182, B:34:0x007f, B:36:0x0083, B:38:0x008f, B:39:0x0092, B:41:0x0096, B:43:0x009c, B:45:0x00af, B:47:0x00bb, B:49:0x00c3, B:51:0x00cf, B:59:0x00ef, B:61:0x00ff, B:63:0x0103, B:65:0x0109, B:67:0x0117, B:68:0x0121, B:70:0x0128, B:72:0x012e, B:54:0x00dc, B:57:0x00e4, B:27:0x0065, B:29:0x006b, B:31:0x006f, B:33:0x007b, B:18:0x0048, B:20:0x004e, B:22:0x0052, B:24:0x005e), top: B:100:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0117 A[Catch: all -> 0x018f, TryCatch #0 {all -> 0x018f, blocks: (B:3:0x0008, B:7:0x0019, B:10:0x0022, B:11:0x002c, B:13:0x0033, B:15:0x0039, B:73:0x0145, B:75:0x014b, B:78:0x0152, B:83:0x0164, B:90:0x0179, B:93:0x017f, B:94:0x0182, B:34:0x007f, B:36:0x0083, B:38:0x008f, B:39:0x0092, B:41:0x0096, B:43:0x009c, B:45:0x00af, B:47:0x00bb, B:49:0x00c3, B:51:0x00cf, B:59:0x00ef, B:61:0x00ff, B:63:0x0103, B:65:0x0109, B:67:0x0117, B:68:0x0121, B:70:0x0128, B:72:0x012e, B:54:0x00dc, B:57:0x00e4, B:27:0x0065, B:29:0x006b, B:31:0x006f, B:33:0x007b, B:18:0x0048, B:20:0x004e, B:22:0x0052, B:24:0x005e), top: B:100:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0128 A[Catch: all -> 0x018f, TryCatch #0 {all -> 0x018f, blocks: (B:3:0x0008, B:7:0x0019, B:10:0x0022, B:11:0x002c, B:13:0x0033, B:15:0x0039, B:73:0x0145, B:75:0x014b, B:78:0x0152, B:83:0x0164, B:90:0x0179, B:93:0x017f, B:94:0x0182, B:34:0x007f, B:36:0x0083, B:38:0x008f, B:39:0x0092, B:41:0x0096, B:43:0x009c, B:45:0x00af, B:47:0x00bb, B:49:0x00c3, B:51:0x00cf, B:59:0x00ef, B:61:0x00ff, B:63:0x0103, B:65:0x0109, B:67:0x0117, B:68:0x0121, B:70:0x0128, B:72:0x012e, B:54:0x00dc, B:57:0x00e4, B:27:0x0065, B:29:0x006b, B:31:0x006f, B:33:0x007b, B:18:0x0048, B:20:0x004e, B:22:0x0052, B:24:0x005e), top: B:100:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void N(java.lang.Integer r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.v3.N(java.lang.Integer, java.lang.String):void");
    }

    public final void O(int i16) {
        SnsMethodCalculate.markStartTimeMs("setClickSource", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
        this.f153243v = i16;
        SnsMethodCalculate.markEndTimeMs("setClickSource", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
    }

    public final void P(boolean z16, boolean z17) {
        ObjectAnimator objectAnimatorOfFloat;
        SnsMethodCalculate.markStartTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
        View view = this.f155313n;
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingRandomPickCardTitleComp", "setVisibility, visible is " + z16 + ", withAnim is " + z17, null);
        if (z17) {
            if (z16) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 1.0f);
                objectAnimatorOfFloat.setDuration(150L);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 0.0f);
                objectAnimatorOfFloat.setDuration(200L);
            }
            objectAnimatorOfFloat.start();
        } else {
            float f16 = z16 ? 1.0f : 0.0f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(f16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingRandomPickCardTitleComp", "setVisibility", "(ZZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingRandomPickCardTitleComp", "setVisibility", "(ZZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        float f16;
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
        super.j();
        TextView textViewL = L();
        if (textViewL != null) {
            textViewL.setGravity(17);
        }
        TextView textViewL2 = L();
        if (textViewL2 != null) {
            textViewL2.setIncludeFontPadding(false);
        }
        SnsMethodCalculate.markStartTimeMs("getMTextLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f153241t).getValue();
        SnsMethodCalculate.markEndTimeMs("getMTextLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
        ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.addRule(12, -1);
        }
        TextView textViewL3 = L();
        oj.o0(textViewL3 != null ? textViewL3.getPaint() : null, 0.8f);
        TextView textViewL4 = L();
        if (textViewL4 != null) {
            nx3.h0 h0Var = this.f153240s;
            if (h0Var != null) {
                SnsMethodCalculate.markStartTimeMs("getTextSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                f16 = h0Var.P;
                SnsMethodCalculate.markEndTimeMs("getTextSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
            } else {
                f16 = 0.0f;
            }
            textViewL4.setTextSize(0, f16);
        }
        TextView textViewL5 = L();
        if (textViewL5 != null) {
            textViewL5.setShadowLayer(5.0f, 0.0f, 5.0f, Color.parseColor("#4D000000"));
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
        return R.layout.f45491cq0;
    }
}
