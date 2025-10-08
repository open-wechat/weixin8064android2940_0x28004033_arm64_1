package com.tencent.mm.plugin.remittance.model;

import android.util.Base64;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.wxpaysdk.api.ResendMsgInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.bp3;
import wq4.fl4;
import wq4.g86;
import wq4.gc0;
import wq4.jh5;
import wq4.ko;

/* loaded from: classes10.dex */
public class g1 extends com.tencent.mm.wallet_core.tenpay.model.o {
    public int A;
    public ArrayList B;
    public fl4 C;
    public w0 D;
    public ArrayList E;
    public b1 F;

    /* renamed from: d */
    public final String f147517d;

    /* renamed from: e */
    public int f147518e;

    /* renamed from: f */
    public double f147519f;

    /* renamed from: g */
    public String f147520g;

    /* renamed from: h */
    public int f147521h;

    /* renamed from: i */
    public String f147522i;

    /* renamed from: m */
    public String f147523m;

    /* renamed from: n */
    public boolean f147524n;

    /* renamed from: o */
    public int f147525o;

    /* renamed from: p */
    public String f147526p;

    /* renamed from: q */
    public final int f147527q;

    /* renamed from: r */
    public String f147528r;

    /* renamed from: s */
    public String f147529s;

    /* renamed from: t */
    public int f147530t;

    /* renamed from: u */
    public String f147531u;

    /* renamed from: v */
    public s0 f147532v;

    /* renamed from: w */
    public u0 f147533w;

    /* renamed from: x */
    public e1 f147534x;

    /* renamed from: y */
    public ResendMsgInfo f147535y;

    /* renamed from: z */
    public ArrayList f147536z;

    public g1(int i16, String str, String str2, int i17, String str3) {
        this.f147517d = null;
        this.f147517d = str2;
        this.f147527q = i16;
        HashMap map = new HashMap();
        map.put("transfer_id", str2);
        map.put("trans_id", str);
        map.put("invalid_time", i17 + "");
        map.put("group_username", str3);
        setRequestData(map);
    }

    public static v0 K(JSONObject jSONObject) {
        v0 v0Var = new v0();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        v0Var.f147726a = jSONObject.optInt("type");
        v0Var.f147727b = jSONObject.optString("url");
        v0Var.f147728c = jSONObject.optString(d4.COL_USERNAME);
        v0Var.f147729d = jSONObject.optString("pagepath");
        return v0Var;
    }

