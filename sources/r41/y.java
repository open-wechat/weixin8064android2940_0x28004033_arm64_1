package r41;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class y extends c41.h {
    public static final int CTRL_INDEX = 83;
    public static final String NAME = "updateCanvas";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.optInt("canvasId");
    }
}
