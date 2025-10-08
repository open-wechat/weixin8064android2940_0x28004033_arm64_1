package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class w extends b {
    public static final int CTRL_INDEX = 1138;
    public static final String NAME = "getFuzzyLocation";

    /* renamed from: i, reason: collision with root package name */
    public static final BigDecimal f76688i = new BigDecimal(100);

    /* renamed from: m, reason: collision with root package name */
    public static final BigDecimal f76689m = new BigDecimal("0.01");

    /* renamed from: n, reason: collision with root package name */
    public static final BigDecimal f76690n = new BigDecimal("0.01");

    /* renamed from: h, reason: collision with root package name */
    public final SecureRandom f76691h = new SecureRandom();

    public static double E(w wVar, double d16) {
        wVar.getClass();
        BigDecimal bigDecimal = new BigDecimal(d16 + "");
        SecureRandom secureRandom = wVar.f76691h;
        BigDecimal bigDecimalAdd = f76690n.add(f76689m.multiply(new BigDecimal(secureRandom.nextInt(100))).divide(f76688i));
        return secureRandom.nextBoolean() ? bigDecimal.add(bigDecimalAdd).doubleValue() : bigDecimal.subtract(bigDecimalAdd).doubleValue();
    }

    public static double J(double d16) {
        return (d16 * 3.141592653589793d) / 180.0d;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.lbs.b
    public void D(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        String strOptString = jSONObject.optString("type", "wgs84");
        boolean z16 = x8.f182599a;
        if (strOptString == null) {
            strOptString = "";
        }
        String strTrim = strOptString.trim();
        if (x8.K0(strTrim)) {
            strTrim = "wgs84";
        }
        m2.j("MicroMsg.JsApiGetFuzzyLocation", "getFuzzyLocation data:%s", jSONObject);
        if (!"wgs84".equals(strTrim) && !"gcj02".equals(strTrim)) {
            m2.e("MicroMsg.JsApiGetFuzzyLocation", "doGeoLocation fail, unsupported type = %s", strTrim);
            HashMap map = new HashMap(1);
            map.put("errCode", -1);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 101);
            lVar.a(i16, t("fail:invalid data", map));
            return;
        }
        if (!C(lVar)) {
            HashMap map2 = new HashMap(1);
            map2.put("errCode", -2);
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map2.put("errno", 3);
            lVar.a(i16, t("fail:system permission denied", map2));
            return;
        }
        G(lVar);
        Bundle bundleI = I(lVar, jSONObject);
        cd1.c cVar = (cd1.c) lVar.B(cd1.c.class);
        if (cVar != null) {
            ((se.e) cVar).b(strTrim, H(lVar, new v(this, lVar, strTrim, i16)), bundleI);
        }
    }

    public void F(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, String str, cd1.a aVar) {
    }

    public void G(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
    }

    public cd1.b H(com.tencent.mm.plugin.appbrand.jsapi.l lVar, cd1.b bVar) {
        return bVar;
    }

    public Bundle I(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("useCache", lVar.getAppState() != r11.b.FOREGROUND);
        return bundle;
    }
}
