package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.jc;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class i1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdLandingHBCardComponent f153119d;

    public i1(AdLandingHBCardComponent adLandingHBCardComponent) {
        this.f153119d = adLandingHBCardComponent;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHBCardComponent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        AdLandingHBCardComponent adLandingHBCardComponent = this.f153119d;
        Context context = adLandingHBCardComponent.f155306d;
        SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        if (context instanceof SnsAdNativeLandingPagesUI) {
            js3.o oVarO = AdLandingHBCardComponent.O(adLandingHBCardComponent);
            SnsMethodCalculate.markStartTimeMs("getShageGiveCardXMLInfo", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.ShareGiveHBCardInfo");
            String str = "<giveHBCardInfo><twistCardId>" + oVarO.A + "</twistCardId><giveCardId>" + oVarO.F + "</giveCardId><senderUserName>" + AdLandingPagesProxy.getInstance().getSelfUserName() + "</senderUserName><senderNickName>" + AdLandingPagesProxy.getInstance().getSelfNickName() + "</senderNickName><subCardType>4</subCardType><shareTime>" + AdLandingPagesProxy.getInstance().getSyncServerTimeSecond() + "</shareTime></giveHBCardInfo>";
            SnsMethodCalculate.markEndTimeMs("getShageGiveCardXMLInfo", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.ShareGiveHBCardInfo");
            String string = AdLandingHBCardComponent.O(adLandingHBCardComponent).L;
            String selfNickName = AdLandingPagesProxy.getInstance().getSelfNickName();
            if (TextUtils.isEmpty(string)) {
                SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
                Context context2 = adLandingHBCardComponent.f155306d;
                SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
                string = context2.getString(R.string.j7e);
            }
            if (!TextUtils.isEmpty(selfNickName)) {
                string = selfNickName + string;
            }
            String str2 = string;
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", "onShareGiveCard, xml=" + str + ", shareTitle=" + str2 + ", compSubType=" + AdLandingHBCardComponent.O(adLandingHBCardComponent).f315133p, null);
            String str3 = AdLandingHBCardComponent.O(adLandingHBCardComponent).shareThumbUrl;
            if (TextUtils.isEmpty(str3)) {
                if (AdLandingHBCardComponent.O(adLandingHBCardComponent).f315133p == 0) {
                    str3 = AdLandingHBCardComponent.O(adLandingHBCardComponent).hbImgUrl;
                    com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", "shareThumbUrl is empty, use hbImgUrl", null);
                } else if (AdLandingHBCardComponent.O(adLandingHBCardComponent).f315133p == 1 && AdLandingHBCardComponent.O(adLandingHBCardComponent).G != null && !TextUtils.isEmpty(AdLandingHBCardComponent.O(adLandingHBCardComponent).G.thumbUrl)) {
                    str3 = AdLandingHBCardComponent.O(adLandingHBCardComponent).G.thumbUrl;
                    com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", "shareThumbUrl is empty, use video.thumbUrl", null);
                }
            }
            SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            Context context3 = adLandingHBCardComponent.f155306d;
            SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = (SnsAdNativeLandingPagesUI) context3;
            String str4 = AdLandingHBCardComponent.O(adLandingHBCardComponent).H;
            snsAdNativeLandingPagesUI.getClass();
            SnsMethodCalculate.markStartTimeMs("shareGiveHbCard", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            if (SnsAdNativeLandingPagesUI.Q7()) {
                snsAdNativeLandingPagesUI.f7(new jc(snsAdNativeLandingPagesUI, str, str2, str4, str3));
                z16 = true;
            } else {
                String str5 = snsAdNativeLandingPagesUI.D;
                z16 = true;
                snsAdNativeLandingPagesUI.f8(str5, null, str, str2, str4, str3);
            }
            SnsMethodCalculate.markEndTimeMs("shareGiveHbCard", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            if (AdLandingHBCardComponent.N(adLandingHBCardComponent) != 3) {
                AdLandingHBCardComponent.P(adLandingHBCardComponent).d(AdLandingHBCardComponent.N(adLandingHBCardComponent), false, 2);
            } else {
                AdLandingHBCardComponent.P(adLandingHBCardComponent).d(2, z16, 2);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHBCardComponent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$4");
    }
}
