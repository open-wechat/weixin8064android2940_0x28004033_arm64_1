package com.tencent.mm.plugin.remittance.model;

import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.autogen.events.F2fDynamicStartPayEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import nt0.b2;
import org.json.JSONObject;
import wq4.uy;

/* loaded from: classes10.dex */
public class q0 extends com.tencent.mm.wallet_core.tenpay.model.o implements com.tencent.mm.wallet_core.model.t {
    public final int A;
    public String D;
    public String E;
    public String F;
    public int G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public int f147653J;
    public String K;
    public String L;
    public String M;
    public String N;
    public final F2fDynamicStartPayEvent P;
    public uy R;
    public final String S;
    public int T;
    public String U;
    public long V;

    /* renamed from: f, reason: collision with root package name */
    public p0 f147656f;

    /* renamed from: g, reason: collision with root package name */
    public o0 f147657g;

    /* renamed from: i, reason: collision with root package name */
    public String f147659i;

    /* renamed from: m, reason: collision with root package name */
    public String f147660m;

    /* renamed from: n, reason: collision with root package name */
    public double f147661n;

    /* renamed from: o, reason: collision with root package name */
    public String f147662o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f147663p;

    /* renamed from: q, reason: collision with root package name */
    public double f147664q;

    /* renamed from: r, reason: collision with root package name */
    public double f147665r;

    /* renamed from: s, reason: collision with root package name */
    public String f147666s;

    /* renamed from: t, reason: collision with root package name */
    public String f147667t;

    /* renamed from: u, reason: collision with root package name */
    public String f147668u;

    /* renamed from: v, reason: collision with root package name */
    public String f147669v;

    /* renamed from: w, reason: collision with root package name */
    public String f147670w;

    /* renamed from: x, reason: collision with root package name */
    public int f147671x;

    /* renamed from: y, reason: collision with root package name */
    public final double f147672y;

    /* renamed from: z, reason: collision with root package name */
    public rf4.a f147673z;

    /* renamed from: d, reason: collision with root package name */
    public String f147654d = null;

    /* renamed from: e, reason: collision with root package name */
    public int f147655e = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f147658h = "";
    public String B = "";
    public String C = "";
    public int Q = 0;
    public int W = 0;

