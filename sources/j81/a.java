package j81;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a extends com.tencent.mm.plugin.appbrand.extendplugin.g {
    @Override // com.tencent.mm.plugin.appbrand.extendplugin.g
    public String C() {
        return "camera";
    }

    @Override // com.tencent.mm.plugin.appbrand.extendplugin.g
    public int D(JSONObject jSONObject) {
        return jSONObject.optInt("cameraId");
    }
}
