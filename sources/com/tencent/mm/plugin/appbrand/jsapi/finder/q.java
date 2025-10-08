package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class q extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1493;
    public static final String NAME = "getFinderWidget";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        View viewFindViewById;
        boolean zB;
        com.tencent.mm.plugin.appbrand.page.z zVar;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        if (c0Var == null) {
            return;
        }
        try {
            k6 k6VarI0 = c0Var.I0();
            if (k6VarI0 == null || (zVar = k6VarI0.f70485u1) == null) {
                viewFindViewById = null;
            } else {
                ViewGroup viewGroupN = zVar.n(0, false, false);
                Objects.requireNonNull(viewGroupN);
                viewFindViewById = viewGroupN.findViewById(R.id.f39852wx);
            }
            if (!(viewFindViewById instanceof ViewGroup) || ((ViewGroup) viewFindViewById).getChildCount() <= 0) {
                zB = false;
            } else {
                m2.j("MicroMsg.JsApiGetFinderWidget", "container.getChildAt(0).tag:" + ((ViewGroup) viewFindViewById).getChildAt(0).getTag(), null);
                zB = kotlin.jvm.internal.o.b(((ViewGroup) viewFindViewById).getChildAt(0).getTag(), "isFinderWidget");
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("hasFinderWidget", zB);
            String str = TextUtils.isEmpty(null) ? "ok" : null;
            if (str == null) {
                str = "";
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, u(str, jSONObject2));
        } catch (Exception e17) {
            m2.n("MicroMsg.JsApiGetFinderWidget", e17, "getFinderWidget error, " + e17, new Object[0]);
            c0Var.a(i16, o("fail:" + e17));
        }
    }
}