    public q0(double d16, String str, String str2, String str3, int i16, int i17, String str4, int i18, String str5, String str6, String str7, String str8, String str9, int i19, String str10, String str11, String str12, String str13, String str14, F2fDynamicStartPayEvent f2fDynamicStartPayEvent, String str15, String str16, String str17, String str18, int i26, String str19, int i27, String str20, String str21) {
        int i28;
        int i29 = 0;
        this.f147672y = 0.0d;
        this.P = null;
        this.S = "";
        m2.j("Micromsg.NetSceneTenpayRemittanceGen", "payScene: %s, channel: %s dynamicCodeUrl: %s mch_name: %s nickname: %s receiver_true_name %s placeorder_reserves: %s unpayType: %s cancel_outtradeno:%s cancel_reason:%s placeorderAttach:%s", Integer.valueOf(i16), Integer.valueOf(i19), str11, str12, str13, str14, str18, i26 + "", str19, Integer.valueOf(i27), str21);
        this.f147672y = d16;
        this.A = i16;
        this.S = str2;
        HashMap map = new HashMap();
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16 + "");
        map.put("transfer_scene", i17 + "");
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(Math.round(d16 * 100.0d));
        map.put("fee", sb6.toString());
        map.put("fee_type", str);
        map.put("receiver_name", str2);
        map.put("receiver_openid", str10);
        map.put("mask_truename", str3);
        map.put("mch_name", str12);
        map.put("nickname", str13);
        map.put("receiver_true_name", str14);
        map.put("dynamic_code_source", (f2fDynamicStartPayEvent == null || f2fDynamicStartPayEvent.f51570g.f212915c != 1) ? "0" : "1");
        map.put("input_name", str15);
        map.put("checkname_sign", str16);
        map.put("truename_extend", str17);
        map.put("placeorder_reserves", str18);
        map.put("cancel_outtradeno", str19);
        map.put("unpay_type", i26 + "");
        map.put("cancel_reason", i27 + "");
        map.put("group_username", str20);
        map.put("placeorder_attach", str21);
        if (!x8.K0(str20)) {
            if (b2.C(str20)) {
                map.put("group_type", "2");
            } else {
                map.put("group_type", "1");
            }
        }
        this.P = f2fDynamicStartPayEvent;
        try {
            if (i16 == 33 || i16 == 32) {
                if (!x8.K0(str4)) {
                    map.put("f2f_payer_desc", eo.r0.b(str4, rv.f32703b));
                }
                if (!x8.K0(str8)) {
                    map.put("desc", eo.r0.b(str8, rv.f32703b));
                }
                if (!x8.K0(str11)) {
                    map.put("dynamic_code_url", eo.r0.b(str11, rv.f32703b));
                }
            } else {
                if (!x8.K0(str4)) {
                    map.put("desc", eo.r0.b(str4, rv.f32703b));
                }
                if (x8.K0(str4) || x8.K0(str7)) {
                    i28 = 0;
                    map.put("desc_has_address", String.valueOf(i28));
                } else {
                    loop0: for (int i36 = 0; i36 < str4.length(); i36++) {
                        for (int i37 = 0; i37 < str7.length(); i37++) {
                            if (str4.charAt(i36) == str7.charAt(i37)) {
                                m2.j("Micromsg.NetSceneTenpayRemittanceGen", "find equal char: %s, %s, %s", Character.valueOf(str4.charAt(i36)), Integer.valueOf(i36), Integer.valueOf(i37));
                                i28 = 1;
                                break loop0;
                            }
                        }
                    }
                    i28 = 0;
                    map.put("desc_has_address", String.valueOf(i28));
                }
            }
        } catch (UnsupportedEncodingException e16) {
            m2.e("Micromsg.NetSceneTenpayRemittanceGen", e16.getMessage(), e16);
        }
        map.put("transfer_qrcode_id", str9);
        if (i17 == 0 || i17 == 2) {
            rg0.j1.i();
            long jLongValue = ((Long) rg0.j1.u().d().l(147457, 0L)).longValue();
            if ((16 & jLongValue) != 0) {
                i29 = 2;
            } else if ((jLongValue & 32) != 0) {
                i29 = 1;
            }
            map.put("delay_confirm_flag", "" + i29);
        }
        setRequestData(map);
        int i38 = this.A;
        if (i38 == 32 || i38 == 33) {
            HashMap map2 = new HashMap();
            map2.put("channel", i19 + "");
            setWXRequestData(map2);
        }
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        int i16 = this.A;
        return (i16 == 32 || i16 == 33) ? 1582 : 1544;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 0;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        int i16 = this.A;
        return (i16 == 32 || i16 == 33) ? "/cgi-bin/mmpay-bin/f2fplaceorder" : "/cgi-bin/mmpay-bin/transferplaceorder";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (i16 == 0 || i16 == 2) {
            if (jSONObject.has("used_fee")) {
                this.f147665r = jSONObject.optDouble("used_fee");
            } else {
                m2.e("Micromsg.NetSceneTenpayRemittanceGen", "remain_fee is null", null);
            }
            if (jSONObject.has("retcode")) {
                this.W = jSONObject.optInt("retcode", 0);
            }
            this.f147654d = jSONObject.optString("req_key");
            this.f147655e = jSONObject.optInt("tansfering_num", 0);
            this.f147659i = jSONObject.optString("transfer_interrupt_desc");
            this.f147660m = jSONObject.optString("appmsgcontent");
            this.f147662o = jSONObject.optString("transfer_interrupt_charge_desc");
            this.f147663p = jSONObject.optInt("is_show_charge") == 1;
            this.f147666s = jSONObject.optString("receiver_true_name");
            this.f147667t = jSONObject.optString("f2f_id", "");
            this.f147668u = jSONObject.optString("trans_id", "");
            this.f147669v = jSONObject.optString("extend_str", "");
            this.f147670w = jSONObject.optString("receiver_open_id", "");
            this.f147671x = jSONObject.optInt("amount", 0);
            this.D = jSONObject.optString("transfer_id", "");
            this.E = jSONObject.optString(oa.b.TRANSACTION_ID, "");
            this.F = jSONObject.optString("receiver_openid", "");
            if (x8.K0(this.f147666s)) {
                m2.e("Micromsg.NetSceneTenpayRemittanceGen", "receiver_true_name is null", null);
            }
            if (jSONObject.has("remain_fee")) {
                jSONObject.optDouble("remain_fee");
            } else {
                m2.e("Micromsg.NetSceneTenpayRemittanceGen", "remain_fee is null", null);
            }
            if (jSONObject.has("exceed_fee")) {
                this.f147664q = jSONObject.optDouble("exceed_fee");
            } else {
                m2.e("Micromsg.NetSceneTenpayRemittanceGen", "exceed_fee is null", null);
            }
            if (jSONObject.has("charge_fee")) {
                this.f147661n = jSONObject.optDouble("charge_fee");
            } else {
                m2.e("Micromsg.NetSceneTenpayRemittanceGen", "charge_fee is null", null);
            }
            if (jSONObject.has("free_limit")) {
                jSONObject.optDouble("free_limit");
            } else {
                m2.e("Micromsg.NetSceneTenpayRemittanceGen", "free_limit is null", null);
            }
            if (jSONObject.has("showmessage")) {
                m2.j("Micromsg.NetSceneTenpayRemittanceGen", "has alert item", null);
                rf4.a aVar = new rf4.a();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("showmessage");
                aVar.f344967b = jSONObjectOptJSONObject.optString("left_button_wording");
                aVar.f344968c = jSONObjectOptJSONObject.optString("right_button_wording");
                aVar.f344969d = jSONObjectOptJSONObject.optString("right_button_url");
                this.f147673z = aVar;
                aVar.f344966a = str;
            }
            if (jSONObject.has("fee")) {
                this.B = jSONObject.optString("fee");
            }
            if (jSONObject.has("double_check_wording")) {
                m2.j("Micromsg.NetSceneTenpayRemittanceGen", "has fee, show alert", null);
                this.C = jSONObject.optString("double_check_wording");
            }
            if (jSONObject.has("zaitu_message")) {
                m2.j("Micromsg.NetSceneTenpayRemittanceGen", "has zaitu_message", null);
                p0 p0Var = new p0();
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("zaitu_message");
                p0Var.f147642a = jSONObjectOptJSONObject2.optString("wording");
                p0Var.f147643b = jSONObjectOptJSONObject2.optString("open_button");
                p0Var.f147644c = jSONObjectOptJSONObject2.optString("bill_url");
                this.f147656f = p0Var;
            }
            if (jSONObject.has("amount_reinput_page")) {
                m2.j("Micromsg.NetSceneTenpayRemittanceGen", "has amount_reinput_page", null);
                o0 o0Var = new o0();
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("amount_reinput_page");
                o0Var.f147612a = jSONObjectOptJSONObject3.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                o0Var.f147613b = jSONObjectOptJSONObject3.optString("wording");
                this.f147657g = o0Var;
            }
            this.f147658h = jSONObject.optString("placeorder_attach");
            this.G = jSONObject.optInt("scan_scene", 0);
            this.H = jSONObject.optString("placeorder_suc_sign");
            this.I = jSONObject.optString("pay_suc_extend");
            if (TextUtils.isEmpty(this.f147660m)) {
                m2.e("Micromsg.NetSceneTenpayRemittanceGen", "appmsgcontent is null", null);
            }
            this.f147653J = jSONObject.optInt("get_dynamic_code_flag", 0);
            this.K = jSONObject.optString("get_dynamic_code_sign", "");
            this.L = jSONObject.optString("get_dynamic_code_extend", "");
            this.M = jSONObject.optString("show_paying_wording", "");
            this.N = jSONObject.optString("dynamic_code_spam_wording", "");
            this.Q = jSONObject.optInt("need_checkname", 0);
            int iOptInt = jSONObject.optInt("return_to_session", 0);
            this.T = iOptInt;
            m2.j("Micromsg.NetSceneTenpayRemittanceGen", "return_to_session:%s", Integer.valueOf(iOptInt));
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("namemessage");
            if (jSONObjectOptJSONObject4 != null) {
                uy uyVar = new uy();
                this.R = uyVar;
                uyVar.f412077d = jSONObjectOptJSONObject4.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                this.R.f412080g = jSONObjectOptJSONObject4.optString("checkname_sign");
                this.R.f412079f = jSONObjectOptJSONObject4.optString("display_name");
                this.R.f412078e = jSONObjectOptJSONObject4.optString("wording");
                this.R.f412081h = jSONObjectOptJSONObject4.optInt("message_type", 0);
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("msg_check_info");
            if (jSONObjectOptJSONObject5 != null) {
                this.V = jSONObjectOptJSONObject5.optLong("msg_check_sec", 0L);
                this.U = jSONObjectOptJSONObject5.optString("msg_check_str", "");
            }
        }
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public boolean shouldResolveJsonWhenError() {
        return true;
    }
}
