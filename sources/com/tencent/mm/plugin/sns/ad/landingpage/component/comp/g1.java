package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class g1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdLandingHBCardComponent f153091d;

    public g1(AdLandingHBCardComponent adLandingHBCardComponent) {
        this.f153091d = adLandingHBCardComponent;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHBCardComponent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onInviteLinkClick, subType=");
        AdLandingHBCardComponent adLandingHBCardComponent = this.f153091d;
        sb6.append(AdLandingHBCardComponent.N(adLandingHBCardComponent));
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", sb6.toString(), null);
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        Context context = adLandingHBCardComponent.f155306d;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        if (context instanceof SnsAdNativeLandingPagesUI) {
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            Context context2 = adLandingHBCardComponent.f155306d;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            ((SnsAdNativeLandingPagesUI) context2).U7();
            if (AdLandingHBCardComponent.N(adLandingHBCardComponent) != 3) {
                AdLandingHBCardComponent.P(adLandingHBCardComponent).d(AdLandingHBCardComponent.N(adLandingHBCardComponent), false, 3);
            } else {
                AdLandingHBCardComponent.P(adLandingHBCardComponent).d(1, true, 3);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHBCardComponent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$2");
    }
}
