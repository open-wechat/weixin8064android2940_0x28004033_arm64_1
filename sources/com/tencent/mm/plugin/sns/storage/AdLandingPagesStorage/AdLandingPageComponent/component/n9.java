package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import kotlin.Result;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class n9 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f155645d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f155646e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9(kotlin.jvm.internal.c0 c0Var, kotlinx.coroutines.q qVar) {
        super(3);
        this.f155645d = c0Var;
        this.f155646e = qVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestQR$1$geoResult$1$resultCallback$1");
        Map map = (Map) obj3;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestQR$1$geoResult$1$resultCallback$1");
        kotlinx.coroutines.q qVar = this.f155646e;
        kotlin.jvm.internal.c0 c0Var = this.f155645d;
        if (map == null || !kotlin.jvm.internal.o.b(map.get("ret"), 0)) {
            x9.f156101e.a();
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingQRCodeBtnCompDelegate", "requestGeoLocation failed", null);
            if (!c0Var.f292771d) {
                c0Var.f292771d = true;
                ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(new k9(false, null)));
            }
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("latitude", map.get("latitude"));
            jSONObject.put("longitude", map.get("longitude"));
            x9.f156101e.a();
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingQRCodeBtnCompDelegate", "requestGeoLocation res = " + jSONObject, null);
            if (!c0Var.f292771d) {
                c0Var.f292771d = true;
                Result.Companion companion = Result.INSTANCE;
                ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(new k9(true, jSONObject.toString())));
            }
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestQR$1$geoResult$1$resultCallback$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestQR$1$geoResult$1$resultCallback$1");
        return f0Var;
    }
}
