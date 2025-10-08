package com.tencent.mm.plugin.appbrand.utils;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class w4 implements vm4.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ee1.c f85351a;

    public w4(ee1.c cVar) {
        this.f85351a = cVar;
    }

    @Override // vm4.j
    public void a(float f16) {
    }

    @Override // vm4.j
    public void b(int i16, String text) throws JSONException {
        kotlin.jvm.internal.o.g(text, "text");
        ee1.c cVar = this.f85351a;
        if (cVar != null) {
            com.tencent.mm.plugin.appbrand.widget.input.v3 v3Var = (com.tencent.mm.plugin.appbrand.widget.input.v3) cVar;
            if (i16 == 66) {
                com.tencent.mm.plugin.appbrand.widget.input.x3 x3Var = v3Var.f86441a;
                if (x3Var.f86456h != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            if (text instanceof lf0.d) {
                                jSONObject.put("value", ((lf0.d) text).f298018a);
                            } else {
                                jSONObject.put("value", text);
                            }
                            int i17 = x3Var.f86457i;
                            if (i17 != -1) {
                                try {
                                    jSONObject.put("inputId", i17);
                                } catch (JSONException e16) {
                                    throw new lf0.f(e16);
                                }
                            }
                            x3Var.f86456h.g("onKeyboardConfirm", jSONObject.toString());
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWcPayNumberKeyboardPanel", "dispatch enter text:%s inputid:%s", text, Integer.valueOf(x3Var.f86457i));
                        } catch (JSONException e17) {
                            throw new lf0.f(e17);
                        }
                    } catch (lf0.f e18) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandWcPayNumberKeyboardPanel", "", e18.getMessage());
                    }
                }
            }
        }
    }
}
