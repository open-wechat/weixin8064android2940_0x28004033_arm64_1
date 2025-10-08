package t41;

import com.tencent.mm.plugin.appbrand.extendplugin.g;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a extends g {
    @Override // com.tencent.mm.plugin.appbrand.extendplugin.g
    public String C() {
        return "webgl";
    }

    @Override // com.tencent.mm.plugin.appbrand.extendplugin.g
    public int D(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optInt("canvasId", -1);
        }
        return -1;
    }
}
