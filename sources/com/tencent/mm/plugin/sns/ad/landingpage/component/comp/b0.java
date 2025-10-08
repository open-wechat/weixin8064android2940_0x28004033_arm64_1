package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView;
import com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdlandingDummyViewPager;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class b0 extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a implements m1 {
    public ImageView A;
    public boolean B;
    public AdLandingHBCardComponent C;
    public com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0 D;
    public int E;
    public View.OnClickListener F;
    public final View.OnClickListener G;

    /* renamed from: s */
    public js3.f f153025s;

    /* renamed from: t */
    public List f153026t;

    /* renamed from: u */
    public mx3.m1 f153027u;

    /* renamed from: v */
    public ShakeRandomEncoreView f153028v;

    /* renamed from: w */
    public com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 f153029w;

    /* renamed from: x */
    public nx3.d0 f153030x;

    /* renamed from: y */
    public AdLandingPagePickCardTipView f153031y;

    /* renamed from: z */
    public ImageView f153032z;

    public b0(Context context, js3.f fVar, ViewGroup viewGroup) {
        super(context, fVar, viewGroup);
        this.B = false;
        this.E = 0;
        this.G = new a0(this);
        this.f153025s = fVar;
        this.f153026t = new ArrayList();
    }

    public static View P(com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var) {
        SnsMethodCalculate.markStartTimeMs("findAnimCardView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        if (a2Var == null) {
            SnsMethodCalculate.markEndTimeMs("findAnimCardView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return null;
        }
        if (a2Var.m().f315142y || a2Var.m().B) {
            View viewO = a2Var.o();
            g0(viewO);
            SnsMethodCalculate.markEndTimeMs("findAnimCardView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return viewO;
        }
        if (a2Var instanceof com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) {
            Iterator it = ((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) a2Var).L().iterator();
            while (it.hasNext()) {
                View viewP = P((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2) it.next());
                if (viewP != null) {
                    g0(viewP);
                    SnsMethodCalculate.markEndTimeMs("findAnimCardView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                    return viewP;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("findAnimCardView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        return null;
    }

    public static b0 Q(com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var) {
        SnsMethodCalculate.markStartTimeMs("findEggCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        if (a2Var instanceof b0) {
            b0 b0Var = (b0) a2Var;
            SnsMethodCalculate.markEndTimeMs("findEggCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return b0Var;
        }
        if (a2Var instanceof com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) {
            Iterator it = ((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) a2Var).L().iterator();
            while (it.hasNext()) {
                b0 b0VarQ = Q((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2) it.next());
                if (b0VarQ != null) {
                    SnsMethodCalculate.markEndTimeMs("findEggCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                    return b0VarQ;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("findEggCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        return null;
    }

    public static int V(String str) {
        SnsMethodCalculate.markStartTimeMs("getCardTypeFromExtInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        if (!TextUtils.isEmpty(str)) {
            try {
                int iOptInt = new JSONObject(str).optInt("cardType");
                SnsMethodCalculate.markEndTimeMs("getCardTypeFromExtInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                return iOptInt;
            } catch (Exception unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("getCardTypeFromExtInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        return 0;
    }

    public static void g0(View view) {
        SnsMethodCalculate.markStartTimeMs("setNotClipChild", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("setNotClipChild", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingEggCardComponent", "setNotClipChild", null);
        for (ViewParent parent = view.getParent(); (parent instanceof ViewGroup) && !(parent instanceof AdlandingDummyViewPager); parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
        }
        SnsMethodCalculate.markEndTimeMs("setNotClipChild", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean B(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        if (!super.B(jSONObject)) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return false;
        }
        try {
            jSONObject.put("randomPickTipViewClickNum", this.E);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingEggCardComponent", "setComponentKVReportData exp=" + e16.toString(), null);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void D() {
        SnsMethodCalculate.markStartTimeMs("setPadding", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        ViewGroup.LayoutParams layoutParams = this.f155313n.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            nx3.d0 d0Var = this.f155307e;
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins((int) d0Var.f315128h, (int) d0Var.f315126f, (int) d0Var.f315129i, (int) d0Var.f315127g);
        }
        this.f155313n.setLayoutParams(layoutParams);
        SnsMethodCalculate.markEndTimeMs("setPadding", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void E(nx3.d0 d0Var) {
        SnsMethodCalculate.markStartTimeMs("updateDataSet", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        Objects.toString(d0Var);
        if (d0Var instanceof js3.f) {
            this.f153025s = (js3.f) d0Var;
        }
        super.E(d0Var);
        SnsMethodCalculate.markEndTimeMs("updateDataSet", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void G() {
        SnsMethodCalculate.markStartTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        W();
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var = this.f153029w;
        if (a2Var != null && a2Var.y()) {
            this.f153029w.G();
        }
        super.G();
        SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        W();
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var = this.f153029w;
        if (a2Var != null && a2Var.y()) {
            this.f153029w.H();
        }
        super.H();
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingEggCardComponent", "viewWillDestroy, curComp=".concat(W()), null);
        super.I();
        Iterator it = this.f153026t.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2) it.next()).I();
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        W();
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var = this.f153029w;
        if (a2Var != null) {
            a2Var.K();
        }
        super.K();
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a
    public List L() {
        SnsMethodCalculate.markStartTimeMs("getChildrenComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        if (this.f153027u != null) {
            ArrayList arrayList = new ArrayList(this.f153027u.a());
            SnsMethodCalculate.markEndTimeMs("getChildrenComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        SnsMethodCalculate.markEndTimeMs("getChildrenComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        return arrayList2;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a
    public void N() {
        SnsMethodCalculate.markStartTimeMs("updateChildExposure", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        W();
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var = this.f153029w;
        if (a2Var != null) {
            if (a2Var.y()) {
                this.f153029w.H();
                this.f153029w.G();
            } else {
                this.f153029w.K();
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateChildExposure", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
    }

    public void O() {
        AdLandingHBCardComponent adLandingHBCardComponent;
        qr3.c cVar;
        View view;
        SnsMethodCalculate.markStartTimeMs("checkShowDoubleHbCardAppearAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        if (this.B && (adLandingHBCardComponent = this.C) != null) {
            adLandingHBCardComponent.getClass();
            SnsMethodCalculate.markStartTimeMs("startDoubleCardAppearAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            if (adLandingHBCardComponent.f153007w == 3 && (cVar = adLandingHBCardComponent.f153004t) != null && (view = cVar.f339380c) != null) {
                SnsMethodCalculate.markStartTimeMs("doDoubleCardAppearAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", "doDoubleCardAppearAnim", null);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHBCardComponent", "doDoubleCardAppearAnim", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHBCardComponent", "doDoubleCardAppearAnim", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "Rotation", 0.0f, 8.0f);
                objectAnimatorOfFloat.setDuration(400L);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "Rotation", 8.0f, 5.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                animatorSet.start();
                SnsMethodCalculate.markEndTimeMs("doDoubleCardAppearAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            }
            SnsMethodCalculate.markEndTimeMs("startDoubleCardAppearAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        }
        SnsMethodCalculate.markEndTimeMs("checkShowDoubleHbCardAppearAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
    }

    public final h4 S(com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var) {
        SnsMethodCalculate.markStartTimeMs("findSocialCardComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        if (a2Var == null) {
            SnsMethodCalculate.markEndTimeMs("findSocialCardComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return null;
        }
        if (a2Var instanceof h4) {
            h4 h4Var = (h4) a2Var;
            SnsMethodCalculate.markEndTimeMs("findSocialCardComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return h4Var;
        }
        try {
            if (a2Var instanceof com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) {
                Iterator it = ((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) a2Var).L().iterator();
                while (it.hasNext()) {
                    h4 h4VarS = S((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2) it.next());
                    if (h4VarS != null) {
                        SnsMethodCalculate.markEndTimeMs("findSocialCardComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                        return h4VarS;
                    }
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingEggCardComponent", "findSocialCardComp, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("findSocialCardComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        return null;
    }

    public final js3.f0 T(nx3.d0 d0Var) {
        List listA;
        SnsMethodCalculate.markStartTimeMs("findSocialCardInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        if (d0Var == null) {
            SnsMethodCalculate.markEndTimeMs("findSocialCardInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return null;
        }
        if (d0Var instanceof js3.f0) {
            js3.f0 f0Var = (js3.f0) d0Var;
            SnsMethodCalculate.markEndTimeMs("findSocialCardInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return f0Var;
        }
        try {
            if (mx3.z0.s(d0Var.f315134q) && (listA = d0Var.a()) != null) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    js3.f0 f0VarT = T((nx3.d0) it.next());
                    if (f0VarT != null) {
                        SnsMethodCalculate.markEndTimeMs("findSocialCardInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                        return f0VarT;
                    }
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingEggCardComponent", "findSocialCardInfo, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("findSocialCardInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        return null;
    }

    public nx3.d0 U(String str) {
        SnsMethodCalculate.markStartTimeMs("getCardInfoById", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("getCardInfoById", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return null;
        }
        for (nx3.d0 d0Var : this.f153025s.F) {
            if (str.equals(d0Var.A)) {
                SnsMethodCalculate.markEndTimeMs("getCardInfoById", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                return d0Var;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getCardInfoById", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        return null;
    }

    public String W() {
        SnsMethodCalculate.markStartTimeMs("getCurCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var = this.f153029w;
        String simpleName = a2Var == null ? "null" : a2Var.getClass().getSimpleName();
        SnsMethodCalculate.markEndTimeMs("getCurCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        return simpleName;
    }

    public com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 X() {
        SnsMethodCalculate.markStartTimeMs("getCurrentShowComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var = this.f153029w;
        SnsMethodCalculate.markEndTimeMs("getCurrentShowComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        return a2Var;
    }

    public nx3.d0 Y() {
        SnsMethodCalculate.markStartTimeMs("getDefaultCardInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        for (nx3.d0 d0Var : this.f153025s.F) {
            if (d0Var.f315143z) {
                SnsMethodCalculate.markEndTimeMs("getDefaultCardInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                return d0Var;
            }
        }
        if (this.f153025s.F.size() <= 0) {
            SnsMethodCalculate.markEndTimeMs("getDefaultCardInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return null;
        }
        nx3.d0 d0Var2 = (nx3.d0) this.f153025s.F.get(0);
        SnsMethodCalculate.markEndTimeMs("getDefaultCardInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        return d0Var2;
    }

    public Pair Z() {
        float f16;
        float f17;
        SnsMethodCalculate.markStartTimeMs("getTwistCardSize", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        nx3.d0 d0VarY = Y();
        if (d0VarY != null) {
            f17 = d0VarY.f315130m;
            f16 = d0VarY.f315131n;
        } else {
            f16 = 0.0f;
            f17 = 0.0f;
        }
        if (f17 <= 0.0f || f16 <= 0.0f) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingEggCardComponent", "default card size is 0, w=" + f17 + ", h=" + f16, null);
        }
        Pair pair = new Pair(Integer.valueOf((int) f17), Integer.valueOf((int) f16));
        SnsMethodCalculate.markEndTimeMs("getTwistCardSize", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        return pair;
    }

    public void a0() {
        SnsMethodCalculate.markStartTimeMs("hideBackgroundViewAlphaAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        ImageView imageView = this.f153032z;
        if (imageView == null) {
            SnsMethodCalculate.markEndTimeMs("hideBackgroundViewAlphaAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return;
        }
        ObjectAnimator objectAnimatorB = com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.m0.f153407a.b(imageView, new com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.n0(0.17f, 0.17f, 0.64f, 1.0f, 500L), imageView.getAlpha(), 0.0f);
        if (objectAnimatorB != null) {
            objectAnimatorB.setStartDelay(100L);
            objectAnimatorB.addListener(new z(this));
            objectAnimatorB.start();
        }
        SnsMethodCalculate.markEndTimeMs("hideBackgroundViewAlphaAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
    }

    public void b0() {
        SnsMethodCalculate.markStartTimeMs("hideEncoreView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        ShakeRandomEncoreView shakeRandomEncoreView = this.f153028v;
        if (shakeRandomEncoreView == null) {
            SnsMethodCalculate.markEndTimeMs("hideEncoreView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return;
        }
        if (shakeRandomEncoreView.getVisibility() != 0) {
            SnsMethodCalculate.markEndTimeMs("hideEncoreView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f153028v, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new y(this));
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.start();
        SnsMethodCalculate.markEndTimeMs("hideEncoreView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c0() {
        /*
            r4 = this;
            java.lang.String r0 = "isSupportEncoreShake"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            js3.f r2 = r4.f153025s
            if (r2 == 0) goto L16
            js3.d r2 = r2.G
            if (r2 == 0) goto L16
            int r2 = r2.f283939a
            r3 = 1
            if (r2 != r3) goto L16
            goto L17
        L16:
            r3 = 0
        L17:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0.c0():boolean");
    }

    public boolean d0() {
        SnsMethodCalculate.markStartTimeMs("isSupportRandomPickCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        js3.f fVar = this.f153025s;
        boolean z16 = (fVar == null || fVar.randomPickCardTipInfo == null) ? false : true;
        SnsMethodCalculate.markEndTimeMs("isSupportRandomPickCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0231 A[Catch: all -> 0x019c, TRY_LEAVE, TryCatch #1 {all -> 0x019c, blocks: (B:132:0x010c, B:134:0x0155, B:136:0x015b, B:139:0x0162, B:141:0x0179, B:145:0x0199, B:151:0x01a9, B:153:0x01af, B:155:0x01b9, B:157:0x01be, B:158:0x020e, B:160:0x0224, B:163:0x0231), top: B:171:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String e0(java.lang.String r28, java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 645
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0.e0(java.lang.String, java.lang.String):java.lang.String");
    }

    public void f0(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setEncoreShakeEnable", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        ShakeRandomEncoreView shakeRandomEncoreView = this.f153028v;
        if (shakeRandomEncoreView != null) {
            if (z16) {
                shakeRandomEncoreView.b();
            } else {
                shakeRandomEncoreView.c();
            }
        }
        SnsMethodCalculate.markEndTimeMs("setEncoreShakeEnable", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
    }

    public void h0(boolean z16, boolean z17, int i16) {
        int i17;
        ObjectAnimator objectAnimatorA;
        SnsMethodCalculate.markStartTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        if (this.A == null) {
            SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return;
        }
        AdLandingHBCardComponent adLandingHBCardComponent = this.C;
        if (adLandingHBCardComponent != null) {
            SnsMethodCalculate.markStartTimeMs("getSubCardType", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            i17 = adLandingHBCardComponent.f153007w;
            SnsMethodCalculate.markEndTimeMs("getSubCardType", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        } else {
            i17 = -1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingEggCardComponent", "setVisibility, visible is " + z16 + ", withAnim is " + z17 + ", pickStatus is " + i16 + ", subCardType is " + i17, null);
        if (z16 && i16 == 1 && (i17 == 2 || i17 == 4)) {
            SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return;
        }
        if (z16) {
            if (i16 == 0 || i16 == 3) {
                bv3.z.f(this.f153025s.newCollectionCoverImg, this.A);
            } else if (i16 == 1) {
                bv3.z.f(this.f153025s.recollectedCoverImg, this.A);
            }
        }
        if (z17) {
            com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.m0 m0Var = com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.m0.f153407a;
            if (z16) {
                com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.n0 n0Var = new com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.n0(0.17f, 0.17f, 0.64f, 1.0f, 150L);
                ImageView imageView = this.A;
                objectAnimatorA = m0Var.b(imageView, n0Var, imageView.getAlpha(), 1.0f);
            } else {
                com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.n0 n0Var2 = new com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.n0(0.17f, 0.17f, 0.64f, 1.0f, 200L);
                ImageView imageView2 = this.A;
                objectAnimatorA = m0Var.a(imageView2, n0Var2, imageView2.getAlpha(), 0.0f);
            }
            if (objectAnimatorA != null) {
                objectAnimatorA.start();
            }
        } else {
            this.A.setAlpha(z16 ? 1.0f : 0.0f);
        }
        SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public View i() {
        SnsMethodCalculate.markStartTimeMs("customLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        FrameLayout frameLayout = new FrameLayout(this.f155306d);
        SnsMethodCalculate.markEndTimeMs("customLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        return frameLayout;
    }

    public void i0() {
        SnsMethodCalculate.markStartTimeMs("showEncoreView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        ShakeRandomEncoreView shakeRandomEncoreView = this.f153028v;
        if (shakeRandomEncoreView == null) {
            SnsMethodCalculate.markEndTimeMs("showEncoreView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return;
        }
        if (shakeRandomEncoreView.getVisibility() == 0) {
            SnsMethodCalculate.markEndTimeMs("showEncoreView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            return;
        }
        this.f153028v.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f153028v, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.start();
        SnsMethodCalculate.markEndTimeMs("showEncoreView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        mx3.m1 m1Var = this.f153027u;
        Context context = this.f155306d;
        if (m1Var == null) {
            mx3.m1 m1Var2 = new mx3.m1(this.f153025s.F, context, 0, (FrameLayout) this.f155313n);
            this.f153027u = m1Var2;
            m1Var2.b();
            this.f153026t = L();
        } else {
            m1Var.c(this.f153025s.F);
        }
        for (Iterator it = this.f153026t.iterator(); it.hasNext(); it = it) {
            View viewO = ((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2) it.next()).o();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewO, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingEggCardComponent", "fillItem", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewO.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewO, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingEggCardComponent", "fillItem", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (!x8.K0(this.f153025s.newCollectionBackImg)) {
            SnsMethodCalculate.markStartTimeMs("addEggCardBackgroundImageView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            if (this.f153032z == null) {
                ImageView imageView = new ImageView(context);
                this.f153032z = imageView;
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                bv3.y0.b((FrameLayout) this.f155313n, this.f153032z, 0);
                this.f153032z.setLayoutParams(layoutParams);
            }
            SnsMethodCalculate.markEndTimeMs("addEggCardBackgroundImageView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            ImageView imageView2 = this.f153032z;
            if (imageView2 != null) {
                imageView2.setAlpha(0.0f);
                bv3.z.f(this.f153025s.newCollectionBackImg, this.f153032z);
            }
        }
        if (c0()) {
            SnsMethodCalculate.markStartTimeMs("addEncoreShakeView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            if (this.f153028v == null) {
                ShakeRandomEncoreView shakeRandomEncoreView = new ShakeRandomEncoreView(context);
                this.f153028v = shakeRandomEncoreView;
                js3.d dVar = this.f153025s.G;
                SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
                shakeRandomEncoreView.f154065g = dVar;
                shakeRandomEncoreView.f154064f.setText(dVar.f283940b);
                if (TextUtils.isEmpty(dVar.f283941c)) {
                    shakeRandomEncoreView.f154063e.setVisibility(8);
                } else {
                    bv3.z.h(dVar.f283941c, shakeRandomEncoreView.f154063e);
                }
                if (dVar.f283939a == 1 && shakeRandomEncoreView.f154066h == null) {
                    shakeRandomEncoreView.f154066h = new wv3.b0(shakeRandomEncoreView.f154062d);
                }
                SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 81;
                layoutParams2.bottomMargin = is4.a.b(context, 12);
                ((FrameLayout) this.f155313n).addView(this.f153028v, layoutParams2);
                this.f153028v.setOnShakeListener(new x(this));
            }
            SnsMethodCalculate.markEndTimeMs("addEncoreShakeView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            this.f153028v.setVisibility(4);
        }
        js3.f fVar = this.f153025s;
        if (!x8.N0(fVar.newCollectionCoverImg, fVar.recollectedCoverImg)) {
            js3.f fVar2 = this.f153025s;
            if (fVar2.H > 0.0f && fVar2.I > 0.0f) {
                SnsMethodCalculate.markStartTimeMs("addEggCardCoverImageView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                if (this.A == null) {
                    ImageView imageView3 = new ImageView(context);
                    this.A = imageView3;
                    imageView3.setScaleType(ImageView.ScaleType.FIT_XY);
                    js3.f fVar3 = this.f153025s;
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) fVar3.H, (int) fVar3.I);
                    bv3.y0.b((FrameLayout) this.f155313n, this.A, -1);
                    this.A.setLayoutParams(layoutParams3);
                }
                SnsMethodCalculate.markEndTimeMs("addEggCardCoverImageView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                ImageView imageView4 = this.A;
                if (imageView4 != null) {
                    imageView4.setAlpha(0.0f);
                }
            }
        }
        if (d0()) {
            SnsMethodCalculate.markStartTimeMs("addRandomPickCardTipView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            if (this.f153031y == null && (context instanceof SnsAdNativeLandingPagesUI)) {
                SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = (SnsAdNativeLandingPagesUI) context;
                snsAdNativeLandingPagesUI.getClass();
                SnsMethodCalculate.markStartTimeMs("getFloatBottomContainer", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                snsAdNativeLandingPagesUI.Z6();
                FrameLayout frameLayout = snsAdNativeLandingPagesUI.J2;
                SnsMethodCalculate.markEndTimeMs("getFloatBottomContainer", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                if (frameLayout != null) {
                    kotlin.jvm.internal.o.g(context, "context");
                    AdLandingPagePickCardTipView adLandingPagePickCardTipView = new AdLandingPagePickCardTipView(context, null);
                    this.f153031y = adLandingPagePickCardTipView;
                    adLandingPagePickCardTipView.setOnBtnClickListener(this.G);
                    FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams4.gravity = 1;
                    layoutParams4.bottomMargin = (int) mx3.z0.n(34.0d, 375);
                    frameLayout.addView(this.f153031y, layoutParams4);
                }
            }
            SnsMethodCalculate.markEndTimeMs("addRandomPickCardTipView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
    }

    public void j0() {
        SnsMethodCalculate.markStartTimeMs("showRandomPickCardTipView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        AdLandingPagePickCardTipView adLandingPagePickCardTipView = this.f153031y;
        if (adLandingPagePickCardTipView != null) {
            adLandingPagePickCardTipView.setVisibility(0);
            this.f153031y.a();
        }
        SnsMethodCalculate.markEndTimeMs("showRandomPickCardTipView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
    }
}
