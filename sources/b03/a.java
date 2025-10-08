package b03;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.LinkedList;
import kotlin.Metadata;
import ld2.g2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import wq4.k91;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lb03/a;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class a extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String liteAppId, JSONObject data, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(liteAppId, "liteAppId");
        kotlin.jvm.internal.o.g(data, "data");
        try {
            ((w6) ((f5) n0.c(f5.class))).getClass();
            LinkedList<k91> linkedListB = g2.f297647a.b();
            ((w6) ((f5) n0.c(f5.class))).getClass();
            int integer = k12.b.f285577e.u1().getInteger(4);
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (k91 k91Var : linkedListB) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("nickname", k91Var.getString(0));
                jSONObject2.put("headURL", k91Var.getString(1));
                jSONObject2.put("role", k91Var.getInteger(2));
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("selectRole", integer);
            jSONObject.put("roleArray", jSONArray);
            this.f134947f.d(jSONObject, false);
        } catch (JSONException e16) {
            m2.n("LiteAppJsApiGetFinderAliasInfos", e16, "", new Object[0]);
            this.f134947f.a("fail");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
