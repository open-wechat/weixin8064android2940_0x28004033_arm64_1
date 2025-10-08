package d81;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class v extends c41.h {

    @Deprecated
    public static final int CTRL_INDEX = -2;

    @Deprecated
    public static final String NAME = "updateHTMLVConsoleView";

    @Override // c41.i
    public int H(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        return data.optInt("htmlId");
    }
}
