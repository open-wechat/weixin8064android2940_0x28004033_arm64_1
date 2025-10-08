package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import wq4.zf3;

/* loaded from: classes4.dex */
public class p1 implements com.tencent.mm.plugin.sns.model.t {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f153190a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f153191b;

    /* renamed from: c, reason: collision with root package name */
    public final js3.n f153192c;

    /* renamed from: d, reason: collision with root package name */
    public final int f153193d;

    /* renamed from: e, reason: collision with root package name */
    public final long f153194e = System.currentTimeMillis();

    public p1(AdLandingHBCardComponent adLandingHBCardComponent, qr3.c cVar, js3.n nVar, int i16) {
        this.f153191b = new WeakReference(adLandingHBCardComponent);
        this.f153190a = new WeakReference(cVar);
        this.f153192c = nVar;
        this.f153193d = i16;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        String str;
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback");
        SnsMethodCalculate.markStartTimeMs("parseTwistCardStatusInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetTwistCardStatus");
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneAdGetTwistCardStatus", "parseTwistCardStatusInfo, errType=" + i16 + ", errNo=" + i17, null);
        Bundle bundle = new Bundle();
        if (i16 == 0 && i17 == 0 && obj != null) {
            zf3 zf3Var = new zf3();
            try {
                zf3Var.parseFrom((byte[]) obj);
                bundle.putInt("status", zf3Var.f415987d);
                String str2 = zf3Var.f415988e;
                boolean z16 = x8.f182599a;
                if (str2 == null) {
                    str2 = "";
                }
                bundle.putString("card_id", str2);
                String str3 = zf3Var.f415989f;
                if (str3 == null) {
                    str3 = "";
                }
                bundle.putString("give_card_id", str3);
                bundle.putString("receive_url", zf3Var.f415990g);
                com.tencent.mm.sdk.platformtools.m2.j("NetSceneAdGetTwistCardStatus", "parseTwistCardStatusInfo, status=" + zf3Var.f415987d + ", cardId=" + zf3Var.f415988e + ", giveCardId=" + zf3Var.f415989f + ", jumpUrl=" + zf3Var.f415990g, null);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("NetSceneAdGetTwistCardStatus", "parseTwistCardStatusInfo exp=" + th6.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("parseTwistCardStatusInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetTwistCardStatus");
        int i18 = bundle.getInt("status", -1);
        String string = bundle.getString("card_id", "");
        String string2 = bundle.getString("give_card_id", "");
        String string3 = bundle.getString("receive_url", "");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", "getHBStatus rsp, errType=" + i16 + ", errNo=" + i17 + ", status=" + i18 + ", cardId=" + string + ", giveCardId=" + string2 + ", timeCost=" + (System.currentTimeMillis() - this.f153194e) + ", opType=" + this.f153193d + ", jumpUrl=" + string3, null);
        AdLandingHBCardComponent adLandingHBCardComponent = (AdLandingHBCardComponent) this.f153191b.get();
        qr3.c cVar = (qr3.c) this.f153190a.get();
        if (adLandingHBCardComponent == null || cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingHBCardComponent", "onCallback, hbComp==null or showCard==null", null);
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        Context context = adLandingHBCardComponent.f155306d;
        if (context instanceof SnsAdNativeLandingPagesUI) {
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = (SnsAdNativeLandingPagesUI) context;
            snsAdNativeLandingPagesUI.getClass();
            SnsMethodCalculate.markStartTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            fs3.e eVar = snsAdNativeLandingPagesUI.f157015x2;
            eVar.getClass();
            SnsMethodCalculate.markStartTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
            ((rd5.t0) rd5.t0.f344539d).B(new fs3.d(eVar));
            SnsMethodCalculate.markEndTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
            SnsMethodCalculate.markEndTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        }
        SnsMethodCalculate.markEndTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        js3.o oVar = (js3.o) adLandingHBCardComponent.m();
        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        Context context2 = adLandingHBCardComponent.f155306d;
        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        if (i16 != 0 || i17 != 0 || obj == null) {
            if (this.f153193d == 1) {
                ((rd5.t0) rd5.t0.f344539d).B(new n1(this, context2));
            }
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback");
        } else {
            if (oVar != null && (str = oVar.F) != null && str.equals(string2) && this.f153192c != null) {
                ((rd5.t0) rd5.t0.f344539d).B(new o1(this, i18, cVar, adLandingHBCardComponent, string3, context2));
            }
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback");
        }
    }
}
