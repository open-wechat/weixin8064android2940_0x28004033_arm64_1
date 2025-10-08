package iv3;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class n4 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdSocialAttitudeView f272913d;

    public n4(AdSocialAttitudeView adSocialAttitudeView) {
        this.f272913d = adSocialAttitudeView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        String str;
        String str2;
        String str3;
        int i16;
        int i17;
        int width;
        int i18;
        float f16;
        AdSocialAttitudeView adSocialAttitudeView = this.f272913d;
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$8");
        try {
            adSocialAttitudeView.getViewTreeObserver().removeOnPreDrawListener(this);
            int i19 = AdSocialAttitudeView.f153652w1;
            SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            int i26 = adSocialAttitudeView.f153677v;
            SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            try {
                if (i26 == 0) {
                    try {
                        int width2 = AdSocialAttitudeView.c(adSocialAttitudeView).getWidth();
                        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                        str3 = "onPreDraw";
                        LinearLayout linearLayout = adSocialAttitudeView.f153682y;
                        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                        int width3 = width2 - linearLayout.getWidth();
                        SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                        i16 = width3;
                        i17 = adSocialAttitudeView.F;
                        SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    } catch (Throwable th6) {
                        th = th6;
                        str3 = "onPreDraw";
                        str2 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$8";
                        str = str3;
                        com.tencent.mm.sdk.platformtools.m2.e(AdSocialAttitudeView.a(adSocialAttitudeView), th.toString(), null);
                        SnsMethodCalculate.markEndTimeMs(str, str2);
                        return false;
                    }
                } else {
                    str3 = "onPreDraw";
                    int width4 = AdSocialAttitudeView.c(adSocialAttitudeView).getWidth();
                    SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    LinearLayout linearLayout2 = adSocialAttitudeView.f153682y;
                    SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    int width5 = width4 - linearLayout2.getWidth();
                    SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    i16 = width5;
                    i17 = adSocialAttitudeView.G;
                    SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                }
                int i27 = i16 - i17;
                String strA = AdSocialAttitudeView.a(adSocialAttitudeView);
                StringBuilder sb6 = new StringBuilder("parentViewGroupWidth is ");
                sb6.append(AdSocialAttitudeView.c(adSocialAttitudeView).getWidth());
                sb6.append(", adSocialLeftViewWidth is ");
                SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                LinearLayout linearLayout3 = adSocialAttitudeView.f153682y;
                SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                sb6.append(linearLayout3.getWidth());
                sb6.append(", remainSpaceWidth is ");
                sb6.append(i27);
                com.tencent.mm.sdk.platformtools.m2.j(strA, sb6.toString(), null);
                SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                FrameLayout frameLayout = adSocialAttitudeView.f153662n;
                SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                int width6 = frameLayout.getWidth();
                SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                ImageView imageView = adSocialAttitudeView.f153664p;
                SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                int width7 = width6 + imageView.getWidth();
                SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                int i28 = adSocialAttitudeView.A;
                SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                int i29 = width7 + i28;
                SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                int i36 = adSocialAttitudeView.B;
                SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                int iMax = i29 + i36 + 1;
                View viewFindViewById = adSocialAttitudeView.findViewById(R.id.q4a);
                if (viewFindViewById != null && viewFindViewById.getWidth() > 0) {
                    iMax = Math.max(iMax, viewFindViewById.getWidth());
                    com.tencent.mm.sdk.platformtools.m2.j(AdSocialAttitudeView.a(adSocialAttitudeView), "contentWidth = " + iMax + "  continuousContent width = " + viewFindViewById.getWidth(), null);
                }
                SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                SnsInfo snsInfo = adSocialAttitudeView.f153675u;
                SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                if (snsInfo != null) {
                    SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    SnsInfo snsInfo2 = adSocialAttitudeView.f153675u;
                    SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    if (snsInfo2.isFireworkCheerAd()) {
                        int iA = bv3.d0.a(32);
                        SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                        ImageView imageView2 = adSocialAttitudeView.f153664p;
                        SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                        int width8 = iA + imageView2.getWidth();
                        SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                        int i37 = adSocialAttitudeView.A;
                        SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                        int i38 = width8 + i37;
                        SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                        int i39 = adSocialAttitudeView.B;
                        SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                        iMax = i38 + i39 + 1;
                    }
                }
                String strA2 = AdSocialAttitudeView.a(adSocialAttitudeView);
                StringBuilder sb7 = new StringBuilder("cheerTextMax is ");
                SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                int i46 = adSocialAttitudeView.A;
                SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                sb7.append(i46);
                sb7.append(", commentTextMax is ");
                SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                int i47 = adSocialAttitudeView.B;
                SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                sb7.append(i47);
                sb7.append(", contentWidth is ");
                sb7.append(iMax);
                com.tencent.mm.sdk.platformtools.m2.j(strA2, sb7.toString(), null);
                int i48 = i27 - iMax;
                String strA3 = AdSocialAttitudeView.a(adSocialAttitudeView);
                StringBuilder sb8 = new StringBuilder("marginWidth is ");
                sb8.append(i48);
                sb8.append(", maxMarginWidth is ");
                SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                int i49 = adSocialAttitudeView.f153653J;
                SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                sb8.append(i49);
                sb8.append(", minMarginWidth is ");
                SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                int i56 = adSocialAttitudeView.L;
                SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                sb8.append(i56);
                sb8.append(", mPreviousLineStatus is ");
                sb8.append(AdSocialAttitudeView.d(adSocialAttitudeView));
                com.tencent.mm.sdk.platformtools.m2.j(strA3, sb8.toString(), null);
                SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                int i57 = adSocialAttitudeView.L;
                SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                if (i48 >= i57) {
                    SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    int i58 = adSocialAttitudeView.f153653J;
                    SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    if (i48 < i58) {
                        float f17 = i48;
                        SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                        int i59 = adSocialAttitudeView.f153653J;
                        SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                        f16 = f17 / i59;
                    } else {
                        f16 = 1.0f;
                    }
                    SnsMethodCalculate.markStartTimeMs("access$2500", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    int i66 = adSocialAttitudeView.C;
                    SnsMethodCalculate.markEndTimeMs("access$2500", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    int i67 = (int) (i66 * f16);
                    SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    int i68 = adSocialAttitudeView.D;
                    SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    int i69 = (int) (i68 * f16);
                    AdSocialAttitudeView.e(adSocialAttitudeView, i67, i69);
                    AdSocialAttitudeView.f(adSocialAttitudeView, false, 0);
                    com.tencent.mm.sdk.platformtools.m2.j(AdSocialAttitudeView.a(adSocialAttitudeView), "marginOuter is " + i67 + ", marginInner is " + i69 + ", rate is " + f16, null);
                    SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    int i76 = adSocialAttitudeView.f153677v;
                    SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    if (i76 == 0) {
                        if (AdSocialAttitudeView.d(adSocialAttitudeView) == 2 || AdSocialAttitudeView.d(adSocialAttitudeView) == 0) {
                            SnsMethodCalculate.markStartTimeMs("access$2902", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                            adSocialAttitudeView.f153660l1 = true;
                            SnsMethodCalculate.markEndTimeMs("access$2902", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                            AdSocialAttitudeView.g(adSocialAttitudeView);
                            SnsMethodCalculate.markStartTimeMs("access$2902", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                            adSocialAttitudeView.f153660l1 = false;
                            SnsMethodCalculate.markEndTimeMs("access$2902", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                            FrameLayout frameLayout2 = (FrameLayout) AdSocialAttitudeView.c(adSocialAttitudeView);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                            layoutParams.gravity = 8388629;
                            frameLayout2.addView(adSocialAttitudeView, layoutParams);
                        } else {
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) adSocialAttitudeView.getLayoutParams();
                            layoutParams2.gravity = 8388629;
                            adSocialAttitudeView.setLayoutParams(layoutParams2);
                        }
                        SnsMethodCalculate.markStartTimeMs("access$2402", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                        adSocialAttitudeView.f153655e = 1;
                        SnsMethodCalculate.markEndTimeMs("access$2402", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    } else {
                        AdSocialAttitudeView.h(adSocialAttitudeView, false);
                    }
                } else {
                    SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    int i77 = adSocialAttitudeView.f153677v;
                    SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    if (i77 == 0) {
                        width = AdSocialAttitudeView.i(adSocialAttitudeView).getWidth();
                        int i78 = 0;
                        while (true) {
                            if (i78 >= AdSocialAttitudeView.i(adSocialAttitudeView).getChildCount()) {
                                i78 = 0;
                                break;
                            }
                            if (AdSocialAttitudeView.i(adSocialAttitudeView).getChildAt(i78).getId() == R.id.afc) {
                                break;
                            }
                            i78++;
                        }
                        if (AdSocialAttitudeView.d(adSocialAttitudeView) == 1 || AdSocialAttitudeView.d(adSocialAttitudeView) == 0) {
                            AdSocialAttitudeView.g(adSocialAttitudeView);
                            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                            SnsMethodCalculate.markStartTimeMs("access$3300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                            int i79 = adSocialAttitudeView.M;
                            SnsMethodCalculate.markEndTimeMs("access$3300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                            layoutParams3.topMargin = i79 / 2;
                            AdSocialAttitudeView.i(adSocialAttitudeView).addView(adSocialAttitudeView, i78 + 1, layoutParams3);
                        } else {
                            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) adSocialAttitudeView.getLayoutParams();
                            SnsMethodCalculate.markStartTimeMs("access$3300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                            int i86 = adSocialAttitudeView.M;
                            SnsMethodCalculate.markEndTimeMs("access$3300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                            layoutParams4.topMargin = i86 / 2;
                            adSocialAttitudeView.setLayoutParams(layoutParams4);
                        }
                        SnsMethodCalculate.markStartTimeMs("access$2402", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                        adSocialAttitudeView.f153655e = 2;
                        SnsMethodCalculate.markEndTimeMs("access$2402", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                        i18 = 1;
                    } else {
                        width = AdSocialAttitudeView.c(adSocialAttitudeView).getWidth();
                        i18 = 1;
                        AdSocialAttitudeView.h(adSocialAttitudeView, true);
                    }
                    int i87 = (width - i18) / 2;
                    SnsMethodCalculate.markStartTimeMs("access$3400", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    int i88 = adSocialAttitudeView.E;
                    SnsMethodCalculate.markEndTimeMs("access$3400", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    int i89 = adSocialAttitudeView.D;
                    SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    AdSocialAttitudeView.e(adSocialAttitudeView, i88, i89);
                    AdSocialAttitudeView.f(adSocialAttitudeView, true, i87);
                }
                SnsMethodCalculate.markStartTimeMs("access$3502", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                adSocialAttitudeView.P = false;
                SnsMethodCalculate.markEndTimeMs("access$3502", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                adSocialAttitudeView.requestLayout();
                SnsMethodCalculate.markStartTimeMs("access$3602", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                adSocialAttitudeView.Q = true;
                SnsMethodCalculate.markEndTimeMs("access$3602", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                SnsMethodCalculate.markEndTimeMs(str3, "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$8");
                return true;
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            str = "onPreDraw";
            str2 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$8";
        }
    }
}
