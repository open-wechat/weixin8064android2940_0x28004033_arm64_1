package d34;

import ah0.v;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.protobuf.g;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import wq4.is3;
import wq4.j17;
import wq4.js3;

/* loaded from: classes8.dex */
public final class c extends z0 {
    public static final int CTRL_INDEX = 79;
    public static final String NAME = "operateWXData";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(l component, JSONObject data) {
        o.g(component, "component");
        o.g(data, "data");
        is3 is3Var = new is3();
        is3Var.f401843d = component.getAppId();
        String strOptString = data.optString("data");
        o.f(strOptString, "optString(...)");
        byte[] bytes = strOptString.getBytes(wk5.c.f393260a);
        o.f(bytes, "getBytes(...)");
        is3Var.f401844e = new g(bytes, 0, bytes.length);
        is3Var.f401847h = 0;
        is3Var.f401846g = 0;
        is3Var.f401845f = "";
        is3Var.f401849m = 0;
        j17 j17Var = new j17();
        j17Var.f402036e = s51.a.CTRL_INDEX;
        is3Var.f401848i = j17Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = is3Var;
        lVar.f66575b = new js3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/js-operatewxdata";
        lVar.f66577d = 1133;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        v.J(null, new b(lVar.a()));
        Object[] objArr = new Object[0];
        HashMap map = new HashMap();
        String str = objArr.length > 0 ? String.format("ok", objArr) : "ok";
        map.putAll(new HashMap());
        String strR = r(str, map);
        o.f(strR, "makeReturnJson(...)");
        return strR;
    }
}
