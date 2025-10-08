package r41;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class w extends c41.f {
    public static final int CTRL_INDEX = 68;
    public static final String NAME = "removeCanvas";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.optInt("canvasId");
    }
}
