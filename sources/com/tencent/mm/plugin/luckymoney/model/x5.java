package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class x5 extends p5 {

    /* renamed from: h, reason: collision with root package name */
    public String f136985h;

    /* renamed from: i, reason: collision with root package name */
    public String f136986i;

    /* renamed from: m, reason: collision with root package name */
    public String f136987m;

    public x5(int i16, String str, String str2, String str3, String str4, String str5, int i17, String str6, int i18, String str7, int i19, int i26, String str8, w5 w5Var) {
        HashMap map = new HashMap();
        map.put("amount", i16 + "");
        boolean z16 = x8.f182599a;
        map.put("wishing", URLEncoder.encode(str == null ? "" : str));
        map.put("sendUserName", str4);
        if (!x8.K0(str3)) {
            map.put(gl.d4.COL_USERNAME, str3);
        }
        if (!x8.K0(str2)) {
            map.put("headImg", URLEncoder.encode(str2));
        }
        if (!x8.K0(str5)) {
            map.put("nickName", URLEncoder.encode(str5 == null ? "" : str5));
        }
        map.put("inWay", i17 + "");
        map.put("imageId", "");
        map.put("imageAesKey", "");
        map.put("imageLength", "0");
        map.put("expressionurl", str6);
        map.put("expressiontype", "" + i18);
        if (w5Var != null) {
            map.put("voice_url", w5Var.f136951a);
            map.put("voice_aeskey", w5Var.f136952b);
            map.put("voice_file_length", w5Var.f136953c + "");
            map.put("voice_playtime", w5Var.f136954d + "");
            map.put("voice_format", "4");
            map.put("voice_key_words", w5Var.f136955e);
        }
        if (!x8.K0(str7)) {
            map.put("unique_id", str7);
        }
        map.put("user_confirm_jump", "" + i19);
        map.put("unpay_type", "" + i26);
        if (!x8.K0(str8)) {
            map.put("cancel_sendid", str8);
        }
        setRequestData(map);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/yearrequestwxhb";
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1643;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        this.f136985h = jSONObject.optString("sendId");
        this.f136986i = jSONObject.optString("reqkey");
        this.f136987m = jSONObject.optString("sendMsgXml");
    }
}
