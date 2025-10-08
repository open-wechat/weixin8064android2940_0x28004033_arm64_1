package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.sdk.platformtools.m2;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class v implements cd1.b {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76683d;

    /* renamed from: e */
    public final /* synthetic */ String f76684e;

    /* renamed from: f */
    public final /* synthetic */ int f76685f;

    /* renamed from: g */
    public final /* synthetic */ w f76686g;

    public v(w wVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, int i16) {
        this.f76686g = wVar;
        this.f76683d = lVar;
        this.f76684e = str;
        this.f76685f = i16;
    }

    @Override // cd1.b
    public void j(int i16, String str, cd1.a aVar) {
        HashMap map;
        m2.j("MicroMsg.JsApiGetFuzzyLocation", "errCode:%d, errStr:%s, location:%s", Integer.valueOf(i16), str, aVar);
        w wVar = this.f76686g;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76683d;
        wVar.F(lVar, i16, str, aVar);
        int i17 = this.f76685f;
        if (i16 != 0) {
            HashMap map2 = new HashMap(1);
            map2.put("errCode", Integer.valueOf(i16));
            String str2 = "fail:" + str;
            wVar.getClass();
            if (str2 == null) {
                str2 = "fail:unknown location error";
            }
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map2.put("errno", 1200000);
            lVar.a(i17, wVar.t(str2, map2));
            return;
        }
        HashMap map3 = new HashMap(4);
        map3.put("type", this.f76684e);
        double d16 = aVar.f22952a;
        wVar.getClass();
        BigDecimal bigDecimal = new BigDecimal(d16 + "");
        SecureRandom secureRandom = wVar.f76691h;
        BigDecimal bigDecimalAdd = w.f76690n.add(w.f76689m.multiply(new BigDecimal(secureRandom.nextInt(100))).divide(w.f76688i));
        double dDoubleValue = secureRandom.nextBoolean() ? bigDecimal.add(bigDecimalAdd).doubleValue() : bigDecimal.subtract(bigDecimalAdd).doubleValue();
        map3.put("latitude", Double.valueOf(dDoubleValue));
        double dE = w.E(wVar, aVar.f22953b);
        map3.put("longitude", Double.valueOf(w.E(wVar, aVar.f22953b)));
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            double d17 = aVar.f22952a;
            double d18 = aVar.f22953b;
            double dJ = w.J(d17);
            double dJ2 = w.J(dDoubleValue);
            map = map3;
            m2.j("MicroMsg.JsApiGetFuzzyLocation", "distance:%f", Double.valueOf((Math.round(((Math.asin(Math.sqrt(Math.pow(Math.sin((dJ - dJ2) / 2.0d), 2.0d) + ((Math.cos(dJ) * Math.cos(dJ2)) * Math.pow(Math.sin((w.J(d18) - w.J(dE)) / 2.0d), 2.0d)))) * 2.0d) * 6378.137d) * 10000.0d) / 10000.0d) * 1000.0d));
        } else {
            map = map3;
        }
        wVar.getClass();
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        HashMap map4 = map;
        map4.put("errno", 0);
        lVar.a(i17, wVar.t("ok", map4));
    }
}
