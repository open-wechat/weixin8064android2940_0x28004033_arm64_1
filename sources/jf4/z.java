package jf4;

import android.util.SparseArray;
import bv4.n0;
import com.tencent.mm.plugin.wallet_core.id_verify.model.Profession;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.i1;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pb0.a3;
import rf4.b1;

/* loaded from: classes10.dex */
public class z extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public List f279762d;

    /* renamed from: e */
    public ElementQuery f279763e;

    /* renamed from: f */
    public final String f279764f;

    /* renamed from: g */
    public String f279765g;

    /* renamed from: h */
    public final int f279766h;

    /* renamed from: i */
    public int f279767i;

    /* renamed from: m */
    public int f279768m;

    /* renamed from: n */
    public Profession[] f279769n;

    /* renamed from: o */
    public int f279770o;

    /* renamed from: p */
    public String[] f279771p;

    /* renamed from: q */
    public ArrayList f279772q;

    public z(String str, String str2, PayInfo payInfo) {
        this(3, str, str2, payInfo, null, -1, -1, 0);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return d51.i.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 73;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/elementquerynew";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) throws JSONException {
        this.f279762d = new ArrayList();
        try {
            jSONObject.optString("time_stamp");
            String strOptString = jSONObject.optString("bank_type");
            if (!x8.K0(this.f279765g)) {
                strOptString = this.f279765g;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("Array");
            int length = jSONArray.length();
            int i17 = 0;
            while (true) {
                boolean z16 = true;
                if (i17 >= length) {
                    break;
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i17);
                ElementQuery elementQuery = new ElementQuery();
                elementQuery.d(jSONObject2);
                int i18 = this.f279766h;
                int i19 = elementQuery.I;
                ht4.e0 e0Var = Bankcard.f169543t3;
                if ((i18 & i19) <= 0) {
                    z16 = false;
                }
                if (z16) {
                    ((ArrayList) this.f279762d).add(elementQuery);
                }
                if (strOptString != null && strOptString.equals(elementQuery.f169627s)) {
                    this.f279763e = elementQuery;
                }
                i17++;
            }
            SparseArray sparseArray = new SparseArray();
            JSONArray jSONArray2 = jSONObject.getJSONArray("cre_type_map");
            int length2 = jSONArray2.length();
            for (int i26 = 0; i26 < length2; i26++) {
                JSONObject jSONObject3 = jSONArray2.getJSONObject(i26);
                int iOptInt = jSONObject3.optInt("key", 0);
                if (iOptInt > 0) {
                    sparseArray.put(iOptInt, jSONObject3.getString(TPReportParams.JSON_KEY_VAL));
                }
            }
            this.f279767i = jSONObject.optInt("need_area");
            this.f279768m = jSONObject.optInt("need_profession");
            ElementQuery elementQuery2 = this.f279763e;
            if (elementQuery2 != null && elementQuery2.I != 1) {
                m2.j(com.tencent.mm.wallet_core.tenpay.model.o.TAG, "oversea card, no need area and profession", null);
                this.f279767i = 0;
                this.f279768m = 0;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("profession_array");
            if (jSONArrayOptJSONArray != null) {
                this.f279769n = new Profession[jSONArrayOptJSONArray.length()];
                for (int i27 = 0; i27 < jSONArrayOptJSONArray.length(); i27++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i27);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString2 = jSONObjectOptJSONObject.optString("profession_name");
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("profession_type");
                        if (x8.K0(strOptString2)) {
                            m2.j(com.tencent.mm.wallet_core.tenpay.model.o.TAG, "empty profession_name!", null);
                        } else {
                            this.f279769n[i27] = new Profession(strOptString2, iOptInt2);
                        }
                    }
                }
            }
            this.f279770o = jSONObject.optInt("need_nationality", 0);
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("nationality_exclude_array");
            if (jSONArrayOptJSONArray2 != null) {
                this.f279771p = new String[jSONArrayOptJSONArray2.length()];
                for (int i28 = 0; i28 < jSONArrayOptJSONArray2.length(); i28++) {
                    this.f279771p[i28] = jSONArrayOptJSONArray2.optString(i28);
                }
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("bank_card_info");
            if (jSONArrayOptJSONArray3 != null) {
                this.f279772q = new ArrayList();
                for (int i29 = 0; i29 < jSONArrayOptJSONArray3.length(); i29++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray3.optJSONObject(i29);
                    if (jSONObjectOptJSONObject2 != null) {
                        pf4.a aVar = new pf4.a();
                        aVar.f326917a = jSONObjectOptJSONObject2.optString("bank_type");
                        aVar.f326918b = jSONObjectOptJSONObject2.optString("mobile_hint");
                        aVar.f326919c = jSONObjectOptJSONObject2.optString("mobile_tips");
                        this.f279772q.add(aVar);
                    }
                }
            }
            b1 b1Var = ((a3) n0.c(a3.class)).f326223d;
            List list = this.f279762d;
            ArrayList arrayList = this.f279772q;
            b1Var.f344981a = sparseArray;
            b1Var.f344982b = list;
            b1Var.f344983c = arrayList;
        } catch (JSONException e16) {
            m2.n(com.tencent.mm.wallet_core.tenpay.model.o.TAG, e16, "", new Object[0]);
        }
    }

    public z(String str, String str2, PayInfo payInfo, String str3, int i16, int i17, int i18) {
        this(3, str, str2, payInfo, str3, i16, i17, i18);
    }

    public z(int i16, String str, String str2, PayInfo payInfo, String str3, int i17, int i18, int i19) {
        this.f279762d = null;
        this.f279763e = null;
        this.f279764f = null;
        this.f279765g = null;
        this.f279766h = 3;
        this.f279769n = null;
        this.f279771p = null;
        this.f279764f = str2;
        this.f279766h = i16;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        setPayInfo(payInfo, map, map2);
        map.put("req_key", str);
        map.put("flag", "4");
        map.put("card_id", str2);
        i16 = (i16 > 3 || i16 < 1) ? 3 : i16;
        if (i18 > 0) {
            map.put("realname_scene", i18 + "");
            m2.j(com.tencent.mm.wallet_core.tenpay.model.o.TAG, "realname_scene=%d", Integer.valueOf(i18));
        }
        if (i17 == 8) {
            map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "1003");
        }
        map.put("bank_card_tag", i16 + "");
        map.put("token", str3);
        map.put("newrealname", i19 + "");
        setRequestData(map);
        if (i1.f200557a) {
            map2.put("uuid_for_bindcard", i1.f200559c);
            map2.put("bindcard_scene", "" + i1.f200558b);
        }
        setWXRequestData(map2);
    }
}
