package dx0;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.newadplayable.mb.jsapi.jsevent.MbJsEventOnPlayableCustomEventNew;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class i extends com.tencent.mm.plugin.appbrand.jsapi.f {

    @Deprecated
    public static final int CTRL_INDEX = 1402;

    @Deprecated
    public static final String NAME = "predownloadPlayablePackage";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l component, JSONObject jSONObject, int i16) throws JSONException {
        o.g(component, "component");
        String strOptString = jSONObject != null ? jSONObject.optString("extra") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        m2.j("MicroMsg.MagicNewPlayable.JsApiPredownloadPlayablePackage", "playableService invoke", null);
        ((ix0.k) ((ix0.i) n0.c(ix0.i.class))).ma(null, new f(component));
        ix0.i iVar = (ix0.i) n0.c(ix0.i.class);
        String str = new MbJsEventOnPlayableCustomEventNew().f139165d;
        lf0.g gVar = new lf0.g();
        gVar.h("eventName", "downloadPlayablePackage");
        gVar.h("data", strOptString);
        String string = gVar.toString();
        o.f(string, "toString(...)");
        ((ix0.k) iVar).fa(str, string);
        ((y) component).getRuntime().M.a(new h(component));
        String str2 = TextUtils.isEmpty(null) ? "ok" : null;
        String str3 = str2 != null ? str2 : "";
        String str4 = z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        component.a(i16, u(str3, jSONObject2));
    }
}
