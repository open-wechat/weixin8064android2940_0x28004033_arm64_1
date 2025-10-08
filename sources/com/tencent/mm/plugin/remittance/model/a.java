package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.mm0;
import wq4.nm0;
import wq4.z5;

/* loaded from: classes10.dex */
public abstract class a {
    public static JSONArray a(List list, nm0 nm0Var) throws JSONException {
        if (list == null) {
            return new JSONArray();
        }
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = list.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                jSONArray.put(i16, d((nm0) it.next()));
                i16++;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.BusiF2FFavorHelper", e16, "", new Object[0]);
        }
        return jSONArray;
    }

    public static JSONObject b(z5 z5Var) throws JSONException {
        if (z5Var == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("channel", z5Var.f415742f);
            jSONObject.put("favor_compose_info", c(z5Var.f415746m));
            jSONObject.put("f2f_id", z5Var.f415740d);
            jSONObject.put("payok_checksign", z5Var.f415745i);
            jSONObject.put("receiver_openid", z5Var.f415748o);
            jSONObject.put("receiver_username", z5Var.f415747n);
            jSONObject.put("scan_scene", z5Var.f415743g);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, z5Var.f415744h);
            jSONObject.put("total_amount", z5Var.f415749p);
            jSONObject.put("trans_id", z5Var.f415741e);
        } catch (Exception e16) {
            m2.n("MicroMsg.BusiF2FFavorHelper", e16, "", new Object[0]);
        }
        return jSONObject;
    }

    public static JSONObject c(mm0 mm0Var) throws JSONException {
        if (mm0Var == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("favor_compose_id", mm0Var.f405019d);
            jSONObject.put("favor_info_list,", a(mm0Var.f405020e, new nm0()));
            jSONObject.put("show_favor_amount,", mm0Var.f405021f);
            jSONObject.put("show_pay_amount,", mm0Var.f405022g);
            jSONObject.put("total_favor_amount,", mm0Var.f405023h);
            jSONObject.put("favor_desc", mm0Var.f405024i);
            jSONObject.put("compose_sort_flag", mm0Var.f405025m);
            jSONObject.put("extend_str", mm0Var.f405026n);
        } catch (Exception e16) {
            m2.n("MicroMsg.BusiF2FFavorHelper", e16, "", new Object[0]);
        }
        return jSONObject;
    }

    public static JSONObject d(nm0 nm0Var) throws JSONException {
        if (nm0Var == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("fav_type", nm0Var.f405754d);
            jSONObject.put("fav_sub_type", nm0Var.f405755e);
            jSONObject.put("fav_property", nm0Var.f405756f);
            jSONObject.put("favor_type_desc", nm0Var.f405757g);
            jSONObject.put("fav_id", nm0Var.f405758h);
            jSONObject.put("fav_name", nm0Var.f405759i);
            jSONObject.put("fav_desc", nm0Var.f405760m);
            jSONObject.put("favor_use_manual", nm0Var.f405761n);
            jSONObject.put("favor_remarks", nm0Var.f405762o);
            jSONObject.put("fav_price", nm0Var.f405763p);
            jSONObject.put("real_fav_fee", nm0Var.f405764q);
            jSONObject.put("fav_scope_type", nm0Var.f405765r);
            jSONObject.put("business_receipt_no", nm0Var.f405766s);
            jSONObject.put("unavailable", nm0Var.f405767t);
            return jSONObject;
        } catch (Exception e16) {
            m2.n("MicroMsg.BusiF2FFavorHelper", e16, "", new Object[0]);
            return jSONObject;
        }
    }
}
