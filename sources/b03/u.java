package b03;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.LinkedList;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import wq4.yq0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lb03/u;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class u extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String liteAppId, JSONObject jSONObject, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(liteAppId, "liteAppId");
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        try {
            String strOptString = jSONObject.optString("items");
            int iOptInt = jSONObject.optInt("batchLoadScene");
            lf0.e eVar = new lf0.e(strOptString);
            LinkedList linkedList = new LinkedList();
            int length = eVar.length();
            if (length > 20) {
                length = 20;
            }
            m2.j("LiteJsApiPreloadFinderFeed", "preload %s", Integer.valueOf(eVar.length()));
            for (int i16 = 0; i16 < length; i16++) {
                yq0 yq0Var = new yq0();
                Object obj = eVar.get(i16);
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.json.InnerJSONObject");
                lf0.c cVar = (lf0.c) obj;
                yq0Var.set(0, Long.valueOf(ah0.v.Y(cVar.getString("feedId"))));
                yq0Var.set(1, cVar.getString("encryptId"));
                yq0Var.set(2, cVar.getString("nonceId"));
                linkedList.add(yq0Var);
            }
            ((w6) ((f5) n0.c(f5.class))).Sf(linkedList, 39, iOptInt);
            this.f134947f.b();
        } catch (JSONException unused) {
            this.f134947f.a("fail");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
