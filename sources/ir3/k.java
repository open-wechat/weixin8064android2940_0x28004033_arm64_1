package ir3;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import b32.h1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.la;
import com.tencent.mm.plugin.sns.ad.widget.appcompat.AdAppCompatButton;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.progress.RoundProgressBtn;
import com.tencent.thumbplayer.api.TPOptionalID;
import y42.o1;
import y42.t2;

/* loaded from: classes4.dex */
public final class k extends lr3.j {
    public final h1 A;
    public final oh5.g B;
    public LinearLayout C;
    public FrameLayout D;
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;

    public k(Context context, h1 h1Var) {
        super(context);
        this.A = h1Var;
        this.B = oh5.h.a(new h(context));
    }

    @Override // lr3.j
    public int c() {
        SnsMethodCalculate.markStartTimeMs("getDeleteHalfScreenLayoutId", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("getDeleteHalfScreenLayoutId", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        return R.layout.aj8;
    }

    @Override // lr3.j
    public int d() {
        SnsMethodCalculate.markStartTimeMs("getDownloadHalfScreenLayoutId", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("getDownloadHalfScreenLayoutId", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        return R.layout.dff;
    }

    @Override // lr3.j
    public String k() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        return "AdFinderDownloadAppHalfScreenHelper";
    }

    @Override // lr3.j
    public void l() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("hideDownloadHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        h1 h1Var = this.A;
        if (h1Var != null) {
            ((o1) h1Var).f429659a.C3();
        }
        SnsMethodCalculate.markEndTimeMs("hideDownloadHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
    }

    @Override // lr3.j
    public void n(String str) {
        SnsMethodCalculate.markStartTimeMs("openUrl", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        if (x8.K0(str)) {
            k();
            m2.e("AdFinderDownloadAppHalfScreenHelper", "openUrl but url is null", null);
            SnsMethodCalculate.markEndTimeMs("openUrl", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
            return;
        }
        h1 h1Var = this.A;
        if (h1Var != null) {
            kotlin.jvm.internal.o.d(str);
            o1 o1Var = (o1) h1Var;
            t2.f429717a.H(o1Var.f429660b, o1Var.f429661c, str, o1Var.f429662d);
        }
        SnsMethodCalculate.markEndTimeMs("openUrl", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
    }

    @Override // lr3.j
    public void r(int i16) {
        SnsMethodCalculate.markStartTimeMs("setBtnOrProgressBarVisible", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        if (i16 == 0) {
            SnsMethodCalculate.markStartTimeMs("getMRoundProgress", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
            RoundProgressBtn roundProgressBtn = this.f299351d;
            SnsMethodCalculate.markEndTimeMs("getMRoundProgress", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
            if (roundProgressBtn != null) {
                roundProgressBtn.setVisibility(4);
            }
            SnsMethodCalculate.markStartTimeMs("getMDownloadAppBtn", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
            AdAppCompatButton adAppCompatButton = this.f299353f;
            SnsMethodCalculate.markEndTimeMs("getMDownloadAppBtn", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
            if (adAppCompatButton != null) {
                adAppCompatButton.setVisibility(0);
            }
        } else {
            SnsMethodCalculate.markStartTimeMs("getMRoundProgress", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
            RoundProgressBtn roundProgressBtn2 = this.f299351d;
            SnsMethodCalculate.markEndTimeMs("getMRoundProgress", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
            if (roundProgressBtn2 != null) {
                roundProgressBtn2.setVisibility(0);
            }
            SnsMethodCalculate.markStartTimeMs("getMDownloadAppBtn", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
            AdAppCompatButton adAppCompatButton2 = this.f299353f;
            SnsMethodCalculate.markEndTimeMs("getMDownloadAppBtn", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
            if (adAppCompatButton2 != null) {
                adAppCompatButton2.setVisibility(4);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setBtnOrProgressBarVisible", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
    }

    @Override // lr3.j
    public void s(int i16, int i17) throws Resources.NotFoundException {
        String str;
        h1 h1Var;
        int i18;
        int i19;
        int i26;
        int i27;
        ViewGroup.LayoutParams layoutParams;
        SnsMethodCalculate.markStartTimeMs("showDownloadHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        if (f() == null) {
            k();
            m2.e("AdFinderDownloadAppHalfScreenHelper", "showBottomSheet, adDownloadParams is null", null);
            SnsMethodCalculate.markEndTimeMs("showDownloadHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
            return;
        }
        m();
        View viewG = g();
        this.C = viewG != null ? (LinearLayout) viewG.findViewById(R.id.ofg) : null;
        View viewG2 = g();
        this.D = viewG2 != null ? (FrameLayout) viewG2.findViewById(R.id.ck9) : null;
        View viewG3 = g();
        this.E = viewG3 != null ? (LinearLayout) viewG3.findViewById(R.id.f40146au4) : null;
        View viewI = i();
        this.F = viewI != null ? (LinearLayout) viewI.findViewById(R.id.ck6) : null;
        View viewI2 = i();
        this.G = viewI2 != null ? (LinearLayout) viewI2.findViewById(R.id.ahd) : null;
        h1 h1Var2 = this.A;
        int iA = h1Var2 != null ? ((o1) h1Var2).a() : 0;
        if (iA <= 0) {
            k();
            m2.e("AdFinderDownloadAppHalfScreenHelper", "half screen height less than 0", null);
            SnsMethodCalculate.markEndTimeMs("showDownloadHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("resizeUI", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        int iG = nk.g(h());
        k();
        m2.j("AdFinderDownloadAppHalfScreenHelper", "halfScreenHeight is " + iA + ", navigationBarHeight is " + iG, null);
        SnsMethodCalculate.markStartTimeMs("resizeDownloadUI", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        int iB = (iA - is4.a.b(h(), iG == 0 ? 398 : TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE)) - iG;
        int iB2 = is4.a.b(h(), 199);
        int iB3 = is4.a.b(h(), 24);
        float f16 = iB3 / 0.5f;
        k();
        m2.j("AdFinderDownloadAppHalfScreenHelper", "resizeDownloadUI, remainSpace is " + iB + ", minTotalMargins is " + f16 + ", maxMargins is " + iB2 + ", topMarginRadio1 is 0.21428572, topMarginRadio2 is 0.5, topMarginRadio3 is 0.2857143", null);
        LinearLayout linearLayout = this.E;
        ViewGroup.LayoutParams layoutParams2 = linearLayout != null ? linearLayout.getLayoutParams() : null;
        LinearLayout.LayoutParams layoutParams3 = layoutParams2 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams2 : null;
        if (iG == 0) {
            if (layoutParams3 == null) {
                str = "showDownloadHalfScreen";
            } else {
                str = "showDownloadHalfScreen";
                layoutParams3.bottomMargin = is4.a.b(h(), 48);
            }
            LinearLayout linearLayout2 = this.E;
            if (linearLayout2 != null) {
                linearLayout2.setLayoutParams(layoutParams3);
            }
        } else {
            str = "showDownloadHalfScreen";
        }
        if (iB < iB2) {
            float f17 = iB;
            if (f17 > f16) {
                i27 = (int) (0.21428572f * f17);
                i26 = (int) (f17 * 0.5f);
                i19 = (int) (f17 * 0.2857143f);
            } else {
                i19 = iB3;
                i26 = i19;
                i27 = 0;
            }
            k();
            m2.j("AdFinderDownloadAppHalfScreenHelper", "resizeDownloadUI, topMargin1 is " + i27 + ", topMargin2 is " + i26 + ", topMargin3 is " + i19, null);
            LinearLayout linearLayout3 = this.C;
            ViewGroup.LayoutParams layoutParams4 = linearLayout3 != null ? linearLayout3.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams5 = layoutParams4 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams4 : null;
            FrameLayout frameLayout = this.D;
            if (frameLayout != null) {
                layoutParams = frameLayout.getLayoutParams();
                h1Var = h1Var2;
            } else {
                h1Var = h1Var2;
                layoutParams = null;
            }
            LinearLayout.LayoutParams layoutParams6 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams5 != null) {
                layoutParams5.topMargin = i27;
            }
            if (layoutParams6 != null) {
                layoutParams6.topMargin = i26;
            }
            if (layoutParams3 != null) {
                layoutParams3.topMargin = i19;
            }
            LinearLayout linearLayout4 = this.C;
            if (linearLayout4 != null) {
                linearLayout4.setLayoutParams(layoutParams5);
            }
            FrameLayout frameLayout2 = this.D;
            if (frameLayout2 != null) {
                frameLayout2.setLayoutParams(layoutParams6);
            }
            LinearLayout linearLayout5 = this.E;
            if (linearLayout5 != null) {
                linearLayout5.setLayoutParams(layoutParams3);
            }
        } else {
            h1Var = h1Var2;
        }
        SnsMethodCalculate.markEndTimeMs("resizeDownloadUI", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        SnsMethodCalculate.markStartTimeMs("resizeDownloadDeleteUI", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        int iB4 = (iA - is4.a.b(h(), iG == 0 ? 292 : la.CTRL_INDEX)) - iG;
        int iB5 = is4.a.b(h(), 305);
        int iB6 = is4.a.b(h(), 24);
        float f18 = iB6 / 0.84210527f;
        k();
        m2.j("AdFinderDownloadAppHalfScreenHelper", "resizeDownloadDeleteUI, remainSpace is " + iB4 + ", minTotalMargins is " + f18 + ", maxMargins is " + iB5 + ", topMarginRadio4 is 0.15789473, topMarginRadio5 is 0.84210527", null);
        LinearLayout linearLayout6 = this.G;
        ViewGroup.LayoutParams layoutParams7 = linearLayout6 != null ? linearLayout6.getLayoutParams() : null;
        LinearLayout.LayoutParams layoutParams8 = layoutParams7 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams7 : null;
        if (iG == 0) {
            if (layoutParams8 != null) {
                layoutParams8.bottomMargin = is4.a.b(h(), 64);
            }
            LinearLayout linearLayout7 = this.G;
            if (linearLayout7 != null) {
                linearLayout7.setLayoutParams(layoutParams8);
            }
        }
        if (iB4 < iB5) {
            float f19 = iB4;
            if (f19 > f18) {
                iB6 = (int) (f19 * 0.84210527f);
                i18 = (int) (0.15789473f * f19);
            } else {
                i18 = 0;
            }
            k();
            m2.j("AdFinderDownloadAppHalfScreenHelper", "resizeDownloadDeleteUI, topMargin4 is " + i18 + ", topMargin5 is " + iB6, null);
            LinearLayout linearLayout8 = this.F;
            ViewGroup.LayoutParams layoutParams9 = linearLayout8 != null ? linearLayout8.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams10 = layoutParams9 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams9 : null;
            if (layoutParams10 != null) {
                layoutParams10.topMargin = i18;
            }
            if (layoutParams8 != null) {
                layoutParams8.topMargin = iB6;
            }
            LinearLayout linearLayout9 = this.F;
            if (linearLayout9 != null) {
                linearLayout9.setLayoutParams(layoutParams10);
            }
            LinearLayout linearLayout10 = this.G;
            if (linearLayout10 != null) {
                linearLayout10.setLayoutParams(layoutParams8);
            }
        }
        SnsMethodCalculate.markEndTimeMs("resizeDownloadDeleteUI", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("resizeUI", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        q();
        u().addView(g());
        if (h1Var != null) {
            ScrollView customContent = u();
            i iVar = new i(this);
            kotlin.jvm.internal.o.g(customContent, "customContent");
            bo2.q qVarD3 = ((o1) h1Var).f429659a.D3(customContent);
            if (qVarD3 != null) {
                qVarD3.setContentReachTop(iVar);
            }
        }
        if (h1Var != null) {
            ((o1) h1Var).b(new j(this));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SnsMethodCalculate.markStartTimeMs("setMLoadFinishTime", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        this.f299370w = jCurrentTimeMillis;
        SnsMethodCalculate.markEndTimeMs("setMLoadFinishTime", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        b(i16, i17);
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
    }

    @Override // lr3.j
    public void t(View view) {
        SnsMethodCalculate.markStartTimeMs("updateDownloadHalfScreenView", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("updateDownloadHalfScreenView", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
            return;
        }
        u().removeAllViews();
        u().addView(view);
        SnsMethodCalculate.markEndTimeMs("updateDownloadHalfScreenView", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
    }

    public final ScrollView u() {
        SnsMethodCalculate.markStartTimeMs("getMScrollContainer", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        ScrollView scrollView = (ScrollView) ((oh5.n) this.B).getValue();
        SnsMethodCalculate.markEndTimeMs("getMScrollContainer", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderDownloadAppHalfScreenHelper");
        return scrollView;
    }
}
