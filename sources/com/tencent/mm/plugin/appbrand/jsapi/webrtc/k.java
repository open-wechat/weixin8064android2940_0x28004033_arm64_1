package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import vn.w0;

/* loaded from: classes8.dex */
public final class k extends z0 {
    public static final int CTRL_INDEX = 1205;
    public static final String NAME = "isSupportSR";

    /* renamed from: g, reason: collision with root package name */
    public static String f78915g = "";

    /* renamed from: h, reason: collision with root package name */
    public static String f78916h = "";

    /* renamed from: i, reason: collision with root package name */
    public static String f78917i = "";

    /* renamed from: m, reason: collision with root package name */
    public static String f78918m = "";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) throws JSONException {
        w wVar = e0.f78877u;
        f78915g = wVar.b();
        f78917i = wVar.a();
        if (w0.q()) {
            f78916h = "5cbdf5691046122ffd776971f3f2c327";
        } else {
            f78916h = "10c74c8fd7af5879063796155fe5d264";
        }
        f78918m = "1c200d3e9055b847fc718206e9974ec5";
        if (!w6.k(f78915g)) {
            HashMap map = new HashMap();
            map.put("isSupport", Boolean.FALSE);
            map.put("errCode", 1003);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 0);
            String strT = t("ok", map);
            kotlin.jvm.internal.o.f(strT, "makeReturnJson(...)");
            return strT;
        }
        if (!w6.q(f78915g).equals(f78916h)) {
            HashMap map2 = new HashMap();
            map2.put("isSupport", Boolean.FALSE);
            map2.put("errCode", 1004);
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map2.put("errno", 0);
            String strT2 = t("ok", map2);
            kotlin.jvm.internal.o.f(strT2, "makeReturnJson(...)");
            return strT2;
        }
        if (!w6.k(f78917i)) {
            HashMap map3 = new HashMap();
            map3.put("isSupport", Boolean.FALSE);
            map3.put("errCode", 1005);
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map3.put("errno", 0);
            String strT3 = t("ok", map3);
            kotlin.jvm.internal.o.f(strT3, "makeReturnJson(...)");
            return strT3;
        }
        if (w6.q(f78917i).equals(f78918m)) {
            HashMap map4 = new HashMap();
            map4.put("isSupport", Boolean.TRUE);
            map4.put("errCode", 1007);
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map4.put("errno", 0);
            String strT4 = t("ok", map4);
            kotlin.jvm.internal.o.f(strT4, "makeReturnJson(...)");
            return strT4;
        }
        HashMap map5 = new HashMap();
        map5.put("isSupport", Boolean.FALSE);
        map5.put("errCode", 1006);
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        map5.put("errno", 0);
        String strT5 = t("ok", map5);
        kotlin.jvm.internal.o.f(strT5, "makeReturnJson(...)");
        return strT5;
    }
}
