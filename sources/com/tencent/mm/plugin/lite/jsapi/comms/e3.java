package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import com.tencent.pigeon.biz.PersonalCenterJumpPhotoInfo;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class e3 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiOpenBizTimelinePublish", "invoke " + jSONObject.toString(), null);
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray = jSONObject.getJSONArray("localIds");
            jSONObject.put("mpPublishAction", 2);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("LiteAppJsApiOpenBizTimelinePublish", e16, "getJSONArray fail", new Object[0]);
        }
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiOpenBizTimelinePublish", "localIds is null", null);
        } else {
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                arrayList.add(new PersonalCenterJumpPhotoInfo(((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qb(str, this.f134946e.f335423a, jSONArray.optString(i16)), null, null, null, null, null, null, null));
            }
        }
        d3 d3Var = new d3(this);
        xj.k kVar = (xj.k) bv4.n0.c(xj.k.class);
        Context context = c();
        sv.n nVar = (sv.n) kVar;
        nVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        nVar.aa(context, jSONObject, arrayList, d3Var);
    }
}
