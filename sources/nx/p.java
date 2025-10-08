package nx;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r53.i3;
import rg0.j1;

/* loaded from: classes4.dex */
public final class p {

    /* renamed from: a */
    public static final p f314980a = new p();

    public static void a(p pVar, String message, String tag, int i16, Object obj) {
        boolean z16;
        if ((i16 & 2) != 0) {
            tag = "MicroMsg.EcsUtil";
        }
        pVar.getClass();
        kotlin.jvm.internal.o.g(message, "message");
        kotlin.jvm.internal.o.g(tag, "tag");
        RuntimeException runtimeException = new RuntimeException(message);
        if (vs4.c.a()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16) {
            throw runtimeException;
        }
        m2.n(tag, runtimeException, "Ecs Error!!", new Object[0]);
    }

    public final String b(String userName) {
        String strL2;
        kotlin.jvm.internal.o.g(userName, "userName");
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(userName, true);
        if (!d3.d4(userName) && !d3.h4(userName) && !d3.g4(userName)) {
            strL2 = d3VarN != null ? d3VarN.l2() : null;
            return strL2 == null ? "" : strL2;
        }
        String strA = vx0.g.a(d3VarN);
        if (strA == null) {
            strA = "";
        }
        strL2 = d3VarN != null ? d3VarN.l2() : null;
        return (strL2 != null ? strL2 : "").concat(strA);
    }

    public final List c(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            return arrayList;
        }
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            Object objC = jSONArray.get(i16);
            if (objC instanceof JSONObject) {
                objC = d((JSONObject) objC);
            } else if (objC instanceof JSONArray) {
                objC = c((JSONArray) objC);
            }
            kotlin.jvm.internal.o.d(objC);
            arrayList.add(objC);
        }
        return arrayList;
    }

    public final Map d(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        kotlin.jvm.internal.o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objC = jSONObject.get(next);
            kotlin.jvm.internal.o.d(next);
            if (objC instanceof JSONObject) {
                objC = d((JSONObject) objC);
            } else if (objC instanceof JSONArray) {
                objC = c((JSONArray) objC);
            }
            kotlin.jvm.internal.o.d(objC);
            linkedHashMap.put(next, objC);
        }
        return linkedHashMap;
    }

    public final JSONObject e(JSONObject json1, JSONObject json2) throws JSONException {
        kotlin.jvm.internal.o.g(json1, "json1");
        kotlin.jvm.internal.o.g(json2, "json2");
        try {
            JSONObject jSONObject = new JSONObject(json1.toString());
            Iterator<String> itKeys = json2.keys();
            kotlin.jvm.internal.o.f(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = json2.get(next);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                if (jSONObject.has(next)) {
                    Object obj2 = jSONObject.get(next);
                    kotlin.jvm.internal.o.f(obj2, "get(...)");
                    if ((obj2 instanceof JSONObject) && (obj instanceof JSONObject)) {
                        jSONObject.put(next, e((JSONObject) obj2, (JSONObject) obj));
                    }
                } else {
                    jSONObject.put(next, obj);
                }
            }
            return jSONObject;
        } catch (Exception e16) {
            m2.e("MicroMsg.EcsUtil", "mergeJsonObjects exception " + e16, null);
            return new JSONObject();
        }
    }
}