    public static z0 L(JSONObject jSONObject) throws JSONException {
        gc0 gc0Var;
        x0 x0Var;
        ArrayList arrayList;
        z0 z0Var = new z0();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        z0Var.f147750a = jSONObject.optInt("recv_channel_type");
        z0Var.f147751b = jSONObject.optString("recv_channel_name");
        String strOptString = jSONObject.optString("recv_channel_name_icon", "");
        if (!x8.K0(strOptString)) {
            try {
                byte[] bArrDecode = Base64.decode(strOptString, 0);
                if (bArrDecode.length > 0) {
                    bp3 bp3Var = new bp3();
                    z0Var.f147752c = bp3Var;
                    bp3Var.parseFrom(bArrDecode);
                }
            } catch (IOException e16) {
                m2.j("Micromsg.NetSceneTenpayRemittanceQuery", "parse recv_channel_name_icon error\uff1a%s", e16.getMessage());
            }
        }
        z0Var.f147753d = jSONObject.optString("recv_channel_logo");
        z0Var.f147754e = jSONObject.optString("recv_channel_logo_darkmode");
        z0Var.f147755f = jSONObject.optInt("recv_channel_avail_state");
        z0Var.f147756g = jSONObject.optInt("recv_channel_unavail_reason");
        z0Var.f147757h = jSONObject.optString("first_choose_wording");
        z0Var.f147758i = N(jSONObject.optJSONObject("jump_remind_info"));
        z0Var.f147765p = jSONObject.optInt("choose_guide_display_times", 3);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dynamic_bg_color");
        d1 d1Var = null;
        if (jSONObjectOptJSONObject == null) {
            gc0Var = null;
        } else {
            gc0Var = new gc0();
            gc0Var.f399786d = jSONObjectOptJSONObject.optLong("normal_color");
            gc0Var.f399787e = jSONObjectOptJSONObject.optLong("dark_mode_color");
        }
        z0Var.f147766q = gc0Var;
        try {
            byte[] bArrDecode2 = Base64.decode(jSONObject.optString("float_button", ""), 0);
            if (bArrDecode2.length != 0) {
                ko koVar = new ko();
                z0Var.f147767r = koVar;
                koVar.parseFrom(bArrDecode2);
            }
        } catch (IOException unused) {
        }
        z0Var.f147759j = P(jSONObject.optJSONObject("unavail_tips"));
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("recv_channel_sub_title");
        if (jSONObjectOptJSONObject2 == null) {
            x0Var = null;
        } else {
            x0Var = new x0();
            try {
                byte[] bArrDecode3 = Base64.decode(jSONObjectOptJSONObject2.optString("wording", ""), 0);
                if (bArrDecode3.length != 0) {
                    g86 g86Var = new g86();
                    x0Var.f147742a = g86Var;
                    g86Var.parseFrom(bArrDecode3);
                }
            } catch (IOException e17) {
                m2.n("Micromsg.NetSceneTenpayRemittanceQuery", e17, "", new Object[0]);
            }
            try {
                byte[] bArrDecode4 = Base64.decode(jSONObjectOptJSONObject2.optString("info_icon", ""), 0);
                if (bArrDecode4.length != 0) {
                    ko koVar2 = new ko();
                    x0Var.f147743b = koVar2;
                    koVar2.parseFrom(bArrDecode4);
                }
            } catch (IOException unused2) {
            }
            try {
                byte[] bArrDecode5 = Base64.decode(jSONObjectOptJSONObject2.optString("used_wording", ""), 0);
                if (bArrDecode5.length != 0) {
                    g86 g86Var2 = new g86();
                    x0Var.f147744c = g86Var2;
                    g86Var2.parseFrom(bArrDecode5);
                }
            } catch (IOException e18) {
                m2.n("Micromsg.NetSceneTenpayRemittanceQuery", e18, "", new Object[0]);
            }
            try {
                byte[] bArrDecode6 = Base64.decode(jSONObjectOptJSONObject2.optString("used_info_icon", ""), 0);
                if (bArrDecode6.length != 0) {
                    ko koVar3 = new ko();
                    x0Var.f147745d = koVar3;
                    koVar3.parseFrom(bArrDecode6);
                }
            } catch (IOException unused3) {
            }
            x0Var.f147746e = jSONObjectOptJSONObject2.optString("click_id");
        }
        z0Var.f147760k = x0Var;
        try {
            byte[] bArrDecode7 = Base64.decode(jSONObject.optString("recv_channel_name_note", ""), 0);
            if (bArrDecode7.length != 0) {
                g86 g86Var3 = new g86();
                z0Var.f147761l = g86Var3;
                g86Var3.parseFrom(bArrDecode7);
            }
        } catch (IOException unused4) {
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("switch_availchannel_tips");
        if (jSONArrayOptJSONArray == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                try {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i16);
                    if (jSONObject2 != null) {
                        y0 y0Var = new y0();
                        y0Var.f147747a = jSONObject2.optInt("recv_channel_type", 0);
                        y0Var.f147748b = P(jSONObject2.optJSONObject("switch_tips"));
                        arrayList.add(y0Var);
                    }
                } catch (JSONException e19) {
                    m2.j("Micromsg.NetSceneTenpayRemittanceQuery", "parseOptionItemList error\uff1a%s", e19.getMessage());
                }
            }
        }
        z0Var.f147762m = arrayList;
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("once_usage_tips");
        if (jSONObjectOptJSONObject3 != null) {
            z0Var.f147763n = P(jSONObjectOptJSONObject3);
        }
        String strOptString2 = jSONObject.optString("first_choose_guide", "");
        if (!x8.K0(strOptString2)) {
            try {
                byte[] bArrDecode8 = Base64.decode(strOptString2, 0);
                if (bArrDecode8.length != 0) {
                    jh5 jh5Var = new jh5();
                    z0Var.f147764o = jh5Var;
                    jh5Var.parseFrom(bArrDecode8);
                }
            } catch (IOException e26) {
                m2.j("Micromsg.NetSceneTenpayRemittanceQuery", "parse first_choose_guide error\uff1a%s", e26.getMessage());
            }
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("sub_recv_channel_info");
        if (jSONObjectOptJSONObject4 != null) {
            d1Var = new d1();
            d1Var.f147495a = jSONObjectOptJSONObject4.optString("sub_recv_channel_title", "");
            d1Var.f147496b = jSONObjectOptJSONObject4.optInt("default_sub_recv_channel_id", 0);
            d1Var.f147497c = jSONObjectOptJSONObject4.optString("sub_recv_channel_list_title", "");
            ArrayList arrayList2 = new ArrayList();
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject4.optJSONArray("sub_recv_channel_list");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i17 = 0; i17 < jSONArrayOptJSONArray2.length(); i17++) {
                    JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray2.optJSONObject(i17);
                    if (jSONObjectOptJSONObject5 != null) {
                        c1 c1Var = new c1();
                        c1Var.f147490a = jSONObjectOptJSONObject5.optInt(d4.COL_ID, 0);
                        c1Var.f147491b = jSONObjectOptJSONObject5.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "");
                        arrayList2.add(c1Var);
                    }
                }
            }
            d1Var.f147498d = arrayList2;
        }
        z0Var.f147768s = d1Var;
        return z0Var;
    }

    public static a1 M(JSONObject jSONObject) {
        ArrayList arrayList = null;
        if (jSONObject == null) {
            return null;
        }
        a1 a1Var = new a1();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("recv_channel_type_list");
        if (jSONArrayOptJSONArray != null) {
            arrayList = new ArrayList();
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                try {
                    arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(i16)));
                } catch (JSONException e16) {
                    m2.j("Micromsg.NetSceneTenpayRemittanceQuery", "parseOptionItemList error\uff1a%s", e16.getMessage());
                }
            }
        }
        a1Var.f147477a = arrayList;
        return a1Var;
    }

    public static e1 N(JSONObject jSONObject) {
        e1 e1Var = new e1();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        e1Var.f147501a = jSONObject.optString("wording");
        e1Var.f147502b = K(jSONObject.optJSONObject("jump_info"));
        return e1Var;
    }

    public static ArrayList O(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        m2.j("Micromsg.NetSceneTenpayRemittanceQuery", "parseTextInfoList res\uff1a%s", jSONArray.toString());
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                if (jSONObject != null) {
                    arrayList.add(N(jSONObject));
                }
            } catch (JSONException e16) {
                m2.j("Micromsg.NetSceneTenpayRemittanceQuery", "parseTextInfoList error\uff1a%s", e16.getMessage());
            }
        }
        return arrayList;
    }

    public static f1 P(JSONObject jSONObject) {
        f1 f1Var = new f1();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        f1Var.f147505a = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        f1Var.f147506b = jSONObject.optString("wording");
        f1Var.f147507c = jSONObject.optString("btn_text");
        return f1Var;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1628;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 0;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/transferquery";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) throws JSONException {
        w0 w0Var;
        ArrayList arrayList;
        if (i16 != 0) {
            return;
        }
        this.f147518e = jSONObject.optInt("pay_time");
        this.f147519f = jSONObject.optDouble("fee") / 100.0d;
        this.f147520g = jSONObject.optString("fee_type");
        this.f147521h = jSONObject.optInt("trans_status");
        jSONObject.optString("trans_status_name");
        this.f147525o = jSONObject.optInt("modify_time");
        this.f147523m = jSONObject.optString("payer_name");
        this.f147522i = jSONObject.optString("receiver_name");
        this.f147524n = jSONObject.optBoolean("is_payer");
        this.f147526p = jSONObject.optString("refund_bank_type");
        this.f147528r = jSONObject.optString("status_desc");
        this.f147529s = jSONObject.optString("status_supplementary");
        this.f147530t = jSONObject.optInt("delay_confirm_flag");
        jSONObject.optString("banner_content");
        jSONObject.optString("banner_url");
        this.f147531u = jSONObject.optString("desc");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("addr_info");
        s0 s0Var = new s0();
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        s0Var.f147701a = jSONObjectOptJSONObject.optString("address_name");
        s0Var.f147702b = jSONObjectOptJSONObject.optString("phone_num");
        s0Var.f147703c = jSONObjectOptJSONObject.optString("address");
        this.f147532v = s0Var;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("exposure_info");
        u0 u0Var = new u0();
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = new JSONObject();
        }
        u0Var.f147719a = jSONObjectOptJSONObject2.optString("icon");
        u0Var.f147720b = jSONObjectOptJSONObject2.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        u0Var.f147721c = jSONObjectOptJSONObject2.optString("wording");
        u0Var.f147722d = jSONObjectOptJSONObject2.optInt("is_show_btn");
        u0Var.f147723e = jSONObjectOptJSONObject2.optString("btn_wording");
        u0Var.f147724f = K(jSONObjectOptJSONObject2.optJSONObject("jump_info"));
        this.f147533w = u0Var;
        this.f147534x = N(jSONObject.optJSONObject("text_info"));
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("resend_info");
        ResendMsgInfo resendMsgInfo = new ResendMsgInfo();
        if (jSONObjectOptJSONObject3 == null) {
            jSONObjectOptJSONObject3 = new JSONObject();
        }
        resendMsgInfo.f178374d = jSONObjectOptJSONObject3.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        resendMsgInfo.f178375e = jSONObjectOptJSONObject3.optString("pic");
        resendMsgInfo.f178376f = jSONObjectOptJSONObject3.optString("description");
        resendMsgInfo.f178377g = jSONObjectOptJSONObject3.optString("left_button_wording");
        resendMsgInfo.f178378h = jSONObjectOptJSONObject3.optString("right_button_wording");
        this.f147535y = resendMsgInfo;
        N(jSONObject.optJSONObject("middle_info"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("desc_item_list");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        m2.j("Micromsg.NetSceneTenpayRemittanceQuery", "parseDescItemList res\uff1a%s", jSONArrayOptJSONArray.toString());
        ArrayList arrayList2 = new ArrayList();
        for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
            try {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i17);
                if (jSONObject2 != null) {
                    t0 t0Var = new t0();
                    t0Var.f147710a = jSONObject2.optString("key");
                    t0Var.f147711b = jSONObject2.optString("value");
                    t0Var.f147712c = jSONObject2.optBoolean("is_separate_line");
                    try {
                        byte[] bArrDecode = Base64.decode(jSONObject2.optString("value_text", ""), 0);
                        if (bArrDecode.length != 0) {
                            g86 g86Var = new g86();
                            t0Var.f147713d = g86Var;
                            g86Var.parseFrom(bArrDecode);
                        }
                    } catch (IOException e16) {
                        m2.n("Micromsg.NetSceneTenpayRemittanceQuery", e16, "", new Object[0]);
                    }
                    arrayList2.add(t0Var);
                }
            } catch (JSONException e17) {
                m2.j("Micromsg.NetSceneTenpayRemittanceQuery", "parseDescItemList error\uff1a%s", e17.getMessage());
            }
        }
        this.f147536z = arrayList2;
        this.A = jSONObject.optInt("trade_mem_type", 0);
        this.E = O(jSONObject.optJSONArray("upright_corner_list"));
        this.C = com.tencent.mm.wallet_core.ui.r1.o0(jSONObject.optJSONObject("notice_item"));
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("recv_account_info");
        b1 b1Var = null;
        if (jSONObjectOptJSONObject4 == null) {
            w0Var = null;
        } else {
            w0Var = new w0();
            w0Var.f147732a = P(jSONObjectOptJSONObject4.optJSONObject("acct_usage_tips"));
            w0Var.f147733b = jSONObjectOptJSONObject4.optString("no_availabel_account_wording");
            w0Var.f147734c = jSONObjectOptJSONObject4.optString("list_title");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject4.optJSONArray("recv_channel");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            ArrayList arrayList3 = new ArrayList();
            for (int i18 = 0; i18 < jSONArrayOptJSONArray2.length(); i18++) {
                try {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i18);
                    if (jSONObject3 != null) {
                        arrayList3.add(L(jSONObject3));
                    }
                } catch (JSONException e18) {
                    m2.j("Micromsg.NetSceneTenpayRemittanceQuery", "parseOptionItemList error\uff1a%s", e18.getMessage());
                }
            }
            w0Var.f147735d = arrayList3;
            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject4.optJSONArray("recv_channel_group_list");
            if (jSONArrayOptJSONArray3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (int i19 = 0; i19 < jSONArrayOptJSONArray3.length(); i19++) {
                    try {
                        JSONObject jSONObject4 = jSONArrayOptJSONArray3.getJSONObject(i19);
                        if (jSONObject4 != null) {
                            arrayList.add(M(jSONObject4));
                        }
                    } catch (JSONException e19) {
                        m2.j("Micromsg.NetSceneTenpayRemittanceQuery", "parseOptionItemList error\uff1a%s", e19.getMessage());
                    }
                }
            }
            w0Var.f147736e = arrayList;
            w0Var.f147737f = jSONObjectOptJSONObject4.optInt("default_recv_channel_type");
            w0Var.f147738g = jSONObjectOptJSONObject4.optString("default_recv_channel_event_id");
        }
        this.D = w0Var;
        this.B = O(jSONObject.optJSONArray("customer_info_list"));
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("operation_info");
        if (jSONObjectOptJSONObject5 != null) {
            b1Var = new b1();
            b1Var.f147481a = jSONObjectOptJSONObject5.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            b1Var.f147482b = jSONObjectOptJSONObject5.optString("left_subtitle");
            b1Var.f147483c = jSONObjectOptJSONObject5.optString("left_wording");
            b1Var.f147484d = jSONObjectOptJSONObject5.optString("right_subtitle");
            b1Var.f147485e = jSONObjectOptJSONObject5.optString("right_wording");
            b1Var.f147486f = K(jSONObjectOptJSONObject5.optJSONObject("jump_info"));
        }
        this.F = b1Var;
    }
}
