package xh4;

import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.z8;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lxh4/c;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class c extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        String strOptString;
        StringBuilder sb6 = new StringBuilder("invoke, reqData: ");
        sb6.append(jSONObject != null ? jSONObject.toString() : null);
        m2.j("MicroMsg.LiteAppJsApiDisposeUniformReddot", sb6.toString(), null);
        try {
            ArrayList arrayList = new ArrayList();
            if (jSONObject != null && (strOptString = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH)) != null) {
                arrayList.add(strOptString);
            }
            if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("paths")) != null) {
                if (!(jSONArrayOptJSONArray.length() > 0)) {
                    jSONArrayOptJSONArray = null;
                }
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        String strOptString2 = jSONArrayOptJSONArray.optString(i16);
                        if (strOptString2 != null) {
                            arrayList.add(strOptString2);
                        }
                    }
                }
            }
            z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                z8VarKe.Q((String) it.next());
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("retCode", 0);
            m2.j("MicroMsg.LiteAppJsApiDisposeUniformReddot", "invoke, disposeAllPaths: " + arrayList, null);
            this.f134947f.d(jSONObject2, false);
        } catch (Exception e16) {
            m2.n("MicroMsg.LiteAppJsApiDisposeUniformReddot", e16, "invoke", new Object[0]);
            this.f134947f.a("Error");
        }
    }
}
