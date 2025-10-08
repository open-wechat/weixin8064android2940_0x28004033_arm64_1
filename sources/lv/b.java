package lv;

import bu0.l;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.n0;
import yt.p2;

/* loaded from: classes8.dex */
public final class b extends b0 {
    @Override // l23.c0
    public String f() {
        return "getAllDynamicCardInfo";
    }

    @Override // l23.b0
    public void s(a0 data) throws JSONException {
        o.g(data, "data");
        String instanceName = e().f302069a;
        o.g(instanceName, "instanceName");
        String strO0 = n0.o0(instanceName, "-", instanceName);
        int i16 = o.b(strO0, "MagicBrandService") ? 2 : o.b(strO0, "MagicAdBrandService") ? 1 : 0;
        if (data.optBoolean("isRec")) {
            i16 = 3;
        }
        m2.j("MBJsApiGetAllDynamicCardInfo", "bizName:".concat(strO0), null);
        JSONArray jSONArray = new JSONArray();
        for (l lVar : ((av.b) ((p2) bv4.n0.c(p2.class))).aa(i16)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msgId", lVar.f17881a);
            jSONObject.put("frameSetName", lVar.f17882b);
            jSONObject.put("frameSetData", lVar.f17883c);
            jSONObject.put("pos", lVar.f17884d);
            if (i16 == 3) {
                jSONObject.put("cardId", lVar.f17885e);
                jSONObject.put("subPos", lVar.f17886f);
            }
            jSONArray.put(jSONObject);
        }
        di5.l lVarR = r();
        a0 a0Var = new a0();
        a0Var.put("dynamicCardInfo", jSONArray);
        m(a0Var);
        lVarR.invoke(a0Var);
    }
}
