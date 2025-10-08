package m94;

import bv4.n0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import java.util.HashMap;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r53.i3;
import rg0.j1;
import rt.a0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lm94/b;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-topstory_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class b extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("MicroMsg.LiteAppJsApiBatchGetUserIcon", jSONObject != null ? jSONObject.toString() : null, null);
        if (jSONObject != null) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("usernameList");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                m2.j("MicroMsg.LiteAppJsApiBatchGetUserIcon", "empty usernameList", null);
                this.f134947f.a("empty usernameList");
                return;
            }
            HashMap map = new HashMap();
            int length = jSONArrayOptJSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
                String strOptString = jSONArrayOptJSONArray.optString(i16);
                d3 d3VarQ = o3VarFa.q(strOptString);
                if (d3VarQ == null) {
                    m2.j("MicroMsg.LiteAppJsApiBatchGetUserIcon", "unable to find contact with name " + strOptString, null);
                    kotlin.jvm.internal.o.d(strOptString);
                    map.put(strOptString, "");
                } else {
                    ((w) ((a0) n0.c(a0.class))).getClass();
                    q0 q0VarQ0 = b1.ma().q0(d3VarQ.h1());
                    String strD = q0VarQ0 != null ? q0VarQ0.d() : null;
                    if (strD == null) {
                        strD = "";
                    }
                    if (strD.length() == 0) {
                        m2.j("MicroMsg.LiteAppJsApiBatchGetUserIcon", "no icon url for username " + strOptString, null);
                        kotlin.jvm.internal.o.d(strOptString);
                        map.put(strOptString, "");
                    } else {
                        kotlin.jvm.internal.o.d(strOptString);
                        map.put(strOptString, strD);
                    }
                }
            }
            if (map.isEmpty()) {
                this.f134947f.a("none of the usernames have icon");
                return;
            }
            com.tencent.mm.plugin.lite.api.o oVar = this.f134947f;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("icons", new JSONObject(map));
            oVar.d(jSONObject2, false);
        }
    }
}
