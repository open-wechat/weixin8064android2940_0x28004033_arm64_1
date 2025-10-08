package q51;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import r51.b3;
import r51.c3;
import r51.f3;

/* loaded from: classes11.dex */
public class p1 extends c41.f {
    public static final int CTRL_INDEX = 3;
    public static final String NAME = "removeMap";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return c3.c(jSONObject);
    }

    @Override // c41.f
    public boolean J(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiRemoveMap", "data is null", null);
            return false;
        }
        b3.a(6);
        if (f3.a(tVar.getAppId(), c3.b(tVar, jSONObject))) {
            b3.a(7);
            return true;
        }
        b3.a(8);
        return true;
    }
}
