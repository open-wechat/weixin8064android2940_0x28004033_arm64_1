package com.tencent.mm.plugin.appbrand.jsapi;

import android.util.Base64;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService$setTextStatusWithCallback$setStatusCallbackForJSAPI$1;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import java.util.LinkedList;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/i1;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/jsapi/SetTextStatusParams;", "setTextStatusParams", "Ls44/d1;", "b", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class i1 extends com.tencent.mm.plugin.appbrand.ipc.v {
    private final s44.d1 b(SetTextStatusParams setTextStatusParams) throws JSONException {
        LinkedList linkedList = new LinkedList();
        e64.j0 j0Var = new e64.j0();
        j0Var.f219189d = "7";
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", setTextStatusParams.f74251n);
        String str = setTextStatusParams.f74252o;
        jSONObject.put(gl.d4.COL_USERNAME, str);
        String str2 = setTextStatusParams.f74247g;
        jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, str2);
        int i16 = setTextStatusParams.f74254q;
        jSONObject.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, i16);
        int i17 = setTextStatusParams.f74253p;
        jSONObject.put("versionType", i17);
        String str3 = setTextStatusParams.f74256s;
        jSONObject.put("headImageURL", str3);
        String str4 = setTextStatusParams.f74258u;
        jSONObject.put(WxaLiteAppInfo.KEY_EXTRA_DATA, str4);
        j0Var.f219191f = jSONObject.toString();
        e64.x1 x1Var = new e64.x1();
        String str5 = setTextStatusParams.f74251n;
        x1Var.f219380d = str5;
        x1Var.f219381e = str2;
        x1Var.f219382f = str;
        x1Var.f219383g = i17;
        x1Var.f219384h = i16;
        x1Var.f219385i = str3;
        x1Var.f219386m = str4;
        j0Var.f219192g = Base64.encodeToString(x1Var.toByteArray(), 2);
        linkedList.add(j0Var);
        e64.j0 j0Var2 = new e64.j0();
        j0Var2.f219189d = "3";
        j0Var2.f219191f = "https://support.weixin.qq.com/security/readtemplate?t=w_security_center_website/upgrade&scene=1#wechat_redirect";
        linkedList.add(j0Var2);
        s44.c1 c1Var = new s44.c1();
        c1Var.g(setTextStatusParams.f74255r);
        c1Var.e("http://wxapp.tc.qq.com/258/20304/stodownload?m=78b18448b71e7f791aad33ecee51e533&filekey=30340201010420301e0202010204025348041078b18448b71e7f791aad33ecee51e53302020ad5040d00000004627466730000000131&hy=SH&storeid=32303231303432373134313731383030306535393731303030303030303037636638353130393030303030313032&bizid=1023");
        c1Var.d(setTextStatusParams.f74249i);
        c1Var.b(setTextStatusParams.f74244d);
        c1Var.f351811a.f218981e = setTextStatusParams.f74245e;
        c1Var.h(setTextStatusParams.f74248h);
        c1Var.a(setTextStatusParams.f74246f);
        c1Var.f351811a.f218994u = setTextStatusParams.f74250m;
        c1Var.c(linkedList);
        if (setTextStatusParams.f74257t) {
            c1Var.f(str5 + "@minigame");
        } else {
            c1Var.f(str5 + "@weapp");
        }
        s44.d1 d1Var = c1Var.f351811a;
        kotlin.jvm.internal.o.f(d1Var, "build(...)");
        return d1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) throws JSONException {
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof DoSetTextStatusRequest)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiSetTextStatus", "handleRequest, request is not DoSetTextStatusRequest", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiSetTextStatus", "handleRequest, setTextStatus", null);
        s44.d1 d1VarB = b(((DoSetTextStatusRequest) appBrandProxyUIProcessTask$ProcessRequest).getSetTextStatusParams());
        if (!d1VarB.f218995v) {
            d1VarB.f218995v = true;
        }
        ja0.g0 g0Var = (ja0.g0) bv4.n0.c(ja0.g0.class);
        if (g0Var != null) {
            ((StatusThirdShareFeatureService) g0Var).sa(getActivityContext(), d1VarB, new StatusThirdShareFeatureService$setTextStatusWithCallback$setStatusCallbackForJSAPI$1(new h1(this)));
        }
        finishProcess(new EmptyResult());
    }
}
