package com.tencent.mm.plugin.order.model;

import android.text.TextUtils;
import com.tencent.mm.plugin.order.model.ProductSectionItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ud3.c;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public MallTransactionObject f144018a;

    /* renamed from: b, reason: collision with root package name */
    public c f144019b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f144020c;

    /* renamed from: d, reason: collision with root package name */
    public List f144021d;

    /* renamed from: e, reason: collision with root package name */
    public String f144022e;

    /* renamed from: f, reason: collision with root package name */
    public String f144023f;

    /* renamed from: g, reason: collision with root package name */
    public String f144024g;

    /* renamed from: h, reason: collision with root package name */
    public int f144025h;

    public a() {
        new LinkedList();
    }

    public final void a(List list, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("evaluate_section");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        if (list == null) {
            list = new ArrayList();
        }
        ud3.b bVar = new ud3.b();
        if (jSONObjectOptJSONObject.has("value")) {
            bVar.f372412b = jSONObjectOptJSONObject.optString("value");
            bVar.f372415e = 2;
        } else {
            bVar.f372415e = 1;
        }
        int iOptInt = jSONObjectOptJSONObject.optInt("order", 0);
        if (iOptInt < 0 || iOptInt > jSONObjectOptJSONObject.length() + 1) {
            return;
        }
        list.add(iOptInt, bVar);
    }

    public final List b(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("normal_sections");
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        boolean z16 = false;
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i16);
            ud3.b bVar = new ud3.b();
            bVar.f372414d = jSONObject2.optInt("is_bar") != 0;
            String strOptString = jSONObject2.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            bVar.f372411a = strOptString;
            if (TextUtils.isEmpty(strOptString)) {
                z16 = bVar.f372414d;
            } else {
                if (z16) {
                    bVar.f372414d = z16;
                }
                z16 = bVar.f372414d;
                bVar.f372412b = jSONObject2.optString("value");
                bVar.f372413c = jSONObject2.optString("jump_url");
                jSONObject2.optInt("jump_type");
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    public final ArrayList c(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject("product_section");
        ArrayList arrayList = null;
        if (jSONObject2 == null) {
            return null;
        }
        JSONArray jSONArray = jSONObject2.getJSONArray("items");
        if (jSONArray != null && jSONArray.length() != 0) {
            arrayList = new ArrayList();
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i16);
                ProductSectionItem productSectionItem = new ProductSectionItem();
                productSectionItem.f144008d = jSONObject3.optString("icon_url");
                productSectionItem.f144009e = jSONObject3.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                try {
                    productSectionItem.f144010f = d(jSONObject3);
                } catch (JSONException e16) {
                    m2.n("MicroMsg.MallOrderDetailObject", e16, "", new Object[0]);
                } catch (Exception e17) {
                    m2.n("MicroMsg.MallOrderDetailObject", e17, "", new Object[0]);
                }
                productSectionItem.f144011g = jSONObject3.optInt("count");
                productSectionItem.f144012h = jSONObject3.optString(oa.b.PRICE);
                productSectionItem.f144013i = jSONObject3.optString("jump_url");
                productSectionItem.f144014m = jSONObject3.optString("pid");
                productSectionItem.f144015n = jSONObject3.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
                arrayList.add(productSectionItem);
            }
        }
        return arrayList;
    }

    public final List d(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("skus");
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i16);
            ProductSectionItem.Skus skus = new ProductSectionItem.Skus();
            skus.f144016d = jSONObject2.optString("key");
            skus.f144017e = jSONObject2.optString("value");
            arrayList.add(skus);
        }
        return arrayList;
    }

    public final c e(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject("status_section");
        if (jSONObject2 == null) {
            return null;
        }
        c cVar = new c();
        cVar.f372416a = jSONObject2.optString("last_status_name");
        cVar.f372417b = jSONObject2.optInt("time");
        cVar.f372418c = jSONObject2.optString("thumb_url");
        cVar.f372419d = jSONObject2.optString("jump_url");
        cVar.f372420e = jSONObject2.optString("last_status_desc");
        return cVar;
    }
}
