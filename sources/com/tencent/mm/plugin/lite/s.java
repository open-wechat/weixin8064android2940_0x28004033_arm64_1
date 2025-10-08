package com.tencent.mm.plugin.lite;

import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class s {

    /* renamed from: a */
    public final Set f135533a = new HashSet();

    /* renamed from: b */
    public final HashMap f135534b = new HashMap();

    /* renamed from: c */
    public long f135535c;

    /* renamed from: d */
    public r f135536d;

    /* renamed from: e */
    public String f135537e;

    /* renamed from: f */
    public WeakReference f135538f;

    public s() {
        LiteAppCenter.initLib();
    }

    public static Object a(String str) {
        if (str.startsWith("{")) {
            return new JSONObject(str);
        }
        if (str.startsWith("[")) {
            return new JSONArray(str);
        }
        if (str.equals("true")) {
            return Boolean.TRUE;
        }
        if (str.equals("false")) {
            return Boolean.FALSE;
        }
        if (!str.equals("null") && !str.equals("undefined")) {
            return (!str.startsWith("\"") || str.length() < 2) ? str.indexOf(".") >= 0 ? Double.valueOf(Double.parseDouble(str)) : Integer.valueOf(Integer.parseInt(str)) : str.substring(1, str.length() - 1);
        }
        return null;
    }

    public static String b(Object obj, String str) {
        if (obj == null) {
            return str;
        }
        if (obj instanceof Map) {
            return new JSONObject((Map) obj).toString();
        }
        if (obj instanceof List) {
            return new JSONArray((Collection) obj).toString();
        }
        if (!(obj instanceof String)) {
            return obj.toString();
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put((String) obj);
        String string = jSONArray.toString();
        return string.substring(1, string.length() - 1);
    }

    public void c(long j16, int i16, String str) {
        ((HashSet) this.f135533a).remove(String.format("%d_%d", Long.valueOf(j16), Integer.valueOf(i16)));
        LiteAppCenter.storeSendResult(this.f135535c, j16, i16, "json", str);
    }

    public void d(Map map) {
        int size = map.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        int i16 = 0;
        for (Map.Entry entry : map.entrySet()) {
            strArr[i16] = (String) entry.getKey();
            String strB = b(entry.getValue(), "");
            strArr2[i16] = strB;
            this.f135534b.put(strArr[i16], strB);
            i16++;
        }
        LiteAppCenter.storeSetData(this.f135535c, this.f135537e, strArr, strArr2);
    }
}
