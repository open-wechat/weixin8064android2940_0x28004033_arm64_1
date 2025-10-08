package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class b extends com.tencent.mm.plugin.appbrand.jsapi.f {

    /* renamed from: g, reason: collision with root package name */
    public boolean f76609g;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        boolean zC;
        if (C(lVar)) {
            zC = true;
        } else {
            if (this.f76609g) {
                lVar.a(i16, o("fail:system permission denied"));
            } else {
                Activity activity = lVar.getContext() instanceof Activity ? (Activity) lVar.getContext() : null;
                if (activity == null) {
                    m2.e("MicroMsg.AppBrand.BaseLbsAsyncJsApi", "operateRecorder, pageContext is null", null);
                    lVar.a(i16, o("fail:internal error invalid android context"));
                } else {
                    zC = ue.h.a(activity).c(lVar, "android.permission.ACCESS_FINE_LOCATION", new a(this, lVar, jSONObject, i16));
                }
            }
            zC = false;
        }
        if (!zC) {
            m2.e("MicroMsg.AppBrand.BaseLbsAsyncJsApi", "%s requestPermission fail", k());
        } else if (jSONObject != null) {
            D(lVar, jSONObject, i16);
        } else {
            m2.e("MicroMsg.AppBrand.BaseLbsAsyncJsApi", "%s invalid data", k());
            lVar.a(i16, o("fail:invalid data"));
        }
    }

    public final boolean C(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        Context context = lVar.getContext();
        if (context == null) {
            context = a3.f181960a;
        }
        return ue.u.b(context, lVar, "android.permission.ACCESS_FINE_LOCATION");
    }

    public abstract void D(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16);
}
