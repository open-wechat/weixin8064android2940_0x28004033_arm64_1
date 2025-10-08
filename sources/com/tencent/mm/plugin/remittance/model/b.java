package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.nm0;

/* loaded from: classes10.dex */
public abstract class b {
    public static nm0 a(JSONObject jSONObject) {
        nm0 nm0Var = new nm0();
        nm0Var.f405766s = jSONObject.optString("business_receipt_no");
        nm0Var.f405768u = jSONObject.optString("extend_str");
        nm0Var.f405760m = jSONObject.optString("fav_desc");
        nm0Var.f405758h = jSONObject.optLong("fav_id", 0L);
        nm0Var.f405759i = jSONObject.optString("fav_name");
        nm0Var.f405763p = jSONObject.optString("fav_price");
        nm0Var.f405756f = jSONObject.optLong("fav_property", 0L);
        nm0Var.f405765r = jSONObject.optInt("fav_scope_type", 0);
        nm0Var.f405755e = jSONObject.optLong("fav_sub_type", 0L);
        nm0Var.f405754d = jSONObject.optLong("fav_type", 0L);
        nm0Var.f405762o = jSONObject.optString("favor_remarks");
        nm0Var.f405757g = jSONObject.optString("favor_type_desc");
        nm0Var.f405761n = jSONObject.optString("favor_use_manual");
        nm0Var.f405764q = jSONObject.optString("real_fav_fee");
        nm0Var.f405767t = jSONObject.optInt("unavailable");
        return nm0Var;
    }

    public static LinkedList b(JSONArray jSONArray) {
        LinkedList linkedList = new LinkedList();
        if (jSONArray == null) {
            return linkedList;
        }
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            try {
                linkedList.add(a(jSONArray.getJSONObject(i16)));
            } catch (Exception e16) {
                m2.n("MicroMsg.BusiFavorInfoParser", e16, "", new Object[0]);
            }
        }
        return linkedList;
    }
}
