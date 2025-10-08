package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.content.res.Resources;
import android.text.StaticLayout;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class g0 extends com.tencent.mm.plugin.appbrand.jsapi.z0 {
    private static final int CTRL_INDEX = -2;
    private static final String NAME = "measureTextString";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("size");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("label");
        if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject2 == null) {
            return o("fail:invalid data");
        }
        int iJ = zc1.z.j(jSONObjectOptJSONObject, "width", Integer.MAX_VALUE);
        if (iJ < 0) {
            iJ = Integer.MAX_VALUE;
        }
        int iJ2 = zc1.z.j(jSONObjectOptJSONObject, "height", Integer.MAX_VALUE);
        int i16 = iJ2 >= 0 ? iJ2 : Integer.MAX_VALUE;
        b bVar = new b(lVar.getContext() == null ? Resources.getSystem() : lVar.getContext().getResources(), iJ);
        w71.j.b(bVar, jSONObjectOptJSONObject2);
        xg0.g gVarA = bVar.f75956f.a();
        float fMax = 0.0f;
        int i17 = 0;
        while (true) {
            StaticLayout staticLayout = gVarA.f423358k;
            if (i17 >= staticLayout.getLineCount()) {
                float fMin = Math.min(staticLayout.getHeight(), i16);
                HashMap map = new HashMap(2);
                map.put("width", Float.valueOf(((float) Math.ceil(fMax)) / zc1.z.f()));
                map.put("height", Float.valueOf(fMin / zc1.z.f()));
                return r("ok", new f0(this, map));
            }
            fMax = Math.max(fMax, staticLayout.getLineWidth(i17));
            i17++;
        }
    }
}
