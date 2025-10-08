package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.app.Activity;
import android.content.Context;
import c70.h3;
import com.tencent.mm.feature.performance.c2;
import com.tencent.mm.feature.performance.r2;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/biz/l0;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/plugin/appbrand/jsapi/biz/JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet;", "<init>", "()V", "plugin-luggage-wechat-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class l0 implements com.tencent.mm.ipcinvoker.i<IPCString, JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r callback) throws JSONException {
        IPCString data = (IPCString) obj;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        try {
            JSONObject jSONObject = new JSONObject(data.f64406d);
            boolean zOptBoolean = jSONObject.optBoolean("useDraft", false);
            if (jSONObject.has("draftType") && jSONObject.has("draftScene")) {
                rl.m mVar = (rl.m) bv4.n0.c(rl.m.class);
                int iOptInt = jSONObject.optInt("draftType");
                String strOptString = jSONObject.optString("draftScene");
                kotlin.jvm.internal.o.f(strOptString, "optString(...)");
                zOptBoolean = ((gk1.r) mVar).da(iOptInt, strOptString);
            }
            boolean z16 = zOptBoolean;
            m2.j("MicroMsg.JsApiOpenBizPublishImageForAppBrand", "invoke in MM process\uff0c useDraft: " + z16, null);
            ((c2) ((h3) bv4.n0.c(h3.class))).getClass();
            WeakReference weakReference = r2.f63707d;
            Context context = weakReference != null ? (Activity) weakReference.get() : null;
            if (context == null) {
                context = a3.f181960a;
            }
            xj.i iVar = (xj.i) bv4.n0.c(xj.i.class);
            kotlin.jvm.internal.o.d(context);
            ((sv.h) iVar).aa(context, new j0(callback, jSONObject, this, z16, context));
        } catch (Exception unused) {
            m2.e("MicroMsg.JsApiOpenBizPublishImageForAppBrand", "parse json error", null);
            callback.a(new JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet(false, "parse json error", new IPCString("")));
        }
    }
}
