package w31;

import android.app.Activity;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.address.AddressSelectorContract$SelectRequest;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class x extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "showAddressPickerView";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject data, int i16) {
        ArrayList arrayList;
        y env = (y) lVar;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        Activity activityA = mt4.a.a(env.getF139119d());
        if (activityA == null) {
            env.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        JSONArray jSONArrayOptJSONArray = data.optJSONArray("current");
        if (jSONArrayOptJSONArray != null) {
            arrayList = new ArrayList(jSONArrayOptJSONArray.length());
            int length = jSONArrayOptJSONArray.length();
            for (int i17 = 0; i17 < length; i17++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i17, "undefined"));
            }
        } else {
            arrayList = null;
        }
        try {
            f fVar = (f) n0.c(f.class);
            c cVarA = c.f388741e.a(data.optString("mode"));
            if (cVarA == null) {
                cVarA = c.f388744h;
            }
            ((l) fVar).da(activityA, new AddressSelectorContract$SelectRequest(cVarA, arrayList, true), new v(env, i16, this), new w(env, i16, this));
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiShowAddressPickerView", "invoke appId:" + env.getAppId() + ", callbackId:" + i16 + ", get exception:" + e16, null);
            StringBuilder sb6 = new StringBuilder("fail ");
            sb6.append(e16);
            env.a(i16, o(sb6.toString()));
        }
    }
}
