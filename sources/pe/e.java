package pe;

import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.y;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class e extends f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "preloadSkylineView";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        y env = (y) lVar;
        o.g(env, "env");
        env.p(new d(env, i16, this));
    }
}
