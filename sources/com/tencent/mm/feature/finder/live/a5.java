package com.tencent.mm.feature.finder.live;

import android.content.Context;
import android.util.Base64;
import android.view.Surface;
import com.tencent.mm.protocal.protobuf.FinderObject;
import org.json.JSONObject;
import wq4.cj1;

/* loaded from: classes8.dex */
public final class a5 implements ga1.e {
    @Override // ga1.e
    public ga1.g b(int i16, String params, Surface surface, ga1.f invoker) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(invoker, "invoker");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveForSkylineService", "create viewId:" + i16 + " params:" + params + " surface:" + surface, null);
        JSONObject jSONObject = new JSONObject(params);
        byte[] bArrDecode = Base64.decode(jSONObject.optString("b64encodedExportBuffer"), 0);
        cj1 cj1Var = new cj1();
        if (bArrDecode == null) {
            cj1Var = null;
        } else {
            try {
                cj1Var.parseFrom(bArrDecode);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        FinderObject finderObjectZf = cj1Var != null ? ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).zf(cj1Var) : null;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("position");
        int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("width") : 0;
        int iOptInt2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("height") : 0;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        u52.d dVar = new u52.d(context, finderObjectZf, surface, iOptInt, iOptInt2);
        ah0.v.V(new u52.c(dVar, new z4(invoker, i16)));
        return new y4(dVar, invoker);
    }
}
