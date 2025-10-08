package r61;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class h extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "kvReport";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.Finder.JsApiKvReport", NAME, null);
        if (jSONObject == null) {
            lVar.a(i16, o("fail:data is null"));
            return;
        }
        int iOptInt = jSONObject.optInt("logId");
        String strOptString = jSONObject.optString("logStr");
        if (iOptInt <= 0 || x8.K0(strOptString)) {
            lVar.a(i16, o("fail:logId error or logStr null"));
            return;
        }
        m2.j("MicroMsg.Finder.JsApiKvReport", "%s %s", Integer.valueOf(iOptInt), strOptString);
        ql3.f.INSTANCE.kvStat(iOptInt, strOptString);
        lVar.a(i16, o("ok"));
    }
}
