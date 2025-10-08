package x41;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c extends c41.f {
    public static final int CTRL_INDEX = 512;
    public static final String NAME = "removePositioningContainer";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("containerId");
    }
}
