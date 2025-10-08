package nd3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.HashMap;
import jf4.e0;
import me4.f1;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes10.dex */
public class p extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: h */
    public static final /* synthetic */ int f310338h = 0;

    /* renamed from: d */
    public final m f310339d;

    /* renamed from: e */
    public final e0 f310340e;

    /* renamed from: f */
    public com.tencent.mm.wallet_core.model.o f310341f;

    /* renamed from: g */
    public com.tencent.mm.wallet_core.model.o f310342g;

    public p(int i16, String str, int i17, int i18, String str2) {
        m mVar = new m("" + System.currentTimeMillis(), i16);
        this.f310339d = mVar;
        setRequestData(mVar.f310337i);
        e0 e0Var = new e0(str, i17);
        this.f310340e = e0Var;
        e0Var.C = true;
        HashMap map = (HashMap) e0Var.f279676s;
        map.put("event_id", String.valueOf(i18));
        map.put("event_feature", str2);
        pd3.l.l();
        map.put("is_new_authcodes", "1");
        Bankcard bankcardA = pd3.e.f326649a.a(false);
        if (bankcardA != null) {
            map.put("prefer_bind_serial", bankcardA.field_bindSerial);
            map.put("prefer_bank_type", bankcardA.field_bankcardType);
        } else {
            pd3.c cVar = pd3.e.f326650b;
            if (cVar == null) {
                kotlin.jvm.internal.o.o("sImpl");
                throw null;
            }
            String strB = cVar.b();
            if (!x8.K0(strB)) {
                map.put("prefer_bind_serial", strB);
                if (strB.equalsIgnoreCase("LQT")) {
                    map.put("prefer_bank_type", "LQT");
                }
            }
        }
        addRequestData(map);
        setWXRequestData(e0Var.f279677t);
        m2.j("MicroMsg.NetSceneTenpayWxOfflineUserBindQuery", "do offline user bind query", null);
    }

    public com.tencent.mm.wallet_core.model.o K(JSONObject jSONObject) throws JSONException {
        int i16;
        com.tencent.mm.wallet_core.model.o oVar = new com.tencent.mm.wallet_core.model.o();
        oVar.f200597c = a3.f181960a.getString(R.string.kkk);
        String string = a3.f181960a.getString(R.string.kkk);
        try {
            i16 = jSONObject.getInt("retcode");
            string = jSONObject.optString("retmsg");
        } catch (Exception e16) {
            m2.s("MicroMsg.NetSceneTenpayWxOfflineUserBindQuery", "hy: json resolve error: error when resolving error code : " + e16.toString(), null);
            i16 = -10089;
        }
        if (i16 != 0) {
            m2.s("MicroMsg.NetSceneTenpayWxOfflineUserBindQuery", "hy: resolve busi error: retCode is error", null);
            if (i16 != -10089) {
                oVar.a(1000, i16, string, 2);
            } else {
                oVar.a(1000, 2, string, 2);
            }
        } else {
            m2.j("MicroMsg.NetSceneTenpayWxOfflineUserBindQuery", "hy: all's OK", null);
        }
        return oVar;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1742;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1742;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/offlineuserbindquery";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("jump_info");
        if (jSONObjectOptJSONObject != null) {
            j1.i();
            j1.u().d().x(y2.USERINFO_PAY_OFFLINE_JUMPINFOPAGE_DATA_STRING_SYNC, jSONObjectOptJSONObject.toString());
        } else {
            j1.i();
            j1.u().d().x(y2.USERINFO_PAY_OFFLINE_JUMPINFOPAGE_DATA_STRING_SYNC, "");
        }
        if (i16 != 0) {
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("queryuser_resp");
        com.tencent.mm.wallet_core.model.o oVarK = K(jSONObjectOptJSONObject2);
        this.f310341f = oVarK;
        this.f310339d.onGYNetEnd(oVarK.f200596b, oVarK.f200597c, jSONObjectOptJSONObject2);
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("bindquerynew_resp");
        com.tencent.mm.wallet_core.model.o oVarK2 = K(jSONObjectOptJSONObject3);
        this.f310342g = oVarK2;
        this.f310340e.onGYNetEnd(oVarK2.f200596b, oVarK2.f200597c, jSONObjectOptJSONObject3);
        if (jSONObjectOptJSONObject2 != null) {
            String strOptString = jSONObjectOptJSONObject2.optString("card_list");
            if (strOptString != null) {
                com.tencent.mm.plugin.offline.c0.da().Ba(196656, strOptString);
                pd3.l.f326660c = strOptString;
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("prefer_card");
            if (jSONObjectOptJSONObject4 != null) {
                String strOptString2 = jSONObjectOptJSONObject4.optString("bind_serial");
                if (!x8.K0(strOptString2)) {
                    f1.aa().da().getClass();
                    j1.u().d().x(y2.USERINFO_WALLET_OFFLINE_ONLINE_BIND_SERIAL_STRING_SYNC, strOptString2);
                    pd3.e eVar = pd3.e.f326649a;
                    pd3.c cVar = pd3.e.f326650b;
                    if (cVar == null) {
                        kotlin.jvm.internal.o.o("sImpl");
                        throw null;
                    }
                    if (cVar instanceof pd3.b) {
                        eVar.c();
                    }
                }
            }
            String strOptString3 = jSONObjectOptJSONObject2.optString("prefer_card_changed_wording");
            if (x8.K0(strOptString3)) {
                return;
            }
            j1.u().d().x(y2.USERINFO_WALLET_OFFLINE_PREFER_CARD_CHANGE_WORDING_STRING_SYNC, strOptString3);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public boolean shouldResolveJsonWhenError() {
        return true;
    }

    public p(int i16, String str, int i17, int i18, String str2, int i19) {
        m mVar = new m("" + System.currentTimeMillis(), i16);
        this.f310339d = mVar;
        setRequestData(mVar.f310337i);
        e0 e0Var = new e0(str, i17);
        this.f310340e = e0Var;
        e0Var.C = true;
        HashMap map = (HashMap) e0Var.f279676s;
        map.put("event_id", String.valueOf(i18));
        map.put("event_feature", str2);
        map.put("is_first_show", String.valueOf(i19));
        pd3.l.l();
        map.put("is_new_authcodes", "1");
        Bankcard bankcardA = pd3.e.f326649a.a(false);
        if (bankcardA != null) {
            map.put("prefer_bind_serial", bankcardA.field_bindSerial);
            map.put("prefer_bank_type", bankcardA.field_bankcardType);
        }
        addRequestData(map);
        setWXRequestData(e0Var.f279677t);
        m2.j("MicroMsg.NetSceneTenpayWxOfflineUserBindQuery", "do offline user bind query", null);
    }

    public p(int i16, String str, int i17, int i18, String str2, String str3, String str4) {
        m mVar = new m("" + System.currentTimeMillis(), i16);
        this.f310339d = mVar;
        setRequestData(mVar.f310337i);
        e0 e0Var = new e0(str, i17);
        this.f310340e = e0Var;
        e0Var.C = true;
        HashMap map = (HashMap) e0Var.f279676s;
        map.put("event_id", String.valueOf(i18));
        map.put("event_feature", str2);
        map.put("package", str4);
        map.put("appId", str3);
        pd3.l.l();
        map.put("is_new_authcodes", "1");
        Bankcard bankcardA = pd3.e.f326649a.a(false);
        if (bankcardA != null) {
            map.put("prefer_bind_serial", bankcardA.field_bindSerial);
            map.put("prefer_bank_type", bankcardA.field_bankcardType);
        }
        addRequestData(map);
        setWXRequestData(e0Var.f279677t);
        m2.j("MicroMsg.NetSceneTenpayWxOfflineUserBindQuery", "do offline user bind query", null);
    }
}
