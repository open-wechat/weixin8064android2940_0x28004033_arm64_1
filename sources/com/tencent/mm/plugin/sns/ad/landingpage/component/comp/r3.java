package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class r3 extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 {

    /* renamed from: x, reason: collision with root package name */
    public static final o3 f153202x = new o3(null);

    /* renamed from: s, reason: collision with root package name */
    public final nx3.g0 f153203s;

    /* renamed from: t, reason: collision with root package name */
    public AdLandingPageRandomPickCardView f153204t;

    /* renamed from: u, reason: collision with root package name */
    public int f153205u;

    /* renamed from: v, reason: collision with root package name */
    public int f153206v;

    /* renamed from: w, reason: collision with root package name */
    public int f153207w;

    public r3(Context context, nx3.g0 g0Var, ViewGroup viewGroup) {
        super(context, g0Var, viewGroup);
        this.f153203s = g0Var;
        this.f153207w = -1;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean B(JSONObject jsonObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
        if (!super.B(jsonObject)) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
            return false;
        }
        try {
            jsonObject.put("pickedCardClickNum", this.f153205u);
            jsonObject.put("unPickedCardClickNum", this.f153206v);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingRandomPickCardComp", "setComponentKVReportData exp=" + e16, null);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void D() {
        SnsMethodCalculate.markStartTimeMs("setPadding", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        super.D();
        View view = this.f155313n;
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            nx3.g0 g0Var = this.f153203s;
            marginLayoutParams.leftMargin = g0Var != null ? (int) g0Var.f315128h : 0;
            marginLayoutParams.topMargin = g0Var != null ? (int) g0Var.f315126f : 0;
            marginLayoutParams.rightMargin = g0Var != null ? (int) g0Var.f315129i : 0;
            marginLayoutParams.bottomMargin = g0Var != null ? (int) g0Var.f315127g : 0;
        }
        SnsMethodCalculate.markEndTimeMs("setPadding", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        super.H();
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingRandomPickCardComp", "viewWillAppear", null);
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        super.I();
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingRandomPickCardComp", "viewWillDestroy", null);
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0297  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L() {
        /*
            Method dump skipped, instructions count: 1182
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.r3.L():void");
    }

    public final String N() {
        SnsMethodCalculate.markStartTimeMs("getSelectCardId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        AdLandingPageRandomPickCardView adLandingPageRandomPickCardView = this.f153204t;
        String selectCardId = adLandingPageRandomPickCardView != null ? adLandingPageRandomPickCardView.getSelectCardId() : null;
        SnsMethodCalculate.markEndTimeMs("getSelectCardId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        return selectCardId;
    }

    public final String O() {
        SnsMethodCalculate.markStartTimeMs("getSelectCardTitle", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        AdLandingPageRandomPickCardView adLandingPageRandomPickCardView = this.f153204t;
        String selectCardTitle = adLandingPageRandomPickCardView != null ? adLandingPageRandomPickCardView.getSelectCardTitle() : null;
        SnsMethodCalculate.markEndTimeMs("getSelectCardTitle", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        return selectCardTitle;
    }

    public final void P() {
        SnsMethodCalculate.markStartTimeMs("refresh", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        AdLandingPageRandomPickCardView adLandingPageRandomPickCardView = this.f153204t;
        if (adLandingPageRandomPickCardView != null) {
            adLandingPageRandomPickCardView.j();
        }
        SnsMethodCalculate.markEndTimeMs("refresh", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
    }

    public final void Q() {
        SnsMethodCalculate.markStartTimeMs("resetUIForAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        AdLandingPageRandomPickCardView adLandingPageRandomPickCardView = this.f153204t;
        if (adLandingPageRandomPickCardView != null) {
            adLandingPageRandomPickCardView.m();
        }
        SnsMethodCalculate.markEndTimeMs("resetUIForAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void S(java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 599
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.r3.S(java.lang.String):void");
    }

    public final void T(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        U(z16, z17, null);
        SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
    }

    public final void U(boolean z16, boolean z17, Animator.AnimatorListener animatorListener) {
        ObjectAnimator objectAnimatorOfFloat;
        AdLandingPageRandomPickCardView adLandingPageRandomPickCardView;
        SnsMethodCalculate.markStartTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        View view = this.f155313n;
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
            return;
        }
        AdLandingPageRandomPickCardView adLandingPageRandomPickCardView2 = this.f153204t;
        if (adLandingPageRandomPickCardView2 != null) {
            adLandingPageRandomPickCardView2.setEnabled(z16);
        }
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingRandomPickCardComp", "setVisibility, visible=" + z16 + ", withAnim=" + z17, null);
        AdLandingPageRandomPickCardView adLandingPageRandomPickCardView3 = this.f153204t;
        if (adLandingPageRandomPickCardView3 != null) {
            adLandingPageRandomPickCardView3.setEnabled(false);
        }
        if (z17) {
            if (z16) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 1.0f);
                objectAnimatorOfFloat.setDuration(150L);
                if (animatorListener != null) {
                    objectAnimatorOfFloat.addListener(animatorListener);
                    objectAnimatorOfFloat.addListener(new q3(this));
                }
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
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingRandomPickCardComp", "setVisibility", "(ZZLandroid/animation/Animator$AnimatorListener;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingRandomPickCardComp", "setVisibility", "(ZZLandroid/animation/Animator$AnimatorListener;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            if (z16 && (adLandingPageRandomPickCardView = this.f153204t) != null) {
                adLandingPageRandomPickCardView.setEnabled(true);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
    }

    public final void V(String str) {
        List listT0;
        rr3.b0 b0Var;
        rr3.u uVar;
        SnsMethodCalculate.markStartTimeMs("tryInitRandomCardInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("tryInitRandomCardInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
            return;
        }
        nx3.g0 g0Var = this.f153203s;
        List<rr3.s> list = (g0Var == null || (uVar = g0Var.F) == null) ? null : uVar.cardItemList;
        SnsMethodCalculate.markStartTimeMs("initLocalRandomCardList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        if (list == null || list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("RandomPickCardStorage", "initLocalRandomCardList, but xmlList is null or empty", null);
            SnsMethodCalculate.markEndTimeMs("initLocalRandomCardList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        } else {
            try {
                listT0 = ph5.n0.T0(list);
                b0Var = rr3.b0.f348759a;
            } catch (Throwable th6) {
                pw3.p.c("RandomPickCardStorage", th6);
            }
            if (((ArrayList) b0Var.e(str)).isEmpty()) {
                Iterator it = ((ArrayList) listT0).iterator();
                int i16 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    rr3.s sVar = (rr3.s) next;
                    if (sVar.d() == -1) {
                        sVar.i(sVar.f());
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("RandomPickCardStorage", "localCardItemList is not init, but why init again", null);
                    }
                    i16 = i17;
                }
                String strI = b0Var.i(listT0);
                if (strI == null || strI.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("RandomPickCardStorage", "initLocalRandomCardList, randomCardListToJson error", null);
                    SnsMethodCalculate.markEndTimeMs("initLocalRandomCardList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
                } else {
                    String strD = b0Var.d(str);
                    rq3.o.i(strD, strI);
                    com.tencent.mm.sdk.platformtools.m2.j("RandomPickCardStorage", "saveRandomCardList, key is " + strD + ", ret is " + strI, null);
                    SnsMethodCalculate.markEndTimeMs("initLocalRandomCardList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("RandomPickCardStorage", "initLocalRandomCardList, localCardItemList is not null or empty", null);
                SnsMethodCalculate.markEndTimeMs("initLocalRandomCardList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
            }
        }
        SnsMethodCalculate.markEndTimeMs("tryInitRandomCardInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public View i() {
        SnsMethodCalculate.markStartTimeMs("customLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        FrameLayout frameLayout = new FrameLayout(this.f155306d);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        Context context = frameLayout.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        AdLandingPageRandomPickCardView adLandingPageRandomPickCardView = new AdLandingPageRandomPickCardView(context, null);
        er3.a.l();
        er3.a.l();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = er3.a.d();
        frameLayout.addView(adLandingPageRandomPickCardView, layoutParams);
        this.f153204t = adLandingPageRandomPickCardView;
        SnsMethodCalculate.markEndTimeMs("customLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        return frameLayout;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        super.j();
        int[] iArrC = ka.c(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int iMin = Math.min(iArrC[0], iArrC[1]);
        String strI = s().i();
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingRandomPickCardComp", "fillItem, pageId=" + strI + ", screenW=" + iMin, null);
        AdLandingPageRandomPickCardView adLandingPageRandomPickCardView = this.f153204t;
        if (adLandingPageRandomPickCardView != null) {
            nx3.g0 g0Var = this.f153203s;
            adLandingPageRandomPickCardView.g(strI, g0Var != null ? g0Var.F : null, iMin);
        }
        AdLandingPageRandomPickCardView adLandingPageRandomPickCardView2 = this.f153204t;
        if (adLandingPageRandomPickCardView2 != null) {
            adLandingPageRandomPickCardView2.m();
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
    }
}
