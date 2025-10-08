package l23;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a0 extends JSONObject {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(String data) {
        super(data);
        kotlin.jvm.internal.o.g(data, "data");
    }

    public final String a() {
        if (opt("errCode") == null) {
            return "{\"errMsg\":\"No error code found\", \"errCode\": -3}";
        }
        String string = toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Map map) {
        super(map);
        kotlin.jvm.internal.o.g(map, "map");
    }
}
