package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/channels/JsApiEcdSaSign$SignRequest;", "kotlin.jvm.PlatformType", "request", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/plugin/appbrand/jsapi/channels/JsApiEcdSaSign$SignResult;", "callback", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/plugin/appbrand/jsapi/channels/JsApiEcdSaSign$SignRequest;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class h<InputType, ResultType> implements com.tencent.mm.ipcinvoker.i {

    /* renamed from: d, reason: collision with root package name */
    public static final h f75708d = new h();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Exception e16;
        String str;
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(((JsApiEcdSaSign$SignRequest) obj).f75678d);
            str = "|AppId=" + jSONObject.optString("appId");
        } catch (Exception e17) {
            e16 = e17;
            str = "";
        }
        try {
            String strOptString = jSONObject.optString("signText");
            m2.j("MicroMsg.AppBrand.JsApiEcdSaSign", "signText :" + strOptString + str, null);
            byte[] bytes = com.tencent.mm.network.j.f67910e.c(strOptString + str).getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            String strEncodeToString = Base64.encodeToString(bytes, 0);
            if (rVar != null) {
                kotlin.jvm.internal.o.d(strEncodeToString);
                rVar.a(new JsApiEcdSaSign$SignResult(strEncodeToString, str));
            }
        } catch (Exception e18) {
            e16 = e18;
            m2.n("MicroMsg.AppBrand.JsApiEcdSaSign", e16, "handleRequest fail", new Object[0]);
            if (rVar != null) {
                rVar.a(new JsApiEcdSaSign$SignResult("", str));
            }
        }
    }
}
