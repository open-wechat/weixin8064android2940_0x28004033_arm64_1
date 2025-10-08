package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.feature.emoji.EmoticonJsApiDownloadModel;
import com.tencent.mm.feature.emoji.api.o6;
import java.util.ArrayList;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/r1;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class r1 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("emoticonInfos") : null;
        Integer numValueOf = jSONObject != null ? Integer.valueOf(jSONObject.optInt("opType")) : null;
        int iOptInt = jSONObject != null ? jSONObject.optInt("operationScene") : 0;
        JSONArray jSONArrayOptJSONArray2 = jSONObject != null ? jSONObject.optJSONArray("downloadTypes") : null;
        if (str == null || jSONArrayOptJSONArray == null || numValueOf == null) {
            this.f134947f.a("emoticonStoreOperation:fail_missing arguments");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LIteAppJsApiEmoticonStoreOperation", "invoke: " + c(), null);
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            ys4.c.d(jSONArrayOptJSONArray2, new p1(arrayList));
        }
        o6 o6Var = (o6) bv4.n0.c(o6.class);
        long j16 = this.f134946e.f335423a;
        ((com.tencent.mm.feature.emoji.r3) o6Var).getClass();
        if (j16 != 0) {
            EmoticonJsApiDownloadModel.f62205h.a(j16).f62207d = j16;
        }
        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new q1(jSONArrayOptJSONArray, numValueOf, this, iOptInt, arrayList, null), 3, null);
    }
}
