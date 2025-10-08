package com.tencent.mm.plugin.lite.jsapi.comms;

import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/w2;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class w2 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        Integer numValueOf = jSONObject != null ? Integer.valueOf(jSONObject.optInt("biz")) : null;
        if (str == null || numValueOf == null) {
            this.f134947f.a("limitedModeStatus:fail_missing arguments");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiLimitedModeStatus", "invoke: " + c(), null);
        JSONObject jSONObject2 = new JSONObject();
        int iIntValue = numValueOf.intValue();
        if (iIntValue == 1) {
            ((ea0.e) ((fa0.e) bv4.n0.c(fa0.e.class))).getClass();
            jSONObject2.put(oa.b.LEVEL, ((l44.a0) bv4.n0.c(l44.a0.class)).X7());
        } else if (iIntValue == 2) {
            ((ea0.e) ((fa0.e) bv4.n0.c(fa0.e.class))).getClass();
            jSONObject2.put(oa.b.LEVEL, ((l44.a0) bv4.n0.c(l44.a0.class)).Ob());
        } else if (iIntValue == 3) {
            ((ea0.e) ((fa0.e) bv4.n0.c(fa0.e.class))).getClass();
            jSONObject2.put(oa.b.LEVEL, ((l44.a0) bv4.n0.c(l44.a0.class)).D3());
        } else if (iIntValue != 12) {
            jSONObject2.put(oa.b.LEVEL, ((ea0.e) ((fa0.e) bv4.n0.c(fa0.e.class))).isTeenMode() ? 2 : 1);
        } else {
            ((ea0.e) ((fa0.e) bv4.n0.c(fa0.e.class))).getClass();
            jSONObject2.put(oa.b.LEVEL, ((l44.a0) bv4.n0.c(l44.a0.class)).De());
        }
        this.f134947f.d(jSONObject2, false);
    }
}
