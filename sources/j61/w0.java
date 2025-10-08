package j61;

import com.google.android.gms.common.internal.Constants;
import com.tencent.mm.plugin.appbrand.t8;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class w0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 880;
    public static final String NAME = "setNavigateBackInterception";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        t8 t8Var = (t8) lVar;
        if (t8Var == null || jSONObject == null) {
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(Constants.KEY_SCOPES);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            t8Var.a(i16, o("fail:scopes is empty"));
            return;
        }
        ArrayList arrayList = new ArrayList();
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        Iterator it = ji5.p.l(0, jSONArrayOptJSONArray.length()).iterator();
        while (((ji5.j) it).hasNext()) {
            Object obj = jSONArrayOptJSONArray.get(((ph5.x0) it).b());
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type org.json.JSONObject");
            JSONObject jSONObject2 = (JSONObject) obj;
            boolean zOptBoolean = jSONObject2.optBoolean("interception", false);
            c0Var.f292771d |= zOptBoolean;
            try {
                int iOptInt = jSONObject2.optInt("type", 0);
                if (iOptInt == 1) {
                    str = "scene_swipe_back";
                } else if (iOptInt == 2) {
                    str = "scene_back_key_pressed";
                } else if (iOptInt == 3) {
                    str = "scene_actionbar_back";
                } else {
                    if (iOptInt != 4) {
                        throw new IllegalArgumentException("illegal type!");
                    }
                    str = "scene_jsapi_navigate_back";
                }
                arrayList.add(new eb1.m(zOptBoolean, str));
            } catch (IllegalArgumentException unused) {
                t8Var.a(i16, o("fail:illegal type"));
                return;
            }
        }
        t8Var.p(new v0(t8Var.getRuntime().d0().getCurrentPage(), t8Var, c0Var, arrayList, i16, this));
    }
}
