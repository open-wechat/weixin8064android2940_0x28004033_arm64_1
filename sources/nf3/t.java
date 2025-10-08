package nf3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class t {

    /* renamed from: a */
    public String f310945a;

    /* renamed from: b */
    public int f310946b;

    /* renamed from: e */
    public of3.c f310949e;

    /* renamed from: f */
    public of3.n f310950f;

    /* renamed from: h */
    public of3.f f310952h;

    /* renamed from: i */
    public String f310953i;

    /* renamed from: j */
    public String f310954j;

    /* renamed from: k */
    public String f310955k;

    /* renamed from: c */
    public int f310947c = Integer.MAX_VALUE;

    /* renamed from: d */
    public int f310948d = Integer.MAX_VALUE;

    /* renamed from: g */
    public LinkedList f310951g = new LinkedList();

    public static t b(t tVar, String str) throws JSONException {
        String str2 = oa.b.QUANTITY;
        t tVar2 = tVar == null ? new t() : tVar;
        try {
            JSONObject jSONObject = new JSONObject(str);
            tVar2.f310945a = jSONObject.getString("product_id");
            tVar2.f310946b = jSONObject.getInt("product_type");
            tVar2.f310947c = jSONObject.optInt(oa.b.QUANTITY, Integer.MAX_VALUE);
            tVar2.f310948d = jSONObject.optInt("left_buy_quantity", Integer.MAX_VALUE);
            jSONObject.optInt("status", 6);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ext_attr");
            if (jSONObjectOptJSONObject != null) {
                tVar2.f310952h = new of3.f();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("product_ext");
                if (jSONObjectOptJSONObject2 != null) {
                    of3.f fVar = tVar2.f310952h;
                    of3.j jVar = new of3.j();
                    jVar.f319346d = jSONObjectOptJSONObject2.getInt("flag");
                    fVar.f319335d = jVar;
                } else {
                    tVar2.f310952h.f319336e = jSONObject.optString("ext_attr");
                }
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("base_attr");
            if (jSONObjectOptJSONObject3 != null) {
                of3.c cVar = new of3.c();
                tVar2.f310949e = cVar;
                cVar.f319313d = jSONObjectOptJSONObject3.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                tVar2.f310949e.f319315f = jSONObjectOptJSONObject3.getInt("ori_price");
                tVar2.f310949e.f319316g = jSONObjectOptJSONObject3.getInt("up_price");
                tVar2.f310949e.f319317h = jSONObjectOptJSONObject3.getInt("low_price");
                tVar2.f310949e.f319318i = new LinkedList();
                JSONArray jSONArray = jSONObjectOptJSONObject3.getJSONArray("img_info");
                int length = jSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    String string = jSONArray.getString(i16);
                    if (!x8.K0(string)) {
                        tVar2.f310949e.f319318i.add(string);
                    }
                }
                tVar2.f310949e.f319319m = jSONObjectOptJSONObject3.getString("digest");
                tVar2.f310949e.f319329w = jSONObjectOptJSONObject3.getString("fee_type");
                tVar2.f310949e.f319320n = jSONObjectOptJSONObject3.getString("detail");
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("share_info");
                if (jSONObjectOptJSONObject4 != null) {
                    tVar2.f310949e.f319330x = new of3.k();
                    tVar2.f310949e.f319330x.f319349d = jSONObjectOptJSONObject4.optString("icon_url");
                    tVar2.f310949e.f319330x.f319350e = jSONObjectOptJSONObject4.optString("url");
                }
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("sku_table");
                if (jSONArrayOptJSONArray != null) {
                    tVar2.f310949e.f319326t = new LinkedList();
                    int length2 = jSONArrayOptJSONArray.length();
                    int i17 = 0;
                    while (i17 < length2) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i17);
                        of3.m mVar = new of3.m();
                        mVar.f319356d = jSONObject2.getString(d4.COL_ID);
                        mVar.f319357e = jSONObject2.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                        mVar.f319358f = new LinkedList();
                        JSONArray jSONArray2 = jSONObject2.getJSONArray("value_list");
                        int length3 = jSONArray2.length();
                        int i18 = 0;
                        while (i18 < length3) {
                            JSONArray jSONArray3 = jSONArrayOptJSONArray;
                            JSONObject jSONObject3 = jSONArray2.getJSONObject(i18);
                            int i19 = length2;
                            of3.h hVar = new of3.h();
                            hVar.f319341d = jSONObject3.getString(d4.COL_ID);
                            hVar.f319342e = jSONObject3.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                            hVar.f319343f = true;
                            mVar.f319358f.add(hVar);
                            i18++;
                            jSONArrayOptJSONArray = jSONArray3;
                            length2 = i19;
                            jSONArray2 = jSONArray2;
                        }
                        tVar2.f310949e.f319326t.add(mVar);
                        i17++;
                        jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                        length2 = length2;
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("actiongroup_attr");
                if (jSONArrayOptJSONArray2 != null) {
                    tVar2.f310949e.f319328v = new LinkedList();
                    int length4 = jSONArrayOptJSONArray2.length();
                    for (int i26 = 0; i26 < length4; i26++) {
                        JSONObject jSONObject4 = jSONArrayOptJSONArray2.getJSONObject(i26);
                        of3.a aVar = new of3.a();
                        String string2 = jSONObject4.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                        aVar.f319306d = string2;
                        aVar.f319308f = 0;
                        if (!x8.K0(string2)) {
                            tVar2.f310949e.f319328v.add(aVar);
                        }
                        JSONArray jSONArray4 = jSONObject4.getJSONArray("action_list");
                        int length5 = jSONArray4.length();
                        int i27 = 0;
                        while (i27 < length5) {
                            JSONObject jSONObject5 = jSONArray4.getJSONObject(i27);
                            of3.a aVar2 = new of3.a();
                            aVar2.f319306d = jSONObject5.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                            aVar2.f319307e = jSONObject5.getString("tips");
                            aVar2.f319308f = jSONObject5.getInt("type");
                            aVar2.f319309g = jSONObject5.getString("content");
                            aVar2.f319310h = jSONObject5.getString("icon_url");
                            tVar2.f310949e.f319328v.add(aVar2);
                            i27++;
                            jSONArrayOptJSONArray2 = jSONArrayOptJSONArray2;
                        }
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("available_sku_list");
            if (jSONArrayOptJSONArray3 != null) {
                int length6 = jSONArrayOptJSONArray3.length();
                tVar2.f310951g = new LinkedList();
                int i28 = 0;
                while (i28 < length6) {
                    JSONObject jSONObject6 = jSONArrayOptJSONArray3.getJSONObject(i28);
                    of3.l lVar = new of3.l();
                    lVar.f319351d = jSONObject6.getString("id_info");
                    lVar.f319352e = jSONObject6.getInt(oa.b.PRICE);
                    lVar.f319355h = jSONObject6.getInt(str2);
                    lVar.f319353f = jSONObject6.getString("icon_url");
                    JSONArray jSONArray5 = jSONObject6.getJSONArray("express_fee");
                    int length7 = jSONArray5.length();
                    lVar.f319354g = new LinkedList();
                    int i29 = 0;
                    while (i29 < length7) {
                        JSONObject jSONObject7 = jSONArray5.getJSONObject(i29);
                        JSONArray jSONArray6 = jSONArrayOptJSONArray3;
                        of3.e eVar = new of3.e();
                        eVar.f319332d = jSONObject7.getInt(d4.COL_ID);
                        eVar.f319333e = jSONObject7.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                        eVar.f319334f = jSONObject7.getInt(oa.b.PRICE);
                        lVar.f319354g.add(eVar);
                        i29++;
                        jSONArrayOptJSONArray3 = jSONArray6;
                        str2 = str2;
                    }
                    tVar2.f310951g.add(lVar);
                    i28++;
                    jSONArrayOptJSONArray3 = jSONArrayOptJSONArray3;
                    str2 = str2;
                }
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("seller_attr");
            if (jSONObjectOptJSONObject5 != null) {
                of3.n nVar = new of3.n();
                tVar2.f310950f = nVar;
                nVar.f319359d = jSONObjectOptJSONObject5.getString("appid");
                tVar2.f310950f.f319360e = jSONObjectOptJSONObject5.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                tVar2.f310950f.f319362g = jSONObjectOptJSONObject5.getString(d4.COL_USERNAME);
                tVar2.f310950f.f319361f = jSONObjectOptJSONObject5.optString("logo");
                tVar2.f310950f.f319363h = jSONObjectOptJSONObject5.optInt("flag", 0);
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("oss_info");
            if (jSONObjectOptJSONObject6 != null) {
                tVar2.f310954j = jSONObjectOptJSONObject6.optString("self_buy_button_word");
                tVar2.f310955k = jSONObjectOptJSONObject6.optString("product_mixed_h5_html");
            }
            return tVar2;
        } catch (JSONException e16) {
            m2.n("MicroMsg.ProductInfo", e16, "", new Object[0]);
            return tVar2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static nf3.t c(nf3.t r5, java.lang.String r6) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nf3.t.c(nf3.t, java.lang.String):nf3.t");
    }

    public String a() {
        LinkedList linkedList;
        of3.k kVar;
        of3.c cVar = this.f310949e;
        if (cVar != null && (kVar = cVar.f319330x) != null && !x8.K0(kVar.f319349d)) {
            return this.f310949e.f319330x.f319349d;
        }
        of3.c cVar2 = this.f310949e;
        if (cVar2 == null || (linkedList = cVar2.f319318i) == null || linkedList.size() <= 0) {
            return null;
        }
        return (String) this.f310949e.f319318i.get(0);
    }
}
