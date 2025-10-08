package xe4;

import bv4.n0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import pb0.a3;
import rf4.m1;
import rg0.j1;
import vn.w0;

/* loaded from: classes4.dex */
public class p extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f422925m = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f422926d;

    /* renamed from: e, reason: collision with root package name */
    public String f422927e;

    /* renamed from: f, reason: collision with root package name */
    public int f422928f;

    /* renamed from: g, reason: collision with root package name */
    public String f422929g;

    /* renamed from: h, reason: collision with root package name */
    public String f422930h;

    /* renamed from: i, reason: collision with root package name */
    public String f422931i;

    public p() {
        HashMap map = new HashMap();
        map.put("deviceid", w0.g(false));
        setRequestData(map);
    }

    public boolean K(String str) {
        char cCharAt;
        if (x8.K0(str)) {
            return false;
        }
        int length = str.length();
        do {
            length--;
            if (length >= 0) {
                cCharAt = str.charAt(length);
                if (cCharAt < '0') {
                    break;
                }
            } else {
                return true;
            }
        } while (cCharAt <= '9');
        return false;
    }

    public final m1 L(JSONObject jSONObject, String str) {
        m1 m1Var = new m1();
        m1Var.field_is_show = jSONObject.optInt("show_label", 0);
        m1Var.field_pref_key = str;
        m1Var.field_pref_title = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        m1Var.field_pref_desc = jSONObject.optString("desc");
        m1Var.field_logo_url = jSONObject.optString("logo_url");
        m1Var.field_jump_type = jSONObject.optInt("jump_type");
        m1Var.field_pref_url = jSONObject.optString("jump_h5_url");
        m1Var.field_tinyapp_username = jSONObject.optString("tinyapp_username");
        m1Var.field_tinyapp_path = jSONObject.optString("tinyapp_path");
        return m1Var;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1654;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o, com.tencent.mm.wallet_core.model.z0
    public int getPayCgicmd() {
        return 100000;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 0;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/paymanage";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.NetSceneTenpayPayManager", "errCode:" + i16 + ";errMsg:" + str, null);
        jSONObject.toString();
        if (i16 == 0) {
            String strOptString = jSONObject.optString("is_show_deduct", "0");
            this.f422926d = x8.O(K(strOptString) ? strOptString : "0", 0);
            this.f422927e = jSONObject.optString("deduct_show_url", "");
            String strOptString2 = jSONObject.optString("deduct_cache_time", "");
            if (!K(strOptString2)) {
                strOptString2 = "84600";
            }
            this.f422928f = x8.O(strOptString2, 0);
            this.f422929g = jSONObject.optString("deduct_title", "");
            this.f422930h = jSONObject.optString("realname_url", "");
            this.f422931i = jSONObject.optString("forget_pwd_url", "");
            String strOptString3 = jSONObject.optString("payway_select_wording", "");
            String strOptString4 = jSONObject.optString("payway_change_wording", "");
            m1 m1Var = new m1();
            m1Var.field_is_show = this.f422926d;
            m1Var.field_pref_key = "wallet_open_auto_pay";
            m1Var.field_pref_title = this.f422929g;
            m1Var.field_pref_url = this.f422927e;
            m1Var.field_jump_type = 1;
            ((a3) n0.c(a3.class)).Ca().x0("wallet_open_auto_pay");
            m2.j("MicroMsg.NetSceneTenpayPayManager", "deductCacheTime %s forget_pwd_url %s", Integer.valueOf(this.f422928f), this.f422931i);
            ((a3) n0.c(a3.class)).Ca().insert(m1Var);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("switch_wallet");
            if (jSONObjectOptJSONObject != null) {
                m1 m1VarL = L(jSONObjectOptJSONObject, "wallet_switch_currency");
                ((a3) n0.c(a3.class)).Ca().x0("wallet_switch_currency");
                ((a3) n0.c(a3.class)).Ca().insert(m1VarL);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("im_mch");
            if (jSONObjectOptJSONObject2 != null) {
                m1 m1VarL2 = L(jSONObjectOptJSONObject2, "wallet_im_mch");
                ((a3) n0.c(a3.class)).Ca().x0("wallet_im_mch");
                ((a3) n0.c(a3.class)).Ca().insert(m1VarL2);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("deduct_manage");
            if (jSONObjectOptJSONObject3 != null) {
                m1 m1VarL3 = L(jSONObjectOptJSONObject3, "wallet_open_auto_pay");
                ((a3) n0.c(a3.class)).Ca().x0("wallet_open_auto_pay");
                ((a3) n0.c(a3.class)).Ca().insert(m1VarL3);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("extra_sections");
            if (jSONArrayOptJSONArray != null) {
                j1.i();
                j1.u().d().x(y2.USERINFO_PAY_MANAGE_EXTRA_SECTION_DATA_STRING_SYNC, jSONArrayOptJSONArray.toString());
            } else {
                j1.i();
                j1.u().d().x(y2.USERINFO_PAY_MANAGE_EXTRA_SECTION_DATA_STRING_SYNC, " ");
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("unreg_info");
            if (jSONObjectOptJSONObject4 != null) {
                String strOptString5 = jSONObjectOptJSONObject4.optString("unreg_title", "");
                String strOptString6 = jSONObjectOptJSONObject4.optString("unreg_url", "");
                j1.i();
                j1.u().d().x(y2.USERINFO_WALLET_USERINFO_UNREGTITLE_TYPE_STRING_SYNC, strOptString5);
                j1.i();
                j1.u().d().x(y2.USERINFO_WALLET_USERINFO_UNREGURL_TYPE_STRING_SYNC, strOptString6);
            } else {
                j1.i();
                j1.u().d().x(y2.USERINFO_WALLET_USERINFO_UNREGTITLE_TYPE_STRING_SYNC, "");
                j1.i();
                j1.u().d().x(y2.USERINFO_WALLET_USERINFO_UNREGURL_TYPE_STRING_SYNC, "");
            }
            j1.i();
            j1.u().d().x(y2.USERINFO_WALLET_PREF_INFO_CACHE_TIME_LONG_SYNC, Long.valueOf(new Date().getTime() / 1000));
            j1.i();
            j1.u().d().x(y2.USERINFO_WALLET_PREF_INFO_EXPIRES_INT_SYNC, Integer.valueOf(this.f422928f));
            j1.i();
            j1.u().d().x(y2.USERINFO_WALLET_REALNAME_URL_STRING_SYNC, this.f422930h);
            j1.i();
            j1.u().d().x(y2.USERINFO_WALLET_DEDUCT_FORGET_URL_STRING, this.f422931i);
            if (!x8.K0(strOptString3)) {
                j1.i();
                j1.u().d().x(y2.USERINFO_WALLET_DEDUCT_SELECT_WORDING_STRING, strOptString3);
            }
            if (!x8.K0(strOptString4)) {
                j1.i();
                j1.u().d().x(y2.USERINFO_WALLET_DEDUCT_CHANGE_WORDING_STRING, strOptString4);
            }
            j1.i();
            j1.u().d().i(true);
        }
    }
}
