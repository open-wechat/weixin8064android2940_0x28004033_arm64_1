package com.tencent.mm.plugin.webview.ui.tools.newjsapi.wechatpay;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class i {
    public static final List a(JSONArray jSONArray) throws JSONException {
        o.g(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            Object obj = jSONArray.get(i16);
            if (obj instanceof JSONObject) {
                arrayList.add(b((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                arrayList.add(a((JSONArray) obj));
            } else {
                o.d(obj);
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final Map b(JSONObject jSONObject) throws JSONException {
        o.g(jSONObject, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                o.d(next);
                linkedHashMap.put(next, b((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                o.d(next);
                linkedHashMap.put(next, a((JSONArray) obj));
            } else {
                o.d(next);
                o.d(obj);
                linkedHashMap.put(next, obj);
            }
        }
        return linkedHashMap;
    }
}
