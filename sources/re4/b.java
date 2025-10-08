package re4;

import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.plugin.wallet_core.utils.z0;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.model.i1;
import com.tencent.mm.wallet_core.model.o;
import com.tencent.mm.wallet_core.tenpay.model.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes10.dex */
public class b extends p {
    public Orders A;
    public final Authen B;
    public String G;
    public JSONArray I;

    /* renamed from: x, reason: collision with root package name */
    public boolean f344670x;

    /* renamed from: y, reason: collision with root package name */
    public final Map f344671y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f344672z = false;
    public String C = null;
    public String D = null;
    public String E = null;
    public int F = 0;
    public int H = 0;

    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x015f. Please report as an issue. */
    public b(Authen authen, Orders orders, boolean z16) {
        String str;
        b bVar;
        Boolean bool;
        this.B = authen;
        this.A = orders;
        if (authen == null) {
            throw new IllegalArgumentException("authen == null");
        }
        ArrayList arrayList = (ArrayList) orders.M;
        String str2 = arrayList.size() > 0 ? ((Orders.Commodity) arrayList.get(0)).f169684r : null;
        String str3 = orders.f169643e;
        PayInfo payInfo = authen.f169538v;
        L(str3, str2, payInfo.f181649e, payInfo.f181651g, authen.f169526g, authen.f169527h);
        if (authen.f169538v == null) {
            throw new IllegalArgumentException("authen.payInfo == null");
        }
        m2.j("MicroMsg.NetSceneTenpayAuthen", "pay channel :" + authen.f169538v.f181651g, null);
        HashMap map = new HashMap();
        this.f344671y = map;
        HashMap map2 = new HashMap();
        boolean z17 = (z16 || x8.K0(authen.f169525f)) ? false : true;
        m2.j("MicroMsg.NetSceneTenpayAuthen", "hy: has pwd: %b", Boolean.valueOf(z17));
        setPayInfo(authen.f169538v, map, map2, z17);
        if (z16) {
            map.put("brief_reg", "1");
        } else {
            map.put("passwd", authen.f169525f);
        }
        this.f200706u = orders.U;
        map.put("default_favorcomposedid", authen.G);
        map.put("favorcomposedid", authen.H);
        map.put("arrive_type", authen.f169537u);
        map.put("sms_flag", authen.I);
        map.put("ban_sms_bind_serial", authen.f169522J);
        map.put("ban_sms_bank_type", authen.K);
        map.put("busi_sms_flag", authen.L);
        map.put("buttontype", authen.f169538v.K + "");
        map.put("mobile_area", authen.M);
        m2.j("MicroMsg.NetSceneTenpayAuthen", "buttontype %s not_support_retry %s, mobile area: %s", Integer.valueOf(authen.f169538v.K), Integer.valueOf(this.f200706u), authen.M);
        switch (authen.f169523d) {
            case 1:
                str = "";
                map.put("flag", "1");
                map.put("bank_type", authen.f169526g);
                map.put("true_name", authen.f169528i);
                map.put("identify_card", authen.f169529m);
                if (authen.f169530n > 0) {
                    map.put("cre_type", authen.f169530n + str);
                }
                map.put("mobile_no", authen.f169531o);
                map.put("bank_card_id", authen.f169532p);
                if (!x8.K0(authen.f169533q)) {
                    map.put("cvv2", authen.f169533q);
                }
                if (!x8.K0(authen.f169534r)) {
                    map.put("valid_thru", authen.f169534r);
                }
                map.put("creid_renewal", String.valueOf(authen.N));
                map.put("birth_date", authen.P);
                map.put("cre_expire_date", authen.Q);
                bVar = this;
                break;
            case 2:
                map.put("flag", "2");
                map.put("bank_type", authen.f169526g);
                map.put("h_bind_serial", authen.f169527h);
                map.put("card_tail", authen.f169536t);
                if (!x8.K0(authen.f169528i)) {
                    map.put("true_name", authen.f169528i);
                }
                if (!x8.K0(authen.f169529m)) {
                    map.put("identify_card", authen.f169529m);
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(authen.f169530n);
                str = "";
                sb6.append(str);
                map.put("cre_type", sb6.toString());
                map.put("mobile_no", authen.f169531o);
                map.put("bank_card_id", authen.f169532p);
                if (!x8.K0(authen.f169533q)) {
                    map.put("cvv2", authen.f169533q);
                }
                if (!x8.K0(authen.f169534r)) {
                    map.put("valid_thru", authen.f169534r);
                }
                map.put("creid_renewal", String.valueOf(authen.N));
                map.put("birth_date", authen.P);
                map.put("cre_expire_date", authen.Q);
                bVar = this;
                break;
            case 3:
                if (authen.f169524e == 1) {
                    map.put("reset_flag", "1");
                    if (!x8.K0(authen.f169531o)) {
                        map.put("mobile_no", authen.f169531o);
                    }
                    if (!x8.K0(authen.f169533q)) {
                        map.put("cvv2", authen.f169533q);
                    }
                    if (!x8.K0(authen.f169534r)) {
                        map.put("valid_thru", authen.f169534r);
                    }
                }
                map.put("flag", "3");
                map.put("bank_type", authen.f169526g);
                map.put("bind_serial", authen.f169527h);
                bVar = this;
                str = "";
                break;
            case 4:
                map.put("flag", "4");
                map.put("bank_type", authen.f169526g);
                map.put("first_name", authen.f169539w);
                map.put("last_name", authen.f169540x);
                map.put("country", authen.f169541y);
                map.put("area", authen.f169542z);
                map.put("city", authen.A);
                map.put("address", authen.B);
                map.put("phone_number", authen.C);
                map.put("zip_code", authen.D);
                map.put(Scopes.EMAIL, authen.E);
                map.put("bank_card_id", authen.f169532p);
                if (!x8.K0(authen.f169533q)) {
                    map.put("cvv2", authen.f169533q);
                }
                if (!x8.K0(authen.f169534r)) {
                    map.put("valid_thru", authen.f169534r);
                }
                bVar = this;
                str = "";
                break;
            case 5:
                map.put("flag", "5");
                map.put("bank_type", authen.f169526g);
                map.put("first_name", authen.f169539w);
                map.put("last_name", authen.f169540x);
                map.put("country", authen.f169541y);
                map.put("area", authen.f169542z);
                map.put("city", authen.A);
                map.put("address", authen.B);
                map.put("phone_number", authen.C);
                map.put("zip_code", authen.D);
                map.put(Scopes.EMAIL, authen.E);
                map.put("bank_card_id", authen.f169532p);
                if (!x8.K0(authen.f169533q)) {
                    map.put("cvv2", authen.f169533q);
                }
                if (!x8.K0(authen.f169534r)) {
                    map.put("valid_thru", authen.f169534r);
                }
                map.put("h_bind_serial", authen.f169527h);
                map.put("card_tail", authen.f169536t);
                bVar = this;
                str = "";
                break;
            case 6:
                if (authen.f169524e == 1) {
                    map.put("reset_flag", "1");
                    if (!x8.K0(authen.f169533q)) {
                        map.put("cvv2", authen.f169533q);
                    }
                    if (!x8.K0(authen.f169534r)) {
                        map.put("valid_thru", authen.f169534r);
                    }
                }
                map.put("phone_number", authen.f169531o);
                map.put("flag", "6");
                map.put("bank_type", authen.f169526g);
                map.put("bind_serial", authen.f169527h);
                bVar = this;
                str = "";
                break;
            default:
                str = "";
                bVar = this;
                break;
        }
        bVar.M(map);
        bVar.setRequestData(map);
        Map mapD4 = ((fq2.a) j1.s(fq2.a.class)).D4();
        if (mapD4 != null) {
            map2.putAll(mapD4);
        }
        PayInfo payInfo2 = authen.f169538v;
        String str4 = payInfo2.N;
        char c16 = payInfo2.P ? (char) 2 : (char) 1;
        boolean z18 = payInfo2.f181665x == 1;
        Map map3 = qe4.b.f336349a;
        if (!x8.K0(str4)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) qe4.b.f336349a;
            if (concurrentHashMap.containsKey(str4) && ((List) concurrentHashMap.get(str4)).size() > 0) {
                if (c16 == 1) {
                    g0 g0Var = g0.INSTANCE;
                    g0Var.B(965L, 10L, 1L);
                    g0Var.B(965L, 30L, 1L);
                    if (qe4.b.a(str4)) {
                        g0Var.B(965L, 25L, 1L);
                    }
                } else if (c16 == 2) {
                    g0 g0Var2 = g0.INSTANCE;
                    g0Var2.B(965L, 11L, 1L);
                    g0Var2.B(965L, 31L, 1L);
                    if (qe4.b.a(str4)) {
                        g0Var2.B(965L, 26L, 1L);
                    }
                }
                if (qe4.b.a(str4)) {
                    g0.INSTANCE.B(965L, 24L, 1L);
                }
                g0 g0Var3 = g0.INSTANCE;
                g0Var3.B(965L, 29L, 1L);
                if (z18) {
                    g0Var3.B(965L, 20L, 1L);
                } else {
                    g0Var3.B(965L, 21L, 1L);
                }
            }
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) qe4.b.f336350b;
            if (concurrentHashMap2.containsKey(str4) && (bool = (Boolean) concurrentHashMap2.get(str4)) != null) {
                if (bool.booleanValue()) {
                    g0.INSTANCE.B(965L, 18L, 1L);
                } else {
                    g0.INSTANCE.B(965L, 19L, 1L);
                }
            }
        }
        if (i1.f200557a) {
            map2.put("uuid_for_bindcard", i1.f200559c);
            map2.put("bindcard_scene", str + i1.f200558b);
        }
        bVar.setWXRequestData(map2);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.p
    public boolean K() {
        int i16 = this.B.f169538v.f181649e;
        return i16 == 11 || i16 == 21;
    }

