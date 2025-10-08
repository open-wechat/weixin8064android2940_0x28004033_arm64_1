package f72;

import com.tencent.mm.plugin.finder.live.controller.gamependant.GamePendantContainer;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class p0 extends x {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(y62.k controller, com.tencent.mm.plugin.lite.s liteAppStore) {
        super(controller, liteAppStore);
        kotlin.jvm.internal.o.g(controller, "controller");
        kotlin.jvm.internal.o.g(liteAppStore, "liteAppStore");
    }

    @Override // f72.x
    public boolean d(long j16, String str, Object obj, int i16) throws JSONException {
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        if (jSONObject == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray("vertical_scroll_rects");
        kotlin.jvm.internal.o.f(jSONArray, "getJSONArray(...)");
        ys4.c.d(jSONArray, new n0(arrayList));
        JSONArray jSONArray2 = jSONObject.getJSONArray("horizontal_scroll_rects");
        kotlin.jvm.internal.o.f(jSONArray2, "getJSONArray(...)");
        ys4.c.d(jSONArray2, new o0(arrayList2));
        GamePendantContainer gamePendantContainer = this.f226338a.f431058p;
        if (gamePendantContainer == null) {
            return false;
        }
        ah0.v.V(new f(gamePendantContainer, arrayList, arrayList2));
        return false;
    }

    @Override // f72.x
    public String e() {
        return "setScrollRangeParams";
    }
}
