package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;
import wq4.nn3;

/* loaded from: classes10.dex */
public class u5 extends p5 {

    /* renamed from: h */
    public String f136936h;

    /* renamed from: i */
    public String f136937i;

    /* renamed from: m */
    public String f136938m;

    /* renamed from: n */
    public int f136939n;

    /* renamed from: o */
    public String f136940o;

    public u5(int i16, long j16, long j17, int i17, String str, String str2, String str3, String str4, String str5, String str6, int i18, String str7) {
        this(i16, j16, j17, i17, str, str2, str3, str4, str5, str6, i18, str7, "", 0, 0, "", "", 0, "");
    }

    public static boolean N(com.tencent.mm.modelbase.n1 n1Var) {
        try {
            JSONObject jSONObject = new JSONObject(yy0.j1.f(((nn3) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a).f405824d));
            if (jSONObject.has("showmess")) {
                int iOptInt = jSONObject.optJSONObject("showmess").optInt("return_to_session", 0);
                boolean z16 = x8.f182599a;
                if (iOptInt == 1) {
                    return true;
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetScenePrepareLuckyMoney", "ifReturnByReturnToSession() Exception\uff1a%s", e16.getMessage());
        }
        return false;
    }

    public static rf4.a O(u5 u5Var, JSONObject jSONObject) {
        rf4.a aVar = new rf4.a();
        aVar.f344966a = jSONObject.optString("retmsg");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("showmess");
        aVar.f344967b = jSONObjectOptJSONObject.optString("left_button_wording");
        aVar.f344968c = jSONObjectOptJSONObject.optString("right_button_wording");
        aVar.f344969d = jSONObjectOptJSONObject.optString("right_button_url");
        if (u5Var != null) {
            jSONObject.optInt("return_to_session", 0);
        }
        return aVar;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/requestwxhb";
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1575;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetScenePrepareLuckyMoney", "errCode: %s, errMsg: %s \uff0cjson\uff1a%s", Integer.valueOf(i16), str, jSONObject.toString());
        this.f136936h = jSONObject.optString("sendId");
        this.f136937i = jSONObject.optString("reqkey");
        this.f136938m = jSONObject.optString("sendMsgXml");
        jSONObject.optString("guide_flag", "0");
        jSONObject.optString("guide_wording");
        jSONObject.optString("left_button_wording", "");
        jSONObject.optString("right_button_wording", "");
        jSONObject.optString("upload_credit_url", "");
        this.f136940o = jSONObject.optString("id_sign", "");
        if (jSONObject.has("showmess")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetScenePrepareLuckyMoney", "has alert item", null);
            O(this, jSONObject);
        }
    }

    public u5(int i16, long j16, long j17, int i17, String str, String str2, String str3, String str4, String str5, String str6, int i18, String str7, String str8, int i19, int i26, String str9, String str10, int i27, String str11) {
        Object[] objArr = new Object[4];
        objArr[0] = str8;
        objArr[1] = Integer.valueOf(i19);
        objArr[2] = Integer.valueOf(i26);
        boolean z16 = x8.f182599a;
        objArr[3] = str9 == null ? "" : str9;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetScenePrepareLuckyMoney", "NetScenePrepareLuckyMoney() uniqueId:%s, userConfiremJump:%s, unpayType:%s, cancelSendId:%s", objArr);
        this.f136939n = i16;
        HashMap map = new HashMap();
        if (i17 == 3) {
            map.put("totalNum", "1");
        } else {
            map.put("totalNum", i16 + "");
        }
        map.put("totalAmount", j16 + "");
        map.put("perValue", j17 + "");
        map.put("hbType", i17 + "");
        map.put("wishing", URLEncoder.encode(str == null ? "" : str));
        map.put("sendUserName", str5);
        if (!x8.K0(str8)) {
            map.put("unique_id", str8);
        }
        map.put("user_confirm_jump", String.valueOf(i19));
        map.put("unpay_type", String.valueOf(i26));
        map.put("cancel_sendid", str9);
        map.put("expression_md5", str10);
        map.put("expression_type", "" + i27);
        if (!x8.K0(str3)) {
            map.put(gl.d4.COL_USERNAME, str3);
            if (com.tencent.mm.storage.d3.E4(str3)) {
                map.put("chatroomUserCnt", ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str3) + "");
            }
        }
        if (!x8.K0(str2)) {
            map.put("headImg", URLEncoder.encode(str2));
            map.put("nickName", URLEncoder.encode(str6 == null ? "" : str6));
            if (!x8.K0(str4)) {
                map.put("receiveNickName", URLEncoder.encode(str4));
            }
        }
        map.put("inWay", i18 + "");
        if (i18 == 0 || i18 == 1 || i18 == 7) {
            map.put("needSendToMySelf", "0");
        }
        if (!x8.K0(str7)) {
            map.put("showSourceMac", URLEncoder.encode(str7));
        }
        map.put("exclusiveRecvUsername", str11);
        setRequestData(map);
    }
}
