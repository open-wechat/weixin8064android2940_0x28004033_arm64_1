package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class j0 extends h {

    /* renamed from: e */
    public boolean f76531e = false;

    /* renamed from: f */
    public int f76532f = Integer.MIN_VALUE;

    public String l() {
        return "errMsg";
    }

    public boolean m() {
        return this instanceof com.tencent.mm.plugin.appbrand.jsapi.audio.y;
    }

    public final int n() {
        Field field;
        if (Integer.MIN_VALUE == this.f76532f) {
            try {
                Class<?> cls = getClass();
                try {
                    try {
                        field = (Field) hn5.b.a(cls.getField("CTRL_INDEX"));
                    } catch (NoSuchFieldException e16) {
                        Class<?> superclass = cls;
                        do {
                            try {
                                field = (Field) hn5.b.a(superclass.getDeclaredField("CTRL_INDEX"));
                            } catch (NoSuchFieldException unused) {
                                superclass = superclass.getSuperclass();
                            }
                        } while (superclass != null);
                        throw new hn5.c(e16);
                    }
                    this.f76532f = ((Integer) new hn5.b(field.getType(), field.get(cls)).f263458b).intValue();
                } catch (Exception e17) {
                    throw new hn5.c(e17);
                }
            } catch (Exception e18) {
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "getCtrlIndex exp = %s", com.tencent.mm.sdk.platformtools.c4.c(e18));
            }
        }
        return this.f76532f;
    }

    public final String o(String str) {
        if (!this.f76531e || 1492 > n()) {
            return s(str, null);
        }
        throw new IllegalArgumentException("makeReturnJson(String) is deprecated for " + k());
    }

    public final String p(String str, f51.d dVar, Map map) {
        int i16 = dVar.f225937a;
        if (str == null) {
            str = dVar.f225938b;
        }
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!(map instanceof HashMap)) {
            map = map == null ? new HashMap() : new HashMap(map);
        }
        map.put("errno", Integer.valueOf(i16));
        return t(str, map);
    }

    public final String q(String str, f51.d dVar, JSONObject jSONObject) throws JSONException {
        int i16 = dVar.f225937a;
        if (TextUtils.isEmpty(str)) {
            str = dVar.f225938b;
        }
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("errno", i16);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        return u(str, jSONObject);
    }

    public String r(String str, Map map) {
        if (!this.f76531e || 1492 > n()) {
            return t(str, map);
        }
        throw new IllegalArgumentException("makeReturnJson(String, Map<String, ? extends Object>) is deprecated for " + k());
    }

    public String s(String str, JSONObject jSONObject) {
        if (!this.f76531e || 1492 > n()) {
            return u(str, jSONObject);
        }
        throw new IllegalArgumentException("makeReturnJson(String, JSONObject) is deprecated for " + k());
    }

    public final String t(String str, Map map) throws JSONException {
        HashMap map2;
        Map map3;
        if ("cancel".equals(str)) {
            str = "fail cancel";
        }
        if (!str.startsWith("fail") && !str.startsWith("ok")) {
            String str2 = String.format(Locale.ENGLISH, "api[%s] assert, argument [reason] must start with special prefix", k());
            if (this.f76531e) {
                throw new IllegalArgumentException(str2);
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", str2, null);
        }
        if (map instanceof HashMap) {
            map3 = map;
        } else if (map == null) {
            map3 = map2;
            map2 = new HashMap();
        } else {
            map3 = map2;
            map2 = new HashMap(map);
        }
        if (map != null && map.containsKey(l())) {
            String str3 = "api " + k() + ": Cant put errMsg in res!!!";
            if (this.f76531e) {
                throw new IllegalArgumentException(str3);
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", str3, null);
        }
        ue.f.d(map3);
        JSONObject jSONObject = new JSONObject(map3);
        try {
            jSONObject.putOpt(l(), k() + ":" + str);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public String u(String str, JSONObject jSONObject) throws JSONException {
        if ("cancel".equals(str)) {
            str = "fail cancel";
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (jSONObject.has(l())) {
            String str2 = "api " + k() + ": Cant put errMsg in res!!!";
            if (this.f76531e) {
                throw new IllegalArgumentException(str2);
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", str2, null);
        }
        if (!str.startsWith("fail") && !str.startsWith("ok")) {
            String str3 = String.format(Locale.ENGLISH, "api[%s] assert, argument [reason] must start with special prefix", k());
            if (this.f76531e) {
                throw new IllegalArgumentException(str3);
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", str3, null);
        }
        try {
            jSONObject.put(l(), k() + ":" + str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errMsg, e=%s", e16);
        }
        return jSONObject.toString();
    }

    public final String v(l lVar, com.tencent.mm.plugin.appbrand.jsruntime.t tVar, String str, Map map) {
        if (!this.f76531e || 1492 > n()) {
            return com.tencent.mm.plugin.appbrand.utils.u3.d(tVar, map, (com.tencent.mm.plugin.appbrand.utils.s3) lVar.b(com.tencent.mm.plugin.appbrand.utils.s3.class)) == com.tencent.mm.plugin.appbrand.utils.t3.FAIL_SIZE_EXCEED_LIMIT ? o("fail:convert native buffer parameter fail. native buffer exceed size limit.") : r(str, map);
        }
        throw new IllegalArgumentException("makeReturnJsonWithNativeBuffer is deprecated for " + k());
    }

    public final String w(l lVar, f51.d dVar, Map map) throws JSONException {
        if (com.tencent.mm.plugin.appbrand.utils.u3.d(lVar.getF139120e(), map, (com.tencent.mm.plugin.appbrand.utils.s3) lVar.b(com.tencent.mm.plugin.appbrand.utils.s3.class)) != com.tencent.mm.plugin.appbrand.utils.t3.FAIL_SIZE_EXCEED_LIMIT) {
            return p(null, dVar, map);
        }
        String str = TextUtils.isEmpty("fail:convert native buffer parameter fail. native buffer exceed size limit.") ? "fail:native buffer exceed size limit" : "fail:convert native buffer parameter fail. native buffer exceed size limit.";
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 2);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        return u(str, jSONObject);
    }

    public final String x(l lVar, String str, Map map) {
        if (!this.f76531e || 1492 > n()) {
            return com.tencent.mm.plugin.appbrand.utils.u3.d(lVar.getF139120e(), map, (com.tencent.mm.plugin.appbrand.utils.s3) lVar.b(com.tencent.mm.plugin.appbrand.utils.s3.class)) == com.tencent.mm.plugin.appbrand.utils.t3.FAIL_SIZE_EXCEED_LIMIT ? o("fail:convert native buffer parameter fail. native buffer exceed size limit.") : r(str, map);
        }
        throw new IllegalArgumentException("makeReturnJsonWithNativeBuffer is deprecated for " + k());
    }

    public ByteBuffer y(String str, com.tencent.mm.plugin.appbrand.jsruntime.v vVar, int i16) {
        return vVar.t0(i16, false);
    }
}
