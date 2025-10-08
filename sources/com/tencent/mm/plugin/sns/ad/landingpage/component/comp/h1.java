package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class h1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdLandingHBCardComponent f153106d;

    public h1(AdLandingHBCardComponent adLandingHBCardComponent) {
        this.f153106d = adLandingHBCardComponent;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        int pickStatus;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHBCardComponent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onGetHbBtnClick, subType=");
        AdLandingHBCardComponent adLandingHBCardComponent = this.f153106d;
        sb6.append(AdLandingHBCardComponent.N(adLandingHBCardComponent));
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", sb6.toString(), null);
        if (AdLandingHBCardComponent.N(adLandingHBCardComponent) != 3) {
            AdLandingHBCardComponent.P(adLandingHBCardComponent).d(AdLandingHBCardComponent.N(adLandingHBCardComponent), false, 1);
        } else {
            AdLandingHBCardComponent.P(adLandingHBCardComponent).d(1, true, 1);
        }
        if (AdLandingHBCardComponent.N(adLandingHBCardComponent) == 4) {
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            js3.n nVar = adLandingHBCardComponent.f153010z;
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            boolean zV = adLandingHBCardComponent.V(nVar);
            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            if (zV) {
                AdLandingHBCardComponent.L(adLandingHBCardComponent).h(false);
                qr3.c cVarL = AdLandingHBCardComponent.L(adLandingHBCardComponent);
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
                js3.n nVar2 = adLandingHBCardComponent.f153010z;
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
                cVarL.j(nVar2.f283974e);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHBCardComponent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$3");
                return;
            }
            SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            Context context = adLandingHBCardComponent.f155306d;
            String string = context.getString(R.string.j7w);
            SnsMethodCalculate.markStartTimeMs("showLoading", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            if (context instanceof SnsAdNativeLandingPagesUI) {
                ((SnsAdNativeLandingPagesUI) context).h8(string);
            }
            SnsMethodCalculate.markEndTimeMs("showLoading", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            qr3.c cVarL2 = AdLandingHBCardComponent.L(adLandingHBCardComponent);
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            js3.n nVar3 = adLandingHBCardComponent.f153010z;
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            adLandingHBCardComponent.U(cVarL2, nVar3, 1);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHBCardComponent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$3");
            return;
        }
        if (AdLandingHBCardComponent.N(adLandingHBCardComponent) == 3) {
            SnsMethodCalculate.markStartTimeMs("access$802", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            adLandingHBCardComponent.F = true;
            SnsMethodCalculate.markEndTimeMs("access$802", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        }
        if (AdLandingHBCardComponent.N(adLandingHBCardComponent) == 3) {
            SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            m1 m1Var = adLandingHBCardComponent.D;
            SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            if (m1Var != null) {
                SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
                m1 m1Var2 = adLandingHBCardComponent.D;
                SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
                b0 b0Var = (b0) m1Var2;
                b0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("doDoubleGetHBClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0 i0Var = b0Var.D;
                if (i0Var != null) {
                    SnsMethodCalculate.markStartTimeMs("getPickStatus", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                    FlyingFlipAnimView flyingFlipAnimView = i0Var.O;
                    if (flyingFlipAnimView != null) {
                        pickStatus = flyingFlipAnimView.getPickStatus();
                        SnsMethodCalculate.markEndTimeMs("getPickStatus", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                    } else {
                        SnsMethodCalculate.markEndTimeMs("getPickStatus", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                        pickStatus = 0;
                    }
                    b0Var.h0(false, true, pickStatus);
                }
                SnsMethodCalculate.markEndTimeMs("doDoubleGetHBClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            }
        }
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        String str = adLandingHBCardComponent.f153009y;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        adLandingHBCardComponent.Q(str);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHBCardComponent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$3");
    }
}
