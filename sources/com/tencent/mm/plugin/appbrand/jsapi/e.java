package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class e {
    public static Map a(Intent intent) {
        Object obj;
        String str;
        Object obj2;
        String str2;
        String stringExtra = intent.getStringExtra("nationalCode");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = intent.getStringExtra("userName");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String stringExtra3 = intent.getStringExtra("telNumber");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        String stringExtra4 = intent.getStringExtra("addressPostalCode");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        String stringExtra5 = intent.getStringExtra("proviceFirstStageName");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        String stringExtra6 = intent.getStringExtra("addressCitySecondStageName");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        String stringExtra7 = intent.getStringExtra("addressCountiesThirdStageName");
        if (stringExtra7 == null) {
            stringExtra7 = "";
        }
        String stringExtra8 = intent.getStringExtra("addressCountiesFourStageName");
        if (stringExtra8 == null) {
            stringExtra8 = "";
        }
        String stringExtra9 = intent.getStringExtra("addressDetailInfo");
        if (stringExtra9 == null) {
            obj = "addressDetailInfo";
            str = "";
        } else {
            obj = "addressDetailInfo";
            str = stringExtra9;
        }
        int intExtra = intent.getIntExtra("addressID", 0);
        int intExtra2 = intent.getIntExtra("formatErrorCode", 0);
        if (TextUtils.isEmpty(stringExtra8) || str.startsWith(stringExtra8)) {
            obj2 = "formatErrorCode";
            str2 = str;
        } else {
            obj2 = "formatErrorCode";
            str2 = String.format("%s%s", stringExtra8, str);
        }
        String str3 = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AddressConverter", "first =  " + stringExtra5 + " ; detail =" + str + "; second = " + stringExtra6 + " ; tel = " + stringExtra3 + "; third = " + stringExtra7, null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("nationalCode", stringExtra.length() < 6 ? stringExtra : stringExtra.substring(0, 6));
        map.put("userName", stringExtra2);
        map.put("telNumber", stringExtra3);
        map.put("addressPostalCode", stringExtra4);
        map.put("proviceFirstStageName", stringExtra5);
        map.put("addressCitySecondStageName", stringExtra6);
        map.put("addressCountiesThirdStageName", stringExtra7);
        map.put("addressStreetFourthStageName", stringExtra8);
        map.put(obj, str2);
        map.put("addressDetailInfoNew", str3);
        map.put("nationalCodeFull", stringExtra);
        map.put("addressID", String.valueOf(intExtra));
        map.put(obj2, String.valueOf(intExtra2));
        return map;
    }
}
