package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.feature.emoji.api.o6;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/j1;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class j1 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        boolean z17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonSingleStatus", "invoke: " + str + ", " + jSONObject, null);
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("md5s") : null;
        if (jSONArrayOptJSONArray == null) {
            this.f134947f.a("emoticonSingleStatus:fail_missing arguments");
            return;
        }
        LinkedList<String> linkedList = new LinkedList();
        int length = jSONArrayOptJSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            linkedList.add(jSONArrayOptJSONArray.getString(i16));
        }
        ((com.tencent.mm.feature.emoji.r3) ((o6) bv4.n0.c(o6.class))).getClass();
        LinkedList linkedList2 = new LinkedList();
        ArrayList arrayListA = bq.t.g().a();
        for (String str2 : linkedList) {
            if (arrayListA.isEmpty()) {
                z17 = false;
            } else {
                Iterator it = arrayListA.iterator();
                while (it.hasNext()) {
                    if (kotlin.jvm.internal.o.b(((EmojiInfo) it.next()).getMd5(), str2)) {
                        z17 = true;
                        break;
                    }
                }
                z17 = false;
            }
            linkedList2.add(Boolean.valueOf(!z17));
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        int i17 = 0;
        for (Object obj : linkedList) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("canAdd", ((Boolean) linkedList2.get(i17)).booleanValue() ? 1 : 0);
            jSONObject3.put((String) obj, jSONObject4);
            i17 = i18;
        }
        jSONObject2.put("result", jSONObject3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonSingleStatus", "emoticonSingleStatus result: " + jSONObject2, null);
        this.f134947f.d(jSONObject2, false);
    }
}
