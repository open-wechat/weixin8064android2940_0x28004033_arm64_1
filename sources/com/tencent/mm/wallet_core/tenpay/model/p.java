package com.tencent.mm.wallet_core.tenpay.model;

import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.id_verify.util.SetPwdInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.t;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public abstract class p extends r implements t {

    /* renamed from: n */
    public String f200699n;

    /* renamed from: o */
    public String f200700o;

    /* renamed from: p */
    public String f200701p;

    /* renamed from: q */
    public String f200702q;

    /* renamed from: r */
    public String f200703r;

    /* renamed from: s */
    public RealnameGuideHelper f200704s;

    /* renamed from: v */
    public String f200707v;

    /* renamed from: d */
    public final Map f200692d = new HashMap();

    /* renamed from: e */
    public int f200693e = 0;

    /* renamed from: f */
    public boolean f200694f = false;

    /* renamed from: g */
    public int f200695g = 0;

    /* renamed from: h */
    public int f200696h = 0;

    /* renamed from: i */
    public String f200697i = null;

    /* renamed from: m */
    public JSONObject f200698m = null;

    /* renamed from: t */
    public boolean f200705t = false;

    /* renamed from: u */
    public int f200706u = 0;

    /* renamed from: w */
    public int f200708w = -1;

    public abstract boolean K();

    public void L(String str, String str2, int i16, int i17, String str3, String str4) {
        HashMap map = (HashMap) this.f200692d;
        map.put("req_key", str);
        map.put(oa.b.TRANSACTION_ID, str2);
        map.put("pay_scene", i16 + "");
        map.put("bank_type", str3);
        map.put("channel", i17 + "");
        map.put("bind_serial", str4);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.r, com.tencent.mm.wallet_core.tenpay.model.o
    public boolean canRetry() {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.r, com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        boolean z16;
        SetPwdInfo setPwdInfo;
        if (!this.f200694f) {
            this.f200696h = i16;
            this.f200697i = str;
            this.f200698m = jSONObject;
            this.f200694f = true;
            if (jSONObject != null) {
                this.f200693e = jSONObject.optInt("query_order_flag", 0);
            }
        }
        if (jSONObject == null || !jSONObject.has("real_name_info")) {
            z16 = false;
        } else {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("real_name_info");
            this.f200699n = jSONObjectOptJSONObject.optString("guide_flag");
            this.f200700o = jSONObjectOptJSONObject.optString("guide_wording");
            this.f200701p = jSONObjectOptJSONObject.optString("left_button_wording");
            this.f200702q = jSONObjectOptJSONObject.optString("right_button_wording");
            this.f200703r = jSONObjectOptJSONObject.optString("upload_credit_url");
            z16 = true;
        }
        if (jSONObject == null || !jSONObject.has("set_pwd_info")) {
            setPwdInfo = null;
        } else {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("set_pwd_info");
            setPwdInfo = new SetPwdInfo();
            setPwdInfo.f169494e = jSONObjectOptJSONObject2.optString("guide_wording");
            setPwdInfo.f169495f = jSONObjectOptJSONObject2.optString("left_button_wording");
            setPwdInfo.f169496g = jSONObjectOptJSONObject2.optString("right_button_wording");
            setPwdInfo.f169493d = jSONObjectOptJSONObject2.optInt("send_pwd_msg");
            z16 = true;
        }
        if (z16 && ("1".equals(this.f200699n) || "2".equals(this.f200699n) || setPwdInfo != null)) {
            RealnameGuideHelper realnameGuideHelper = new RealnameGuideHelper();
            this.f200704s = realnameGuideHelper;
            String str2 = this.f200699n;
            String str3 = this.f200700o;
            String str4 = this.f200701p;
            String str5 = this.f200702q;
            String str6 = this.f200703r;
            realnameGuideHelper.f169485d = setPwdInfo;
            realnameGuideHelper.f169486e = str2;
            realnameGuideHelper.f169487f = str3;
            realnameGuideHelper.f169488g = str4;
            realnameGuideHelper.f169489h = str5;
            realnameGuideHelper.f169490i = str6;
            realnameGuideHelper.f169492n = 0;
        }
        this.f200707v = jSONObject.optString("forget_pwd_url", "");
        this.f200708w = jSONObject.optInt("is_clear_failure", -1);
        m2.j("MicroMsg.NetSceneTenpayDelayQueryBase", "forget_pwd_url %s", this.f200707v);
        this.f200705t = true;
        super.onGYNetEnd(i16, str, jSONObject);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.r, com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd2(com.tencent.mm.wallet_core.model.o oVar, JSONObject jSONObject) {
        m2.j("MicroMsg.NetSceneTenpayDelayQueryBase", "always callback: %s,%s", Integer.valueOf(oVar.f200596b), oVar.f200597c);
        super.onGYNetEnd2(oVar, jSONObject);
        if (this.f200705t || this.f200694f) {
            return;
        }
        this.f200695g = oVar.f200595a;
        this.f200696h = oVar.f200596b;
        this.f200697i = oVar.f200597c;
        if (jSONObject != null) {
            this.f200693e = jSONObject.optInt("query_order_flag", 0);
            this.f200698m = jSONObject;
        }
        this.f200694f = true;
    }
}
