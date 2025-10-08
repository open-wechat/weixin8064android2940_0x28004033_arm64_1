package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;
import pp2.ua;

/* loaded from: classes4.dex */
public class a implements pp2.g5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f154246a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdLandingPagesProxy f154247b;

    public a(AdLandingPagesProxy adLandingPagesProxy, long j16) {
        this.f154247b = adLandingPagesProxy;
        this.f154246a = j16;
    }

    @Override // pp2.g5
    public void a(ua uaVar) {
        String string;
        SnsMethodCalculate.markStartTimeMs("onDone", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$10");
        if (uaVar != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("followType", 1);
                jSONObject.put("followFlg", ((b32.s1) uaVar).field_follow_Flag);
                jSONObject.put("followNum", ((b32.s1) uaVar).field_friendFollowCount);
                jSONObject.put("feedNum", ((b32.s1) uaVar).field_feedCount);
                jSONObject.put("errCode", ((b32.s1) uaVar).f11637x2 ? 0 : 1);
                string = jSONObject.toString();
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "getAdFinderContactMM, exp is " + th6.toString(), null);
            }
        } else {
            string = "";
        }
        this.f154247b.CLIENT_CALL("onGetBtnAdFinderContact", Long.valueOf(this.f154246a), string);
        SnsMethodCalculate.markEndTimeMs("onDone", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$10");
    }
}
