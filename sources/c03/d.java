package c03;

import bv4.n0;
import com.tencent.mm.plugin.game.p0;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r53.i3;
import rg0.j1;
import vt2.l1;

/* loaded from: classes.dex */
public class d extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        int iOptInt = jSONObject != null ? jSONObject.optInt("count") : 8;
        m2.j("LiteAppJsApiLoadMoreGamePluginMessages", "invoke loadMoreGamePluginMessages count: %d", Integer.valueOf(iOptInt));
        ((p0) ((l1) n0.c(l1.class))).getClass();
        ArrayList arrayList = (ArrayList) ((u1) ((i3) j1.s(i3.class))).Ka().J1("gh_25d9ac85a4bc", aw2.f.f10097f, iOptInt);
        if (arrayList.isEmpty()) {
            this.f134946e.b("no more message");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            if (i16 == arrayList.size() - 1) {
                l1 l1Var = (l1) n0.c(l1.class);
                long createTime = ((i8) arrayList.get(i16)).getCreateTime();
                ((p0) l1Var).getClass();
                aw2.f.f10097f = createTime;
            }
            arrayList2.add(((p0) ((l1) n0.c(l1.class))).Ma((i8) arrayList.get(i16)));
        }
        m2.j("LiteAppJsApiLoadMoreGamePluginMessages", "loadMoreGamePluginMessages getMsgcount: %d return arr: %d", Integer.valueOf(arrayList.size()), Integer.valueOf(arrayList2.size()));
        HashMap map = new HashMap();
        map.put("messageContent", new JSONArray((Collection) arrayList2));
        m2.j("LiteAppJsApiLoadMoreGamePluginMessages", "messageContent:%s", map.toString());
        this.f134946e.e(map);
    }
}
