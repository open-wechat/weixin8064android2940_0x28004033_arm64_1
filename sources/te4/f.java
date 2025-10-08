package te4;

import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.f1;
import com.tencent.mm.wallet_core.tenpay.model.o;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import pb0.a3;
import rf4.r1;
import rg0.j1;

/* loaded from: classes10.dex */
public class f extends o {

    /* renamed from: e, reason: collision with root package name */
    public final String f364160e;

    /* renamed from: g, reason: collision with root package name */
    public String f364162g;

    /* renamed from: h, reason: collision with root package name */
    public String f364163h;

    /* renamed from: i, reason: collision with root package name */
    public String f364164i;

    /* renamed from: m, reason: collision with root package name */
    public String f364165m;

    /* renamed from: n, reason: collision with root package name */
    public String f364166n;

    /* renamed from: p, reason: collision with root package name */
    public final int f364168p;

    /* renamed from: q, reason: collision with root package name */
    public String f364169q;

    /* renamed from: d, reason: collision with root package name */
    public Orders f364159d = null;

    /* renamed from: f, reason: collision with root package name */
    public int f364161f = 0;

    /* renamed from: o, reason: collision with root package name */
    public qe4.d f364167o = null;

    public f(PayInfo payInfo, int i16) {
        this.f364160e = null;
        this.f364168p = 0;
        if (payInfo == null) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.NetSceneTenpayQueryOrderInfoByQRCode", "error payinfo is null %s", c4.b(true));
            this.f364160e = "";
        } else {
            this.f364160e = payInfo.f181654m;
        }
        HashMap map = new HashMap();
        Map<String, String> map2 = new HashMap<>();
        map.put("support_cardtag3", "1");
        map.put("req_key", this.f364160e);
        map.put("bind_query_scene", "" + i16);
        map.put("is_merge", "1");
        fq2.a aVar = (fq2.a) j1.s(fq2.a.class);
        if (aVar == null || !aVar.isRoot()) {
            map.put("is_root", "0");
        } else {
            map.put("is_root", "1");
        }
        if (aVar == null || !(aVar.r9() || aVar.l0())) {
            map.put("is_device_open_touch", "0");
            m2.j("MicroMsg.NetSceneTenpayQueryOrderInfoByQRCode", "is_device_open_touch is false", null);
        } else {
            map.put("is_device_open_touch", "1");
            Map mapT = aVar.t();
            if (mapT != null) {
                map.putAll(mapT);
            }
            m2.j("MicroMsg.NetSceneTenpayQueryOrderInfoByQRCode", "is_device_open_touch is true", null);
        }
        if (payInfo != null) {
            this.f364168p = payInfo.f181649e;
        }
        setPayInfo(payInfo, map, map2);
        setRequestData(map);
        setWXRequestData(map2);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1593;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 112;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/qrcodeusebindquery";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        try {
            this.f364169q = str;
            Orders ordersA = Orders.a(jSONObject);
            this.f364159d = ordersA;
            if (ordersA != null) {
                ordersA.f169643e = this.f364160e;
            }
            long jOptLong = jSONObject.optJSONObject("bindqueryresp").optLong("time_stamp");
            if (jOptLong > 0) {
                f1.b("" + jOptLong);
            } else {
                m2.s("MicroMsg.NetSceneTenpayQueryOrderInfoByQRCode", "no time_stamp in qrcodeusebindquery.", null);
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("query_order_info");
            if (jSONObjectOptJSONObject != null) {
                m2.j("MicroMsg.NetSceneTenpayQueryOrderInfoByQRCode", "get query_order_info", null);
                ((a3) n0.c(a3.class)).Ma().f345180r = jSONObjectOptJSONObject.optInt("query_order_time", 5) * 1000;
                ((a3) n0.c(a3.class)).Ma().f345181s = jSONObjectOptJSONObject.optInt("query_order_count", 0);
                ((a3) n0.c(a3.class)).Ma().f345182t = jSONObjectOptJSONObject.optString("default_query_order_wording", "");
            }
            ((a3) n0.c(a3.class)).Ma().f345183u = jSONObject.optString("pay_remind_wording");
            r1.k(jSONObject.optJSONObject("bindqueryresp"), this.f364168p, false, false);
            fq2.a aVar = (fq2.a) j1.s(fq2.a.class);
            if (aVar != null) {
                m2.j("MicroMsg.NetSceneTenpayQueryOrderInfoByQRCode", "IFingerPrintMgr is not null", null);
                aVar.N7();
                int iG = ((a3) n0.c(a3.class)).Ma().G();
                if (iG == 0) {
                    if (aVar.H6()) {
                        ((cq2.a) aVar).e(((a3) n0.c(a3.class)).Ma().v());
                        ((cq2.a) aVar).d(false);
                    } else if (aVar.i6()) {
                        ((cq2.a) aVar).d(((a3) n0.c(a3.class)).Ma().v());
                        ((cq2.a) aVar).e(false);
                    }
                } else if (iG == 1 && aVar.H6()) {
                    ((cq2.a) aVar).e(((a3) n0.c(a3.class)).Ma().v());
                    ((cq2.a) aVar).d(false);
                } else if (iG == 2 && aVar.i6()) {
                    ((cq2.a) aVar).d(((a3) n0.c(a3.class)).Ma().v());
                    ((cq2.a) aVar).e(false);
                }
            } else {
                m2.e("MicroMsg.NetSceneTenpayQueryOrderInfoByQRCode", "IFingerPrintMgr is null", null);
            }
            if (jSONObject.has("real_name_info")) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("real_name_info");
                this.f364162g = jSONObjectOptJSONObject2.optString("guide_flag");
                this.f364163h = jSONObjectOptJSONObject2.optString("guide_wording");
                this.f364164i = jSONObjectOptJSONObject2.optString("left_button_wording");
                this.f364165m = jSONObjectOptJSONObject2.optString("right_button_wording");
                this.f364166n = jSONObjectOptJSONObject2.optString("upload_credit_url");
                this.f364161f = jSONObjectOptJSONObject2.optInt("guide_type", 0);
            }
            if (jSONObject.has("user_notify_info")) {
                this.f364167o = qe4.d.a(jSONObject.optJSONObject("user_notify_info"));
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.NetSceneTenpayQueryOrderInfoByQRCode", "hy: " + e16.toString(), null);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd2(com.tencent.mm.wallet_core.model.o oVar, JSONObject jSONObject) {
        int i16;
        int i17 = oVar.f200595a;
        String str = this.f364160e;
        int i18 = this.f364168p;
        if (i17 == 0 && (i16 = oVar.f200596b) == 0) {
            g0.INSTANCE.c(15000, Integer.valueOf(i18), str, Integer.valueOf(i16));
        } else {
            g0.INSTANCE.c(15000, Integer.valueOf(i18), str, Integer.valueOf(oVar.f200596b));
        }
    }
}
