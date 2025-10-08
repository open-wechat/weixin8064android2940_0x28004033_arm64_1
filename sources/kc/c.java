package kc;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.q0;

/* loaded from: classes10.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public static /* synthetic */ JSONObject f(c cVar, JSONObject jSONObject, String str, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            jSONObject = null;
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        return cVar.e(jSONObject, str);
    }

    public static /* synthetic */ JSONObject i(c cVar, JSONObject jSONObject, String str, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            jSONObject = null;
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        return cVar.h(jSONObject, str);
    }

    public final JSONObject a(Bundle bundle) throws JSONException {
        if (bundle == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof Bundle) {
                    jSONObject.put(str, a((Bundle) obj));
                } else {
                    jSONObject.put(str, obj);
                }
            }
            return jSONObject;
        } catch (JSONException e16) {
            m2.n("DynamicModuleUtil", e16, "bundleToJson", new Object[0]);
            return null;
        }
    }

    public final void b(JSONObject json, ITransmitKvData kvData) throws JSONException {
        kotlin.jvm.internal.o.g(json, "json");
        kotlin.jvm.internal.o.g(kvData, "kvData");
        Iterator<String> itKeys = json.keys();
        kotlin.jvm.internal.o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = json.get(next);
            if (obj instanceof Integer) {
                kotlin.jvm.internal.o.d(obj);
                kvData.putInt(next, ((Number) obj).intValue());
            } else if (obj instanceof Boolean) {
                kotlin.jvm.internal.o.d(obj);
                kvData.putBool(next, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Long) {
                kotlin.jvm.internal.o.d(obj);
                kvData.putLong(next, ((Number) obj).longValue());
            } else if (obj instanceof String) {
                kvData.putString(next, (String) obj);
            }
        }
    }

    public final HashMap c(JSONObject jsonObject) {
        kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jsonObject.optString(next);
            kotlin.jvm.internal.o.d(next);
            kotlin.jvm.internal.o.d(strOptString);
            map.put(next, strOptString);
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [ph5.q0] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.AbstractMap, java.util.LinkedHashMap] */
    public final JSONObject d(int i16, Map map) throws JSONException {
        ?? linkedHashMap;
        if (map != null) {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                Object value = entry.getValue();
                if ((value instanceof String) || (value instanceof Number) || (value instanceof Boolean) || value == null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } else {
            linkedHashMap = q0.f327432d;
        }
        JSONObject jSONObject = new JSONObject((Map) linkedHashMap);
        jSONObject.put("errCode", i16);
        String str = (String) d.f288291b.get(Integer.valueOf(i16));
        if (str == null) {
            str = "ok";
        }
        jSONObject.put("errMsg", str);
        return jSONObject;
    }

    public final JSONObject e(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (!jSONObject.has(oa.b.SUCCESS)) {
            jSONObject.put(oa.b.SUCCESS, false);
        }
        if (!jSONObject.has("msg") && str != null) {
            jSONObject.put("msg", str);
        }
        return jSONObject;
    }

    public final JSONObject g(Intent intent, int i16) throws JSONException {
        Bundle extras;
        Set<String> setKeySet;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (intent != null && (extras = intent.getExtras()) != null && (setKeySet = extras.keySet()) != null) {
            for (String str : setKeySet) {
                jSONObject2.put(str, extras.get(str));
            }
        }
        boolean z16 = true;
        boolean z17 = false;
        if (i16 == -1) {
            z17 = true;
            z16 = false;
        } else if (i16 != 0) {
            z16 = false;
        }
        jSONObject.put("cancel", z16);
        jSONObject.put("result", jSONObject2);
        return z17 ? i(this, jSONObject, null, 2, null) : f(this, jSONObject, null, 2, null);
    }

    public final JSONObject h(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (!jSONObject.has(oa.b.SUCCESS)) {
            jSONObject.put(oa.b.SUCCESS, true);
        }
        if (!jSONObject.has("msg") && str != null) {
            jSONObject.put("msg", str);
        }
        return jSONObject;
    }
}
