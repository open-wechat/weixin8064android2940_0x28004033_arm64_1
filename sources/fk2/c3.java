package fk2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a72;
import wq4.rr2;

/* loaded from: classes2.dex */
public final class c3 {
    public c3(kotlin.jvm.internal.i iVar) {
    }

    public final String a(FinderItem finderItem) throws JSONException {
        String string;
        int iO;
        a72 location;
        String string2;
        rr2 topic;
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        FinderObjectDesc objectDesc = finderItem.getFeedObject().getObjectDesc();
        if (objectDesc == null || (topic = objectDesc.getTopic()) == null || (string = topic.getString(0)) == null) {
            string = "";
        }
        Map mapC = da.c(string, "finder", null);
        if (mapC == null || (iO = x8.O((String) mapC.get(".finder.valuecount"), -1)) < 0) {
            return "[]";
        }
        JSONArray jSONArray = new JSONArray();
        for (int i16 = 0; i16 < iO; i16++) {
            String str = (String) mapC.get(".finder.value" + i16 + ".topic");
            if (!x8.K0(str)) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("topic", str);
                    jSONObject.put("type", 1);
                    jSONObject.put("count", 0);
                    jSONArray.put(jSONObject);
                } catch (Exception unused) {
                }
            }
        }
        FinderObjectDesc objectDesc2 = finderItem.getFeedObject().getObjectDesc();
        if (objectDesc2 != null && (location = objectDesc2.getLocation()) != null && (string2 = location.getString(2)) != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("topic", string2);
                jSONObject2.put("type", 2);
                jSONObject2.put("count", 0);
                jSONArray.put(jSONObject2);
            } catch (Exception unused2) {
            }
        }
        String string3 = jSONArray.toString();
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        return string3;
    }
}
