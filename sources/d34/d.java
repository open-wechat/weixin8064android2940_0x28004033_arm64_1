package d34;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d extends z0 {
    public static final int CTRL_INDEX = 644;
    public static final String NAME = "preloadMiniProgramEnv";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(l component, JSONObject data) {
        o.g(component, "component");
        o.g(data, "data");
        m2.j("MicroMsg.SurfaceApp.JsApiPreloadMiniProgramEnv", "preloadEnv", null);
        ((h4) n0.c(h4.class)).ze(r5.f83600x);
        Object[] objArr = new Object[0];
        HashMap map = new HashMap();
        String str = objArr.length > 0 ? String.format("ok", objArr) : "ok";
        map.putAll(new HashMap());
        String strR = r(str, map);
        o.f(strR, "makeReturnJson(...)");
        return strR;
    }
}
