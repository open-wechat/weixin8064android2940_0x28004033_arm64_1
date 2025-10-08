package d33;

import l23.a0;
import l23.b0;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public final class o extends b0 {
    @Override // l23.c0
    public String f() {
        return "preloadFinderVideo";
    }

    @Override // l23.b0
    public void s(a0 data) {
        kotlin.jvm.internal.o.g(data, "data");
        JSONArray jSONArrayOptJSONArray = data.optJSONArray("preloadFinderList");
        if (jSONArrayOptJSONArray != null) {
            ys4.c.d(jSONArrayOptJSONArray, n.f207795d);
        }
    }
}
