package jf4;

import bv4.n0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.wallet_core.model.ECardInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.model.f1;
import gl.d4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import pb0.a3;
import rf4.p0;
import rf4.r0;
import rf4.r1;
import rf4.x0;
import rg0.j1;

/* loaded from: classes10.dex */
public class e0 extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public String f279664d;

    /* renamed from: q */
    public ECardInfo f279674q;

    /* renamed from: r */
    public final int f279675r;

    /* renamed from: s */
    public final Map f279676s;

    /* renamed from: t */
    public final Map f279677t;

    /* renamed from: u */
    public rf4.s f279678u;

    /* renamed from: v */
    public p0 f279679v;

    /* renamed from: w */
    public r0 f279680w;

    /* renamed from: x */
    public ArrayList f279681x;

    /* renamed from: y */
    public String f279682y;

    /* renamed from: e */
    public String f279665e = "";

    /* renamed from: f */
    public int f279666f = 0;

    /* renamed from: g */
    public String f279667g = "";

    /* renamed from: h */
    public String f279668h = "";

    /* renamed from: i */
    public String f279669i = "";

    /* renamed from: m */
    public String f279670m = "";

    /* renamed from: n */
    public String f279671n = "";

    /* renamed from: o */
    public String f279672o = "";

    /* renamed from: p */
    public final LinkedList f279673p = new LinkedList();

    /* renamed from: z */
    public String f279683z = "";
    public String A = "";
    public String B = "";
    public boolean C = false;

    public e0(String str, int i16) {
        this.f279675r = 0;
        m2.j("MicroMsg.NetSceneTenpayQueryBindBankcard", "NetSceneTenpayQueryBoundBankcard scene:%s", Integer.valueOf(i16));
        HashMap map = new HashMap();
        this.f279676s = map;
        this.f279675r = i16;
        map.put("req_key", str);
        map.put("bind_query_scene", "" + i16);
        fq2.a aVar = (fq2.a) j1.s(fq2.a.class);
        if (aVar == null || !aVar.isRoot()) {
            map.put("is_root", "0");
        } else {
            map.put("is_root", "1");
        }
        if (aVar != null) {
            map.put("is_device_open_touch", "1");
            Map mapT = aVar.t();
            if (mapT != null) {
                map.putAll(mapT);
            }
            m2.j("MicroMsg.NetSceneTenpayQueryBindBankcard", "is_device_open_touch is true", null);
        } else {
            map.put("is_device_open_touch", "0");
            m2.j("MicroMsg.NetSceneTenpayQueryBindBankcard", "is_device_open_touch is false", null);
        }
        setRequestData(map);
        HashMap map2 = new HashMap();
        this.f279677t = map2;
        j1.i();
        String str2 = (String) j1.u().d().l(196612, null);
        j1.i();
        String str3 = (String) j1.u().d().l(196613, null);
        map2.put("bind_serial", str2);
        map2.put("last_bind_serial", str3);
        setWXRequestData(map2);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.v.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 72;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/bindquerynew";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONObject jSONObjectOptJSONObject;
        if (i16 != 0) {
            return;
        }
        p0 p0Var = null;
        rf4.s sVar = null;
        if (jSONObject.has("real_name_info")) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("real_name_info");
            ECardInfo.b(jSONObjectOptJSONObject2);
            m2.j("MicroMsg.NetSceneTenpayQueryBindBankcard", "get real_name_info %s", jSONObjectOptJSONObject2.toString());
            this.f279664d = jSONObjectOptJSONObject2.optString("guide_flag");
            jSONObjectOptJSONObject2.optString("guide_wording");
            jSONObjectOptJSONObject2.optString("left_button_wording");
            jSONObjectOptJSONObject2.optString("right_button_wording");
            jSONObjectOptJSONObject2.optString("upload_credit_url");
            this.f279665e = jSONObjectOptJSONObject2.optString("done_button_wording");
            this.f279666f = jSONObjectOptJSONObject2.optInt("is_show_protocol", 0);
            this.f279667g = jSONObjectOptJSONObject2.optString("left_protocol_wording");
            this.f279668h = jSONObjectOptJSONObject2.optString("new_upload_credit_url");
            this.f279669i = jSONObjectOptJSONObject2.optString("protocol_url");
            this.f279670m = jSONObjectOptJSONObject2.optString("right_protocol_wording");
            this.f279671n = jSONObjectOptJSONObject2.optString("subtitle");
            this.f279672o = jSONObjectOptJSONObject2.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("upload_reasons");
            LinkedList linkedList = this.f279673p;
            linkedList.clear();
            if (jSONArrayOptJSONArray3 != null) {
                for (int i17 = 0; i17 < jSONArrayOptJSONArray3.length(); i17++) {
                    linkedList.add(jSONArrayOptJSONArray3.optString(i17));
                }
            }
            if (jSONObjectOptJSONObject2.has("ecard_info")) {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("ecard_info");
                ECardInfo eCardInfo = new ECardInfo();
                this.f279674q = eCardInfo;
                eCardInfo.f169606p = this.f279672o;
                eCardInfo.f169607q = new ArrayList(linkedList);
                ECardInfo eCardInfo2 = this.f279674q;
                eCardInfo2.f169609s = this.f279669i;
                eCardInfo2.f169610t = this.f279667g;
                eCardInfo2.f169611u = this.f279670m;
                eCardInfo2.f169608r = this.f279665e;
                eCardInfo2.f169597d = jSONObjectOptJSONObject3.optInt("ecard_open_scene", 0);
                this.f279674q.f169598e = jSONObjectOptJSONObject3.optString("ecard_type", "");
                this.f279674q.f169599f = jSONObjectOptJSONObject3.optInt("show_check_box", 0);
                this.f279674q.f169600g = jSONObjectOptJSONObject3.optInt("check_box_selected", 0);
                this.f279674q.f169601h = jSONObjectOptJSONObject3.optString("check_box_left_wording", "");
                this.f279674q.f169602i = jSONObjectOptJSONObject3.optString("check_box_right_wording", "");
                this.f279674q.f169603m = jSONObjectOptJSONObject3.optString("check_box_url", "");
                this.f279674q.f169604n = jSONObjectOptJSONObject3.optInt("is_upload_credid", 0);
                this.f279674q.f169605o = jSONObjectOptJSONObject3.optString("upload_credit_url", "");
            }
        } else {
            ECardInfo.b(null);
        }
        if (jSONObject.has("user_info") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("user_info")) != null) {
            this.B = jSONObjectOptJSONObject.optString("true_name");
            this.f279683z = jSONObjectOptJSONObject.optString("cre_name");
            this.A = jSONObjectOptJSONObject.optString("cre_type");
            if (!x8.K0(this.B)) {
                j1.i();
                j1.u().d().x(y2.USERINFO_BINDQUERYNEW_TRUE_NAME_STRING, this.B);
            }
            if (!x8.K0(this.f279683z)) {
                j1.i();
                j1.u().d().x(y2.USERINFO_BINDQUERYNEW_CRE_NAME_STRING, this.f279683z);
            }
            if (!x8.K0(this.A)) {
                j1.i();
                j1.u().d().x(y2.USERINFO_BINDQUERYNEW_CRE_TYPE_STRING, this.A);
            }
        }
        boolean zHas = jSONObject.has("paymenu_array");
        int i18 = this.f279675r;
        if (zHas && i18 == 1 && (jSONArrayOptJSONArray2 = jSONObject.optJSONArray("paymenu_array")) != null) {
            String string = jSONArrayOptJSONArray2.toString();
            j1.i();
            j1.u().d().x(y2.USERINFO_WALLET_INDEX_MAIDAN_STRING_SYNC, string);
        }
        if (jSONObject.has("pay_manage_label") && (jSONArrayOptJSONArray = jSONObject.optJSONArray("pay_manage_label")) != null) {
            this.f279681x = new ArrayList();
            for (int i19 = 0; i19 < jSONArrayOptJSONArray.length(); i19++) {
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(i19);
                if (jSONObjectOptJSONObject4 != null) {
                    this.f279681x.add(x0.a(jSONObjectOptJSONObject4));
                }
            }
            j1.i();
            j1.u().d().x(y2.USERINFO_WALLET_PAY_MANAGE_LABEL_LIST_STRING_SYNC, jSONArrayOptJSONArray.toString());
        }
        if (jSONObject.has("home_half_page")) {
            this.f279682y = jSONObject.optString("home_half_page");
        }
        long jOptLong = jSONObject.optLong("time_stamp");
        if (jOptLong > 0) {
            f1.b("" + jOptLong);
        } else {
            m2.s("MicroMsg.NetSceneTenpayQueryBindBankcard", "no time_stamp in bindquerynew.", null);
        }
        r1.k(jSONObject, i18, true, this.C);
        if (r1.h(i18) || i18 == 1) {
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("bind_card_menu");
            if (jSONObjectOptJSONObject5 != null) {
                jSONObjectOptJSONObject5.toString();
                j1.i();
                j1.u().d().x(y2.USERINFO_WALLET_BIND_CARD_MENU_STRING_SYNC, jSONObjectOptJSONObject5.toString());
            } else {
                j1.i();
                j1.u().d().x(y2.USERINFO_WALLET_BIND_CARD_MENU_STRING_SYNC, "");
            }
        }
        fq2.a aVar = (fq2.a) j1.s(fq2.a.class);
        if (aVar != null) {
            m2.j("MicroMsg.NetSceneTenpayQueryBindBankcard", "IFingerPrintMgr is not null", null);
            aVar.N7();
            int iG = ((a3) n0.c(a3.class)).Ma().G();
            if (iG == 0) {
                if (aVar.H6()) {
                    cq2.a aVar2 = (cq2.a) aVar;
                    aVar2.e(((a3) n0.c(a3.class)).Ma().v());
                    aVar2.d(false);
                } else if (aVar.i6()) {
                    cq2.a aVar3 = (cq2.a) aVar;
                    aVar3.d(((a3) n0.c(a3.class)).Ma().v());
                    aVar3.e(false);
                }
            } else if (iG == 1 && aVar.H6()) {
                cq2.a aVar4 = (cq2.a) aVar;
                aVar4.e(((a3) n0.c(a3.class)).Ma().v());
                aVar4.d(false);
            } else if (iG == 2 && aVar.i6()) {
                cq2.a aVar5 = (cq2.a) aVar;
                aVar5.d(((a3) n0.c(a3.class)).Ma().v());
                aVar5.e(false);
            }
        } else {
            m2.e("MicroMsg.NetSceneTenpayQueryBindBankcard", "IFingerPrintMgr is null", null);
        }
        if (i18 == 10) {
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("action_entry");
            if (jSONObjectOptJSONObject6 != null) {
                sVar = new rf4.s();
                jSONObjectOptJSONObject6.optString(d4.COL_ID);
                sVar.f345112a = jSONObjectOptJSONObject6.optString("wording");
                jSONObjectOptJSONObject6.optString("color");
                sVar.f345113b = jSONObjectOptJSONObject6.optInt("type");
                sVar.f345114c = jSONObjectOptJSONObject6.optString("native_url");
                sVar.f345115d = jSONObjectOptJSONObject6.optString("web_url");
                sVar.f345116e = jSONObjectOptJSONObject6.optString("tiny_app_username");
                sVar.f345117f = jSONObjectOptJSONObject6.optString("tiny_app_path");
                jSONObjectOptJSONObject6.optInt("entrance_type");
            }
            this.f279678u = sVar;
            return;
        }
        if (i18 == 8) {
            if (jSONObject.has("block_layer")) {
                JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("block_layer");
                if (jSONObjectOptJSONObject7 != null) {
                    p0Var = new p0();
                    p0Var.f345089a = jSONObjectOptJSONObject7.optInt("view_id");
                    p0Var.f345090b = jSONObjectOptJSONObject7.optInt("is_show_block_layer");
                    p0Var.f345091c = jSONObjectOptJSONObject7.optInt("waiting_time");
                    p0Var.f345092d = jSONObjectOptJSONObject7.optString("main_wording");
                    p0Var.f345093e = jSONObjectOptJSONObject7.optString("reminder_content");
                    p0Var.f345095g = jSONObjectOptJSONObject7.optString("repayment_tiny_app_path");
                    p0Var.f345094f = jSONObjectOptJSONObject7.optString("repayment_tiny_app_username");
                }
                this.f279679v = p0Var;
            }
            JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("disable_block_layer");
            if (jSONObjectOptJSONObject8 == null) {
                ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().j(y2.USERINFO_WALLET_OFFLINE_DISABLE_BLOCK_LAYER_STRING_SYNC, "");
            } else {
                this.f279680w = r0.a(jSONObjectOptJSONObject8);
                ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().j(y2.USERINFO_WALLET_OFFLINE_DISABLE_BLOCK_LAYER_STRING_SYNC, jSONObjectOptJSONObject8.toString());
            }
        }
    }
}
