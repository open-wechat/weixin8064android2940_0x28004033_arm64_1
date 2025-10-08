package com.tencent.mm.plugin.sns.ad.halfscreen;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import b32.h1;
import bo2.q;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import ir3.l;
import ir3.m;
import is4.a;
import jr3.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import y42.o1;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/halfscreen/AdFinderOpenAppHalfScreenHelper;", "Lcom/tencent/mm/plugin/sns/ad/halfscreen/service/HalfScreenOpenAppHelper;", "Landroid/content/Context;", "mContext", "<init>", "(Landroid/content/Context;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public class AdFinderOpenAppHalfScreenHelper extends HalfScreenOpenAppHelper {

    /* renamed from: o, reason: collision with root package name */
    public final String f152907o;

    /* renamed from: p, reason: collision with root package name */
    public h1 f152908p;

    /* renamed from: q, reason: collision with root package name */
    public final g f152909q;

    public AdFinderOpenAppHalfScreenHelper(Context context) {
        super(context);
        this.f152907o = "AdFinderOpenAppHalfScreenHelper";
        this.f152909q = h.a(new l(context));
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public int c() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
        return R.layout.dfg;
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public String i() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
        return this.f152907o;
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public void j() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("hideOpenAppHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
        h1 h1Var = this.f152908p;
        if (h1Var != null) {
            ((o1) h1Var).f429659a.C3();
        }
        SnsMethodCalculate.markEndTimeMs("hideOpenAppHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
    }

    public final ScrollView p() {
        SnsMethodCalculate.markStartTimeMs("getMScrollContainer", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
        ScrollView scrollView = (ScrollView) ((n) this.f152909q).getValue();
        SnsMethodCalculate.markEndTimeMs("getMScrollContainer", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
        return scrollView;
    }

    public void q(h1 halfScreenListener) {
        SnsMethodCalculate.markStartTimeMs("setOnDetachListener", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
        o.g(halfScreenListener, "halfScreenListener");
        ((o1) halfScreenListener).b(new m(this));
        SnsMethodCalculate.markEndTimeMs("setOnDetachListener", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
    }

    public final void r(b bVar, h1 halfScreenListener) {
        SnsMethodCalculate.markStartTimeMs("showOpenAppHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
        o.g(halfScreenListener, "halfScreenListener");
        if (bVar == null) {
            m2.e(i(), "showBottomSheet, adOpenAppParams is null", null);
            SnsMethodCalculate.markEndTimeMs("showOpenAppHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
            return;
        }
        m(bVar);
        this.f152908p = halfScreenListener;
        SnsMethodCalculate.markStartTimeMs("showOpenAppHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
        k();
        h1 h1Var = this.f152908p;
        int i16 = 0;
        int iA = h1Var != null ? ((o1) h1Var).a() : 0;
        if (iA <= 0) {
            m2.e(i(), "half screen height less than 0", null);
            SnsMethodCalculate.markEndTimeMs("showOpenAppHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
        } else {
            a();
            SnsMethodCalculate.markStartTimeMs("resizeUI", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
            int iG = nk.g(g());
            m2.j(i(), "halfScreenHeight is " + iA + ", navigationBarHeight is " + iG, null);
            int iB = (iA - a.b(g(), iG == 0 ? 260 : 196)) - iG;
            int iB2 = a.b(g(), 305);
            int iB3 = a.b(g(), 24);
            float f16 = iB3 / 0.85714287f;
            m2.j(i(), "resizeUI, remainSpace is " + iB + ", minTotalMargins is " + f16 + ", maxMargins is " + iB2 + ", topMarginRadio1 is 0.14285715, topMarginRadio2 is 0.85714287", null);
            Button buttonH = h();
            ViewGroup.LayoutParams layoutParams = buttonH != null ? buttonH.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (iG == 0) {
                if (layoutParams2 != null) {
                    layoutParams2.bottomMargin = a.b(g(), 64);
                }
                Button buttonH2 = h();
                if (buttonH2 != null) {
                    buttonH2.setLayoutParams(layoutParams2);
                }
            }
            if (iB < iB2) {
                float f17 = iB;
                if (f17 > f16) {
                    i16 = (int) (0.14285715f * f17);
                    iB3 = (int) (f17 * 0.85714287f);
                }
                m2.j(i(), "resizeUI, topMargin1 is " + i16 + ", topMargin2 is " + iB3, null);
                MMRoundCornerImageView mMRoundCornerImageViewE = e();
                ViewGroup.LayoutParams layoutParams3 = mMRoundCornerImageViewE != null ? mMRoundCornerImageViewE.getLayoutParams() : null;
                LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    layoutParams4.topMargin = i16;
                }
                if (layoutParams2 != null) {
                    layoutParams2.topMargin = iB3;
                }
                MMRoundCornerImageView mMRoundCornerImageViewE2 = e();
                if (mMRoundCornerImageViewE2 != null) {
                    mMRoundCornerImageViewE2.setLayoutParams(layoutParams4);
                }
                Button buttonH3 = h();
                if (buttonH3 != null) {
                    buttonH3.setLayoutParams(layoutParams2);
                }
                View viewF = f();
                if (viewF != null) {
                    viewF.requestLayout();
                }
            }
            SnsMethodCalculate.markEndTimeMs("resizeUI", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
            n();
            p().addView(f());
            ScrollView customContent = p();
            ir3.n nVar = new ir3.n(this);
            o1 o1Var = (o1) halfScreenListener;
            o.g(customContent, "customContent");
            q qVarD3 = o1Var.f429659a.D3(customContent);
            if (qVarD3 != null) {
                qVarD3.setContentReachTop(nVar);
            }
            q(o1Var);
            SnsMethodCalculate.markEndTimeMs("showOpenAppHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
        }
        SnsMethodCalculate.markEndTimeMs("showOpenAppHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
    }
}
