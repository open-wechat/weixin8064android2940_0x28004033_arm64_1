package com.tencent.mm.plugin.sns.ad.widget.adpag;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class i implements com.tencent.mm.plugin.sns.ui.widget.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f153573a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f153574b;

    public i(y yVar, View view) {
        this.f153573a = yVar;
        this.f153574b = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.sns.ui.widget.f
    public void a(boolean z16, Object obj, Object obj2) {
        String str;
        Context context;
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$adjustContentContainerLayout$1");
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$adjustContentContainerLayout$1");
        y yVar = this.f153573a;
        String strJ = yVar.j();
        View view = this.f153574b;
        try {
            SnsMethodCalculate.markStartTimeMs("access$getMContext$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
            context = yVar.F;
            SnsMethodCalculate.markEndTimeMs("access$getMContext$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        } catch (Throwable th6) {
            th = th6;
            obj = strJ;
        }
        try {
        } catch (Throwable th7) {
            th = th7;
            str = strJ;
            pw3.p.c(str, th);
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$adjustContentContainerLayout$1");
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$adjustContentContainerLayout$1");
        }
        if (context == null || y.y(yVar) == null) {
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$adjustContentContainerLayout$1");
        } else {
            a aVarX = y.x(yVar);
            try {
            } catch (Throwable th8) {
                th = th8;
                str = obj;
                pw3.p.c(str, th);
                SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$adjustContentContainerLayout$1");
                SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$adjustContentContainerLayout$1");
            }
            if (aVarX != null) {
                int i16 = aVarX.f153561a;
                a aVarX2 = y.x(yVar);
                if (aVarX2 != null) {
                    int i17 = aVarX2.f153562b;
                    a aVarX3 = y.x(yVar);
                    if (aVarX3 != null) {
                        int i18 = aVarX3.f153563c;
                        SnsMethodCalculate.markStartTimeMs("access$getMAvailableWidth$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                        float f16 = yVar.E;
                        SnsMethodCalculate.markEndTimeMs("access$getMAvailableWidth$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                        int i19 = (int) f16;
                        if (i16 <= 0) {
                            m2.e(yVar.j(), "containerWidth <= 0", null);
                            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$adjustContentContainerLayout$1");
                        } else {
                            int i26 = (i17 * i19) / i16;
                            int i27 = (i19 * 8) / i16;
                            int i28 = (i18 * i19) / i16;
                            int[] iArr = new int[2];
                            view.getLocationOnScreen(iArr);
                            int[] iArr2 = new int[2];
                            LinearLayout linearLayoutY = y.y(yVar);
                            if (linearLayoutY != null) {
                                linearLayoutY.getLocationOnScreen(iArr2);
                            }
                            LinearLayout linearLayoutY2 = y.y(yVar);
                            kotlin.jvm.internal.o.d(linearLayoutY2);
                            int height = linearLayoutY2.getHeight() + iArr2[1];
                            int i29 = (((height + i27) + i28) - iArr[1]) - i26;
                            int i36 = iArr2[0] - iArr[0];
                            m2.j(yVar.j(), "adjustContentContainerLayout, imagesKeeperLayoutBottomOffset is " + height + ", realBottomMarginOffset is " + i27 + ", realBottomBarOffset is " + i28, null);
                            FrameLayout frameLayoutA = y.A(yVar);
                            ViewGroup.LayoutParams layoutParams = frameLayoutA != null ? frameLayoutA.getLayoutParams() : null;
                            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                            if (marginLayoutParams != null) {
                                marginLayoutParams.width = i19;
                                marginLayoutParams.height = i26;
                                marginLayoutParams.leftMargin = i36;
                                marginLayoutParams.topMargin = i29;
                            }
                            FrameLayout frameLayoutA2 = y.A(yVar);
                            if (frameLayoutA2 != null) {
                                frameLayoutA2.setVisibility(0);
                            }
                            FrameLayout frameLayoutA3 = y.A(yVar);
                            if (frameLayoutA3 != null) {
                                frameLayoutA3.requestLayout();
                            }
                            SnsMethodCalculate.markStartTimeMs("access$getMSnsAdGeneralPAGSpaceView$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                            FrameLayout frameLayout = yVar.B;
                            SnsMethodCalculate.markEndTimeMs("access$getMSnsAdGeneralPAGSpaceView$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                            ViewGroup.LayoutParams layoutParams2 = frameLayout != null ? frameLayout.getLayoutParams() : null;
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                            if (marginLayoutParams2 != null) {
                                marginLayoutParams2.width = i19;
                                marginLayoutParams2.height = i28;
                                marginLayoutParams2.topMargin = i27;
                                SnsMethodCalculate.markStartTimeMs("access$getMContext$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                                Context context2 = yVar.F;
                                SnsMethodCalculate.markEndTimeMs("access$getMContext$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                                marginLayoutParams2.bottomMargin = is4.a.b(context2, 5);
                            }
                            SnsMethodCalculate.markStartTimeMs("access$getMSnsAdGeneralPAGSpaceView$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                            FrameLayout frameLayout2 = yVar.B;
                            SnsMethodCalculate.markEndTimeMs("access$getMSnsAdGeneralPAGSpaceView$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                            if (frameLayout2 != null) {
                                frameLayout2.requestLayout();
                            }
                            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$adjustContentContainerLayout$1");
                        }
                    } else {
                        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$adjustContentContainerLayout$1");
                    }
                } else {
                    SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$adjustContentContainerLayout$1");
                }
            } else {
                SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$adjustContentContainerLayout$1");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$adjustContentContainerLayout$1");
    }
}