    public void M(Map map) {
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        int i16 = this.B.f169538v.f181649e;
        if (i16 == 11) {
            return 1610;
        }
        return i16 == 21 ? 1605 : 461;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 0;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public String getToken() {
        return this.C;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        int i16 = this.B.f169538v.f181649e;
        return i16 == 11 ? "/cgi-bin/mmpay-bin/tenpay/saveauthen" : i16 == 21 ? "/cgi-bin/mmpay-bin/tenpay/fetchauthen" : "/cgi-bin/mmpay-bin/tenpay/authen";
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.p, com.tencent.mm.wallet_core.tenpay.model.r, com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        super.onGYNetEnd(i16, str, jSONObject);
        m2.j("MicroMsg.NetSceneTenpayAuthen", " errCode: " + i16 + " errMsg :" + str, null);
        this.f344672z = "1".equals(jSONObject.optString("is_free_sms"));
        this.C = jSONObject.optString("token");
        this.D = jSONObject.optString("balance_mobile");
        this.E = jSONObject.optString("balance_help_url");
        jSONObject.optString("modify_mobile_url");
        String strOptString = jSONObject.optString("bind_serial");
        if (!x8.K0(strOptString)) {
            m2.j("MicroMsg.NetSceneTenpayAuthen", "Pay Success! saving bind_serial:" + strOptString, null);
        }
        if ("1".equals(jSONObject.optString("pay_flag"))) {
            setPaySuccess(true);
            Orders orders = this.A;
            Orders.g(jSONObject, orders);
            this.A = orders;
        } else {
            setPaySuccess(false);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("verify_cre_tail_info");
        if (jSONObjectOptJSONObject != null) {
            this.F = jSONObjectOptJSONObject.optInt("is_can_verify_tail", 0);
            this.G = jSONObjectOptJSONObject.optString("verify_tail_wording");
        }
        this.H = jSONObject.optInt("no_reset_mobile", 0);
        StringBuilder sb6 = new StringBuilder("pay_scene:");
        Authen authen = this.B;
        sb6.append(authen.f169538v.f181649e);
        m2.j("MicroMsg.NetSceneTenpayAuthen", sb6.toString(), null);
        if (authen.f169538v.f181649e == 21) {
            this.I = jSONObject.optJSONArray("fetch_charge_show_info");
            j1.u().d().x(y2.USERINFO_WALLET_FETCH_CHARGE_RATE_VERSION_STRING_SYNC, jSONObject.optString("charge_rate_version"));
        }
        if (i16 == 0 && authen.f169538v.f181649e == 39) {
            m2.j("MicroMsg.NetSceneTenpayAuthen", "it's the sns scene, parse the sns pay data", null);
            z0.a(jSONObject);
        } else {
            m2.j("MicroMsg.NetSceneTenpayAuthen", "it's not the sns scene or occurs error,  errCode:" + i16, null);
        }
        Iterator it = ((ArrayList) com.tencent.mm.wallet_core.a.f("PayProcess")).iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.wallet_core.h) it.next()).f200444c.putInt("key_is_clear_failure", this.f200708w);
        }
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.p, com.tencent.mm.wallet_core.tenpay.model.r, com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd2(o oVar, JSONObject jSONObject) {
        super.onGYNetEnd2(oVar, jSONObject);
        int i16 = this.SVR_ERR_TYPE;
        Authen authen = this.B;
        if (i16 != 0 || this.SVR_ERR_CODE != 0) {
            PayInfo payInfo = authen.f169538v;
            qe4.b.b(payInfo.N, payInfo.P ? 2 : 1, payInfo.f181665x == 1);
            String str = authen.f169538v.N;
            boolean zCheckRecSrvResp = checkRecSrvResp();
            if (x8.K0(str)) {
                return;
            }
            ((ConcurrentHashMap) qe4.b.f336350b).put(str, Boolean.valueOf(zCheckRecSrvResp));
            return;
        }
        if (this.isPaySuccess) {
            PayInfo payInfo2 = authen.f169538v;
            qe4.b.b(payInfo2.N, payInfo2.P ? 2 : 1, payInfo2.f181665x == 1);
            String str2 = authen.f169538v.N;
            boolean zCheckRecSrvResp2 = checkRecSrvResp();
            if (x8.K0(str2)) {
                return;
            }
            ((ConcurrentHashMap) qe4.b.f336350b).put(str2, Boolean.valueOf(zCheckRecSrvResp2));
        }
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public boolean resend() {
        super.resend();
        Map<String, String> map = this.f344671y;
        ((HashMap) map).put("is_repeat_send", "1");
        setRequestData(map);
        this.f344670x = true;
        return true;
    }
}
