package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.feature.emoji.EmoticonJsApiDownloadModel;
import com.tencent.mm.feature.emoji.api.o6;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/t1;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class t1 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        int i16;
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("pids") : null;
        if (str == null || jSONArrayOptJSONArray == null) {
            this.f134947f.a("emoticonStoreStatus:fail_missing arguments");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonStoreStatus", "invoke emoticonStoreStatus: " + c() + ", " + this.f134946e.f335423a + ", " + str, null);
        o6 o6Var = (o6) bv4.n0.c(o6.class);
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        long j16 = this.f134946e.f335423a;
        ((com.tencent.mm.feature.emoji.r3) o6Var).getClass();
        if (j16 != 0) {
            EmoticonJsApiDownloadModel.f62205h.a(j16).f62207d = j16;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i17 = 0; i17 < length; i17++) {
            String string = jSONArrayOptJSONArray.getString(i17);
            kotlin.jvm.internal.o.f(c(), "getContext(...)");
            long j17 = this.f134946e.f335423a;
            kotlin.jvm.internal.o.d(string);
            boolean zT = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).T(string);
            EmoticonJsApiDownloadModel.f62205h.a(j17).f62208e.add(string);
            float f16 = 0.0f;
            if (zT) {
                i16 = 3;
            } else {
                int iB = ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).sa().b(string);
                if (iB >= 0 && iB < 101) {
                    f16 = iB / 100.0f;
                    i16 = 2;
                } else {
                    i16 = 1;
                }
            }
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("status", i16);
            if (i16 == 2) {
                jSONObject4.put("progress", Float.valueOf(f16));
            }
            jSONObject3.put(string, jSONObject4);
        }
        jSONObject2.put("result", jSONObject3);
        this.f134947f.d(jSONObject2, false);
    }
}
