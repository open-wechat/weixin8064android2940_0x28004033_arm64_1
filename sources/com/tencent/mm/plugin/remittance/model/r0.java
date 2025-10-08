package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class r0 extends com.tencent.mm.wallet_core.tenpay.model.o {
    public int A;
    public int B;
    public String C;
    public String D;
    public com.tencent.mm.plugin.wallet_core.utils.n E;
    public BusiRemittanceResp F;
    public String H;

    /* renamed from: d */
    public String f147678d;

    /* renamed from: e */
    public String f147679e;

    /* renamed from: f */
    public double f147680f;

    /* renamed from: g */
    public String f147681g;

    /* renamed from: h */
    public int f147682h;

    /* renamed from: i */
    public String f147683i;

    /* renamed from: q */
    public int f147688q;

    /* renamed from: t */
    public int f147691t;

    /* renamed from: u */
    public String f147692u;

    /* renamed from: v */
    public String f147693v;

    /* renamed from: w */
    public int f147694w;

    /* renamed from: x */
    public String f147695x;

    /* renamed from: y */
    public String f147696y;

    /* renamed from: z */
    public int f147697z;

    /* renamed from: m */
    public String f147684m = "";

    /* renamed from: n */
    public String f147685n = "";

    /* renamed from: o */
    public String f147686o = "";

    /* renamed from: p */
    public String f147687p = "";

    /* renamed from: r */
    public String f147689r = "";

    /* renamed from: s */
    public String f147690s = "";
    public boolean G = false;

    public r0(String str, int i16, String str2, String str3, long j16, String str4, int i17, String str5) {
        HashMap map = new HashMap();
        map.put("transfer_url", URLEncoder.encode(str));
        if (str2 != null && str2.length() > 0) {
            map.put("qq_extend_info", URLEncoder.encode(str2));
        }
        setRequestData(map);
        HashMap map2 = new HashMap();
        map2.put("channel", i16 + "");
        map2.put("qrcode_sender_username", str3);
        map2.put("user_wallet_region", ((Integer) rg0.j1.u().d().m(y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue() + "");
        map2.put("chat_msg_svr_id", j16 + "");
        map2.put("chat_msg_type", i17 + "");
        if (!x8.K0(str4)) {
            map2.put("chat_user_name", str4);
        }
        if (!x8.K0(str5)) {
            map2.put("msg_sender_name", str5);
        }
        setWXRequestData(map2);
        m2.j("Micromsg.NetSceneTenpayRemittanceGetUsername", "[NetSceneTenpayRemittanceGetUsername] transferUrl: %s, msgSvrId: %s. username:%s ,chatType:%s, msg_sender_name:%s", str, Long.valueOf(j16), str4, Integer.valueOf(i17), str5);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1515;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 0;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/transferscanqrcode";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (i16 != 0) {
            return;
        }
        try {
            jSONObject.toString();
            this.f147678d = jSONObject.optString("user_name", "");
            this.f147679e = jSONObject.optString("true_name");
            this.f147680f = jSONObject.optDouble("fee") / 100.0d;
            this.f147681g = jSONObject.optString("desc");
            this.f147682h = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
            this.f147683i = URLEncoder.encode(jSONObject.optString("transfer_qrcode_id"));
            this.f147684m = jSONObject.optString("f2f_pay_desc");
            this.f147685n = jSONObject.optString("rcvr_desc");
            this.f147686o = jSONObject.optString("payer_desc");
            this.f147687p = jSONObject.optString("rcvr_ticket");
            this.f147688q = jSONObject.optInt("busi_type", 0);
            this.f147689r = jSONObject.optString("mch_name");
            this.f147690s = jSONObject.optString("mch_photo");
            this.f147693v = jSONObject.optString("mch_type", "");
            this.f147691t = jSONObject.optInt("mch_time", 0);
            this.f147692u = jSONObject.optString("receiver_openid");
            this.f147694w = jSONObject.optInt("get_pay_wifi");
            this.f147696y = jSONObject.optString("receiver_true_name");
            this.f147695x = jSONObject.optString("mch_info_string");
            this.f147697z = jSONObject.optInt("amount_remind_bit");
            this.A = jSONObject.optInt("action_type");
            this.B = jSONObject.optInt("retcode");
            this.C = jSONObject.optString("jump_url");
            this.D = jSONObject.optString("jump_route_info");
            if (jSONObject.has("intercept_win")) {
                this.E = com.tencent.mm.plugin.wallet_core.utils.n.a(jSONObject.optJSONObject("intercept_win"));
            }
            this.G = jSONObject.optBoolean("payer_desc_required", false);
            this.H = jSONObject.optString("payer_desc_placeholder");
            this.F = new BusiRemittanceResp(jSONObject);
        } catch (Exception e16) {
            m2.n("Micromsg.NetSceneTenpayRemittanceGetUsername", e16, "", new Object[0]);
        }
    }
}
