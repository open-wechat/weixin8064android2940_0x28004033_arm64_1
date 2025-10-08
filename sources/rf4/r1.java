package rf4;

import android.text.TextUtils;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import gl.d4;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import nt0.z9;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.d25;
import wq4.ic;
import wq4.jc;
import wq4.kc;
import wq4.nm4;
import wq4.om4;

/* loaded from: classes10.dex */
public abstract class r1 {
    /* JADX WARN: Multi-variable type inference failed */
    public static Bankcard a(JSONObject jSONObject, int i16) {
        int i17;
        Object[] objArr = new Object[1];
        objArr[0] = jSONObject == null ? "" : jSONObject;
        m2.j("MicroMsg.WalletQueryBankcardParser", "Bankcard getBalance %s", objArr);
        if (jSONObject == null || jSONObject.length() <= 0) {
            m2.j("MicroMsg.WalletQueryBankcardParser", "getBalance() json == null or json.length() == 0", null);
            return null;
        }
        Bankcard bankcard = new Bankcard(1);
        q1 q1Var = new q1(jSONObject.optLong("time_out", 7200L), jSONObject.optLong("balance_version", -1L), jSONObject.optInt("avail_balance"), bankcard);
        Pattern pattern = com.tencent.mm.wallet_core.ui.r1.f200865a;
        rg0.j1.i();
        rg0.j1.n().f345592b.g(new z9(new com.tencent.mm.wallet_core.ui.i1(new String[]{"wallet_balance_version", "wallet_balance_last_update_time", "wallet_balance"}, q1Var), null));
        bankcard.H2 = com.tencent.mm.wallet_core.ui.r1.j(jSONObject.optString("avail_balance", "0"), "100", 2, RoundingMode.HALF_UP);
        bankcard.I2 = jSONObject.optString("balance_show_wording");
        bankcard.N2 = jSONObject.optString("max_fetch_wording");
        bankcard.O2 = jSONObject.optString("avail_fetch_wording");
        bankcard.J2 = com.tencent.mm.wallet_core.ui.r1.j(jSONObject.optString("fetch_balance", "0"), "100", 2, RoundingMode.HALF_UP);
        bankcard.field_cardType |= 8;
        bankcard.field_bankcardType = jSONObject.optString("balance_bank_type");
        bankcard.field_bindSerial = jSONObject.optString("balance_bind_serial");
        int iOptInt = jSONObject.optInt("default_card_state", 0);
        bankcard.field_defaultCardState = iOptInt;
        m2.j("MicroMsg.WalletQueryBankcardParser", "balance default stats\uff1a%s", Integer.valueOf(iOptInt));
        String strOptString = jSONObject.optString("balance_forbid_word");
        bankcard.field_forbidWord = strOptString;
        if (x8.K0(strOptString)) {
            i17 = 0;
            bankcard.field_bankcardState = 0;
        } else {
            bankcard.field_bankcardState = 8;
            i17 = 0;
        }
        bankcard.field_fetchArriveTime = jSONObject.optLong("fetch_arrive_time");
        bankcard.field_mobile = jSONObject.optString("mobile");
        bankcard.field_support_micropay = jSONObject.optInt("support_micropay", i17) != 1 ? i17 : 1;
        m2.j("MicroMsg.WalletQueryBankcardParser", "getBalance() support_micropay:" + jSONObject.optInt("support_micropay", i17), null);
        String strOptString2 = jSONObject.optString("balance_list_url");
        bankcard.K2 = strOptString2;
        m2.j("MicroMsg.WalletQueryBankcardParser", "carson balance_list_url: %s", strOptString2);
        String string = a3.f181960a.getString(R.string.ked);
        bankcard.field_desc = string;
        bankcard.field_bankName = string;
        bankcard.field_bankcardTail = "10000";
        bankcard.field_forbid_title = jSONObject.optString("forbid_title");
        bankcard.field_forbid_url = jSONObject.optString("forbid_url");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("prompt_info");
        if (jSONObjectOptJSONObject != null) {
            bankcard.field_prompt_info_prompt_text = jSONObjectOptJSONObject.optString("prompt_text");
            bankcard.field_prompt_info_jump_text = jSONObjectOptJSONObject.optString("jump_text");
            bankcard.field_prompt_info_jump_url = jSONObjectOptJSONObject.optString("jump_url");
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("balance_menu_info");
        if (jSONObjectOptJSONObject2 != null) {
            rg0.j1.u().d().x(y2.USERINFO_WALLET_BALANCE_MENU_INFO_STRING_SYNC, jSONObjectOptJSONObject2.toString());
        } else {
            rg0.j1.u().d().x(y2.USERINFO_WALLET_BALANCE_MENU_INFO_STRING_SYNC, "");
        }
        if (i16 == 10) {
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("lqp_entrance_info");
            if (jSONObjectOptJSONObject3 != null) {
                ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(y2.USERINFO_WALLET_BALANCE_ENTRANCE_INFO_STRING_SYNC, jSONObjectOptJSONObject3.toString());
            } else {
                ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(y2.USERINFO_WALLET_BALANCE_ENTRANCE_INFO_STRING_SYNC, "");
            }
        }
        return bankcard;
    }

    public static Bankcard b(ic icVar) throws JSONException {
        m2.j("MicroMsg.WalletQueryBankcardParser", "Bankcard getBalance from balance info %s", icVar);
        if (icVar == null) {
            return null;
        }
        Bankcard bankcard = new Bankcard(1);
        q1 q1Var = new q1(icVar.f401469u, icVar.f401468t, x8.U(icVar.f401460i, 0L), bankcard);
        Pattern pattern = com.tencent.mm.wallet_core.ui.r1.f200865a;
        rg0.j1.i();
        rg0.j1.n().f345592b.g(new z9(new com.tencent.mm.wallet_core.ui.i1(new String[]{"wallet_balance_version", "wallet_balance_last_update_time", "wallet_balance"}, q1Var), null));
        bankcard.H2 = com.tencent.mm.wallet_core.ui.r1.j(icVar.f401460i, "100", 2, RoundingMode.HALF_UP);
        bankcard.I2 = icVar.f401473y;
        bankcard.N2 = icVar.f401467s;
        bankcard.O2 = icVar.f401466r;
        bankcard.J2 = com.tencent.mm.wallet_core.ui.r1.j(icVar.f401462n, "100", 2, RoundingMode.HALF_UP);
        bankcard.field_cardType |= 8;
        bankcard.field_bankcardType = icVar.f401456e;
        bankcard.field_bindSerial = icVar.f401457f;
        String str = icVar.f401458g;
        bankcard.field_forbidWord = str;
        if (x8.K0(str)) {
            bankcard.field_bankcardState = 0;
        } else {
            bankcard.field_bankcardState = 8;
        }
        bankcard.field_mobile = icVar.f401463o;
        bankcard.field_support_micropay = x8.O(icVar.f401464p, 0) == 1;
        m2.j("MicroMsg.WalletQueryBankcardParser", "getBalance() support_micropay:" + icVar.f401464p, null);
        bankcard.K2 = icVar.f401465q;
        String string = a3.f181960a.getString(R.string.ked);
        bankcard.field_desc = string;
        bankcard.field_bankName = string;
        bankcard.field_bankcardTail = "10000";
        bankcard.field_forbid_title = icVar.f401471w;
        bankcard.field_forbid_url = icVar.f401472x;
        d25 d25Var = icVar.B;
        if (d25Var != null) {
            bankcard.field_prompt_info_prompt_text = d25Var.f396984d;
            bankcard.field_prompt_info_jump_text = d25Var.f396985e;
            bankcard.field_prompt_info_jump_url = d25Var.f396986f;
        }
        jc jcVar = icVar.A;
        if (jcVar != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("is_show_menu", jcVar.f402258d);
                LinkedList<kc> linkedList = jcVar.f402259e;
                JSONArray jSONArray = new JSONArray();
                for (kc kcVar : linkedList) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, kcVar.f403026d);
                    jSONObject2.put("jump_type", kcVar.f403027e);
                    jSONObject2.put("jump_h5_url", kcVar.f403028f);
                    jSONObject2.put("tinyapp_username", kcVar.f403029g);
                    jSONObject2.put("tinyapp_path", kcVar.f403030h);
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("balance_menu_item", jSONArray);
            } catch (Exception e16) {
                m2.n("MicroMsg.WalletQueryBankcardParser", e16, "Bankcard getBalance from balance, assemble menuInfoJson error: %s", e16.getMessage());
            }
            jSONObject.toString();
            rg0.j1.u().d().x(y2.USERINFO_WALLET_BALANCE_MENU_INFO_STRING_SYNC, jSONObject.toString());
        } else {
            rg0.j1.u().d().x(y2.USERINFO_WALLET_BALANCE_MENU_INFO_STRING_SYNC, "");
        }
        return bankcard;
    }

    public static f c(JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            m2.e("MicroMsg.WalletQueryBankcardParser", "getBalanceFetchInfo(), json is null", null);
            return null;
        }
        m2.e("MicroMsg.WalletQueryBankcardParser", "getBalanceFetchInfo(), json is valid", null);
        f fVar = new f();
        fVar.f345004a = jSONObject.optString("fetch_charge_title");
        m2.j("MicroMsg.WalletQueryBankcardParser", "fetch_charge_title:" + fVar.f345004a, null);
        if (z16) {
            m2.j("MicroMsg.WalletQueryBankcardParser", "isBindQuery true", null);
            fVar.f345007d = jSONObject.optInt("is_cal_charge", 0);
            fVar.f345006c = jSONObject.optInt("is_show_charge", 0);
            fVar.f345008e = jSONObject.optInt("is_full_fetch_direct", 0);
            fVar.f345010g = com.tencent.mm.wallet_core.ui.r1.j(jSONObject.optString("min_charge_fee", "0"), "100", 2, RoundingMode.HALF_UP);
            fVar.f345009f = com.tencent.mm.wallet_core.ui.r1.j(jSONObject.optString("remain_fee", "0"), "100", 2, RoundingMode.HALF_UP);
            fVar.f345011h = jSONObject.optString("card_list_wording_title", "");
            fVar.f345012i = jSONObject.optString("card_list_wording_content", "");
            if (jSONObject.has("withdraw_sector")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("withdraw_sector");
                c cVar = new c();
                if (jSONObjectOptJSONObject != null) {
                    try {
                        jSONObjectOptJSONObject.optString("sector_title", "");
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("label");
                        if (jSONArrayOptJSONArray != null) {
                            cVar.f344986a = new e[jSONArrayOptJSONArray.length()];
                            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i16);
                                e eVar = new e();
                                eVar.f344996a = jSONObject2.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
                                eVar.f344997b = jSONObject2.optString("desc", "");
                                jSONObject2.optString("logo_url", "");
                                eVar.f344998c = jSONObject2.optInt("jump_type");
                                eVar.f344999d = jSONObject2.optString("jump_url", "");
                                eVar.f345000e = jSONObject2.optString(d4.COL_USERNAME, "");
                                eVar.f345001f = jSONObject2.optString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
                                cVar.f344986a[i16] = eVar;
                            }
                        }
                    } catch (JSONException unused) {
                    }
                }
                fVar.f345013j = cVar;
            }
            m2.j("MicroMsg.WalletQueryBankcardParser", " is_cal_charge:" + fVar.f345007d + " is_show_charge:" + fVar.f345006c + " min_charge_fee:" + fVar.f345010g + " remain_fee:" + fVar.f345009f + " is_full_fetch_direct:" + fVar.f345008e, null);
        } else {
            m2.j("MicroMsg.WalletQueryBankcardParser", "isBindQuery false", null);
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("item");
        if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
            m2.e("MicroMsg.WalletQueryBankcardParser", "getBalanceFetchInfo(), itemJsonArray is null", null);
        } else {
            fVar.f345005b = new LinkedList();
            for (int i17 = 0; i17 < jSONArrayOptJSONArray2.length(); i17++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i17);
                if (jSONObjectOptJSONObject2 != null) {
                    d dVar = new d();
                    dVar.f344989a = jSONObjectOptJSONObject2.optString("key");
                    dVar.f344990b = jSONObjectOptJSONObject2.optString("value");
                    m2.j("MicroMsg.WalletQueryBankcardParser", "feeItem.key is " + dVar.f344989a + " , feeItem.value is " + dVar.f344990b, null);
                    if (!TextUtils.isEmpty(dVar.f344989a) && !TextUtils.isEmpty(dVar.f344990b)) {
                        fVar.f345005b.add(dVar);
                    }
                } else {
                    m2.e("MicroMsg.WalletQueryBankcardParser", "item index " + i17 + " is empty", null);
                }
            }
            m2.j("MicroMsg.WalletQueryBankcardParser", "itemsList size is " + fVar.f345005b.size(), null);
        }
        return fVar;
    }

    public static k0 d(JSONObject jSONObject) {
        if (jSONObject == null) {
            m2.e("MicroMsg.WalletQueryBankcardParser", "getLoanEntryInfo json is null", null);
            return null;
        }
        m2.j("MicroMsg.WalletQueryBankcardParser", "getLoanEntryInfo()", null);
        k0 k0Var = new k0();
        k0Var.field_title = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        k0Var.field_loan_jump_url = jSONObject.optString("loan_jump_url");
        m2.j("MicroMsg.WalletQueryBankcardParser", "getLoanEntryInfo() field_loan_jump_url:" + k0Var.field_loan_jump_url, null);
        k0Var.field_is_show_entry = jSONObject.optInt("is_show_entry", 0);
        k0Var.field_tips = jSONObject.optString("tips");
        k0Var.field_is_overdue = jSONObject.optInt("is_overdue", 0);
        if (jSONObject.has("available_otb")) {
            k0Var.field_available_otb = com.tencent.mm.wallet_core.ui.r1.n(jSONObject.optDouble("available_otb") / 100.0d, "CNY");
        }
        if (jSONObject.has(oa.b.INDEX)) {
            k0Var.field_red_dot_index = jSONObject.optInt(oa.b.INDEX);
        }
        m2.j("MicroMsg.WalletQueryBankcardParser", "getLoanEntryInfo() field_index:" + k0Var.field_red_dot_index + "  field_is_overdue:" + k0Var.field_is_overdue + "  field_is_show_entry:" + k0Var.field_is_show_entry, null);
        return k0Var;
    }

    public static Bankcard e(JSONObject jSONObject) {
        if (jSONObject == null) {
            m2.e("MicroMsg.WalletQueryBankcardParser", "getLqtInfo, json object is null!", null);
            return null;
        }
        m2.j("MicroMsg.WalletQueryBankcardParser", "now get getLqtInfo: %s", jSONObject.toString());
        Bankcard bankcard = new Bankcard(1);
        bankcard.field_bankcardType = jSONObject.optString("lqt_bank_type");
        bankcard.field_bindSerial = jSONObject.optString("lqt_bind_serial");
        int iOptInt = jSONObject.optInt("default_card_state", 0);
        bankcard.field_defaultCardState = iOptInt;
        m2.j("MicroMsg.WalletQueryBankcardParser", "lqt default stats\uff1a%s", Integer.valueOf(iOptInt));
        bankcard.field_bankName = jSONObject.optString("lqt_bank_name");
        bankcard.H2 = jSONObject.optLong("total_balance") / 100.0d;
        bankcard.J2 = jSONObject.optLong("avail_balance") / 100.0d;
        k kVar = new k();
        bankcard.T2 = kVar;
        kVar.f345049a = jSONObject.optString("lqt_logo_url");
        bankcard.field_forbidWord = jSONObject.optString("lqt_forbid_word");
        bankcard.field_forbid_title = jSONObject.optString("forbid_title");
        bankcard.field_forbid_url = jSONObject.optString("forbid_url");
        bankcard.I2 = jSONObject.optString("lqt_show_wording");
        bankcard.field_mobile = jSONObject.optString("mobile");
        bankcard.field_support_micropay = jSONObject.optInt("support_micropay", 0) == 1;
        bankcard.field_cardType |= 64;
        if (x8.K0(bankcard.field_bankName)) {
            bankcard.field_bankName = a3.f181960a.getString(R.string.kr3);
        }
        bankcard.field_desc = bankcard.field_bankName;
        if (x8.K0(bankcard.field_forbidWord)) {
            bankcard.field_bankcardState = 0;
        } else {
            bankcard.field_bankcardState = 8;
        }
        return bankcard;
    }

    public static v1 f(JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.WalletQueryBankcardParser", "getUserInfo()", null);
        v1 v1Var = new v1();
        if (jSONObject == null || jSONObject.length() <= 0) {
            m2.e("MicroMsg.WalletQueryBankcardParser", "getUserInfo() json == null or json.length() == 0", null);
            return null;
        }
        v1Var.field_is_reg = jSONObject.getInt("is_reg");
        v1Var.field_true_name = jSONObject.optString("true_name");
        v1Var.field_cre_type = jSONObject.optInt("cre_type", -1);
        String strOptString = jSONObject.optString("last_card_bind_serialno");
        v1Var.field_main_card_bind_serialno = strOptString;
        m2.j("MicroMsg.WalletQueryBankcardParser", "mUserInfo.field_main_card_bind_serialno \uff1a%s", strOptString);
        v1Var.field_cre_name = jSONObject.optString("cre_name");
        v1Var.field_ftf_pay_url = jSONObject.optString("transfer_url");
        v1Var.field_reset_passwd_flag = jSONObject.optString("reset_passwd_flag");
        v1Var.field_find_passwd_url = jSONObject.optString("reset_passwd_url");
        v1Var.field_forget_passwd_url = jSONObject.optString("forget_passwd_url");
        ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().D(v1Var.field_main_card_bind_serialno);
        v1Var.field_isDomesticUser = "2".equals(jSONObject.optString("icard_user_flag", "2"));
        v1Var.field_authen_account_type = jSONObject.optInt("authen_account_type", -1);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("touch_info");
        if (jSONObjectOptJSONObject != null) {
            v1Var.field_is_open_touch = jSONObjectOptJSONObject.optInt("is_open_touch", 0);
            v1Var.field_soter_pay_open_type = jSONObjectOptJSONObject.optInt("soter_pay_open_type", 0);
        } else {
            m2.e("MicroMsg.WalletQueryBankcardParser", "touch_info is null ", null);
            v1Var.field_is_open_touch = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().v() ? 1 : 0;
            v1Var.field_soter_pay_open_type = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().G();
            m2.e("MicroMsg.WalletQueryBankcardParser", "old field_is_open_touch is " + v1Var.field_is_open_touch, null);
        }
        v1Var.field_lct_wording = jSONObject.optString("lct_wording");
        v1Var.field_lct_url = jSONObject.optString("lct_url");
        m2.j("MicroMsg.WalletQueryBankcardParser", "field_lct_wording: " + v1Var.field_lct_wording + ", field_lct_url:" + v1Var.field_lct_url, null);
        v1Var.field_lqt_state = jSONObject.optInt("lqt_state", -1);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("lqb_show_info");
        m2.j("MicroMsg.WalletQueryBankcardParser", "field_lqt_state: %s, lqb_show_info: %s", Integer.valueOf(v1Var.field_lqt_state), jSONObjectOptJSONObject2);
        if (jSONObjectOptJSONObject2 != null) {
            v1Var.field_is_show_lqb = jSONObjectOptJSONObject2.optInt("is_show_lqb");
            v1Var.field_is_open_lqb = jSONObjectOptJSONObject2.optInt("is_open_lqb");
            v1Var.field_lqb_open_url = jSONObjectOptJSONObject2.optString("lqb_open_url");
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("lqt_cell_info");
        m2.j("MicroMsg.WalletQueryBankcardParser", "lqt_cell_info: %s", jSONObjectOptJSONObject3);
        if (jSONObjectOptJSONObject3 != null) {
            v1Var.field_lqt_cell_is_show = jSONObjectOptJSONObject3.optInt("is_show_cell");
            v1Var.field_lqt_cell_icon = jSONObjectOptJSONObject3.optString("cell_icon");
            v1Var.field_lqt_cell_is_open_lqt = jSONObjectOptJSONObject3.optInt("is_open_lqt");
            v1Var.field_lqt_cell_lqt_open_url = jSONObjectOptJSONObject3.optString("lqt_open_url");
            v1Var.field_lqt_cell_lqt_title = jSONObjectOptJSONObject3.optString("lqt_title");
            v1Var.field_lqt_cell_lqt_wording = jSONObjectOptJSONObject3.optString("lqt_wording");
        }
        if (h(i16) || i16 == 3 || i16 == 4) {
            rg0.j1.i();
            rg0.j1.u().d().x(y2.USERINFO_WALLET_LQT_OPEN_FLAG_INT_SYNC, Integer.valueOf(v1Var.field_lqt_state));
            rg0.j1.i();
            rg0.j1.u().d().x(y2.USERINFO_WALLET_LQT_ENTRY_WORDING_STRING_SYNC, v1Var.field_lct_wording);
        }
        return v1Var;
    }

    public static ArrayList g(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && jSONArray.length() > 0) {
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                Bankcard bankcard = new Bankcard();
                bankcard.field_cardType |= 4;
                bankcard.field_bankName = jSONObject.getString("bank_name");
                bankcard.field_bankcardType = jSONObject.getString("bank_type");
                bankcard.field_bankcardTypeName = jSONObject.optString("bankacc_type_name");
                bankcard.C2 = jSONObject.getString("card_id");
                bankcard.field_bizUsername = jSONObject.getString("app_username");
                int i17 = jSONObject.getInt("card_status");
                bankcard.field_wxcreditState = i17;
                if (i17 != 2) {
                    bankcard.field_bankcardState = 9;
                } else {
                    bankcard.field_bankcardState = 0;
                }
                bankcard.field_desc = a3.f181960a.getString(R.string.l28, bankcard.field_bankName, bankcard.field_bankcardTail);
                k kVar = new k();
                bankcard.T2 = kVar;
                kVar.f345049a = jSONObject.getString("logo_url");
                bankcard.T2.f345050b = jSONObject.getString("background_logo_url");
                bankcard.T2.f345051c = jSONObject.getString("big_logo_url");
                arrayList.add(bankcard);
            }
        }
        return arrayList;
    }

    public static boolean h(int i16) {
        return i16 == 9 || i16 == 10 || i16 == 11 || i16 == 12 || i16 == 13 || i16 == 14 || i16 == 15 || i16 == 16 || i16 == 17 || i16 == 18 || i16 == 19 || i16 == 20 || i16 == 21 || i16 == 22 || i16 == 23;
    }

    public static List i(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("bankinfo_array");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        g gVar = new g();
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i16);
                        gVar.f345026a = jSONObject2.optString("bind_serial");
                        gVar.f345027b = jSONObject2.optString("polling_forbid_word");
                        arrayList.add(gVar);
                    }
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.WalletQueryBankcardParser", e16, "", new Object[0]);
            }
        }
        return arrayList;
    }

    public static nm4 j(JSONObject jSONObject) {
        if (jSONObject.has("guide_bar")) {
            try {
                nm4 nm4Var = new nm4();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("guide_bar");
                nm4Var.f405777d = jSONObjectOptJSONObject.optInt("guide_type");
                if (jSONObjectOptJSONObject.has("guide_data")) {
                    nm4Var.f405778e = new om4();
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("guide_data");
                    nm4Var.f405778e.f406677d = jSONObjectOptJSONObject2.optString("bind_serial");
                }
                nm4Var.f405779f = jSONObjectOptJSONObject.optInt("is_show_guide");
                nm4Var.f405780g = jSONObjectOptJSONObject.optString("guide_content");
                nm4Var.f405781h = jSONObjectOptJSONObject.optString("guide_content_color");
                nm4Var.f405782i = jSONObjectOptJSONObject.optString("guide_btn_text");
                nm4Var.f405783m = jSONObjectOptJSONObject.optString("guide_btn_text_color");
                nm4Var.f405784n = jSONObjectOptJSONObject.optString("guide_btn_bg_color");
                nm4Var.f405785o = jSONObjectOptJSONObject.optString("guide_logo");
                nm4Var.f405786p = jSONObjectOptJSONObject.optString("background_color");
                nm4Var.f405787q = jSONObjectOptJSONObject.optString("attach_info_left_wording");
                nm4Var.f405788r = jSONObjectOptJSONObject.optString("attach_info_right_wording");
                nm4Var.f405789s = jSONObjectOptJSONObject.optInt("btn_jump_mode");
                nm4Var.f405790t = jSONObjectOptJSONObject.optString("btn_jump_h5");
                nm4Var.f405791u = jSONObjectOptJSONObject.optString("btn_jump_tinyapp_username");
                nm4Var.f405792v = jSONObjectOptJSONObject.optString("btn_jump_tinyapp_path");
                nm4Var.f405793w = jSONObjectOptJSONObject.optString("dark_guide_btn_text_color");
                nm4Var.f405794x = jSONObjectOptJSONObject.optString("dark_guide_btn_bg_color");
                nm4Var.f405795y = jSONObjectOptJSONObject.optString("dark_background_color");
                return nm4Var;
            } catch (Exception e16) {
                m2.e("MicroMsg.WalletQueryBankcardParser", "parseOfflineGuideBar Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            }
        }
        return null;
    }

    public static void k(JSONObject jSONObject, int i16, boolean z16, boolean z17) {
        Bankcard bankcardC;
        m2.j("MicroMsg.WalletQueryBankcardParser", "parseQueryBankcard(): %s, %s", Integer.valueOf(i16), Boolean.valueOf(z16));
        try {
            long jOptLong = jSONObject.optLong("time_stamp");
            if (jOptLong > 0) {
                com.tencent.mm.wallet_core.model.f1.b("" + jOptLong);
            } else {
                m2.s("MicroMsg.WalletQueryBankcardParser", "no time_stamp at WalletQueryBankcardParser.", null);
            }
            v1 v1VarF = f(jSONObject.getJSONObject("user_info"), i16);
            if (z16) {
                v1VarF.field_switchConfig = jSONObject.getJSONObject("switch_info").getInt("switch_bit");
            } else {
                v1VarF.field_switchConfig = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ka().x0().field_switchConfig;
            }
            int iOptInt = jSONObject.optInt("paymenu_use_new");
            v1VarF.field_paymenu_use_new = iOptInt;
            m2.j("MicroMsg.WalletQueryBankcardParser", "parseQueryBankcard, paymenu_use_new: %s", Integer.valueOf(iOptInt));
            String strOptString = jSONObject.optString("support_bank_word");
            rg0.j1.i();
            r2 r2VarD = rg0.j1.u().d();
            y2 y2Var = y2.USERINFO_WALLET_SUPPORT_BANK_WORD_STRING;
            boolean z18 = x8.f182599a;
            if (strOptString == null) {
                strOptString = "";
            }
            r2VarD.x(y2Var, strOptString);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Array");
            m2.j("MicroMsg.WalletQueryBankcardParser", "getBankcards()\uff1a%s", jSONArrayOptJSONArray);
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int length = jSONArrayOptJSONArray.length();
                for (int i17 = 0; i17 < length; i17++) {
                    Bankcard bankcardC2 = i.a().c(jSONArrayOptJSONArray.getJSONObject(i17));
                    if (bankcardC2 != null) {
                        i.f(bankcardC2);
                        arrayList.add(bankcardC2);
                    }
                }
            }
            ArrayList arrayListG = g(jSONObject.optJSONArray("virtual_card_array"));
            Bankcard bankcardA = a(jSONObject.optJSONObject("balance_info"), i16);
            if (bankcardA != null && i16 == 10) {
                m2.j("MicroMsg.WalletQueryBankcardParser", "carson: entry_url: %s\u3001entry_word\uff1a%s", bankcardA.L2, bankcardA.M2);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bill_entry");
                if (jSONObjectOptJSONObject != null) {
                    bankcardA.L2 = jSONObjectOptJSONObject.optString("entry_url");
                    bankcardA.M2 = jSONObjectOptJSONObject.optString("entry_word");
                }
            }
            int iOptInt2 = jSONObject.optInt("query_cache_time");
            m2.j("MicroMsg.WalletQueryBankcardParser", "hy: cache time: %d", Integer.valueOf(iOptInt2));
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("complex_switch_info");
            if (jSONObjectOptJSONObject2 != null) {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("bind_newcard_switch");
                jSONObjectOptJSONObject3.optInt("forbid_bind_card");
                jSONObjectOptJSONObject3.optString("forbid_word");
            }
            n.a().c(jSONObjectOptJSONObject2);
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("history_card_array");
            if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                m2.e("MicroMsg.WalletQueryBankcardParser", "getHistroyBankcard() json == null or json.length() == 0", null);
                bankcardC = null;
            } else {
                bankcardC = i.a().c(jSONArrayOptJSONArray2.getJSONObject(0));
                int i18 = bankcardC.field_cardType;
                ht4.e0 e0Var = Bankcard.f169543t3;
                bankcardC.field_cardType = i18 | 16;
            }
            m(jSONObject);
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("bank_priority");
            if (jSONObjectOptJSONObject4 != null) {
                v1VarF.field_bank_priority = jSONObjectOptJSONObject4.toString();
            }
            List listI = i(jSONObjectOptJSONObject4);
            v1VarF.field_unipay_order_state = jSONObject.optInt("unipayorderstate", 0);
            l(jSONObject, v1VarF, z16);
            if (z17) {
                ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().F(j(jSONObject));
            }
            jSONObject.optString("query_order_time");
            k0 k0VarD = d(jSONObject.optJSONObject("loan_entry_info"));
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("fetch_info");
            f fVarC = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().f345173k;
            if (jSONObjectOptJSONObject5 != null) {
                fVarC = c(jSONObjectOptJSONObject5, true);
            } else {
                m2.e("MicroMsg.WalletQueryBankcardParser", "parseQueryBankcard() fetch_info is null", null);
            }
            Bankcard bankcardE = e(jSONObject.optJSONObject("lqt_info"));
            if (i16 == 4) {
                x1 x1VarMa = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma();
                jSONObject.optInt("is_use_dynamic_free_fee");
                x1VarMa.getClass();
                x1 x1VarMa2 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma();
                jSONObject.optInt("dynamic_free_fee_hold_time");
                x1VarMa2.getClass();
            }
            ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().C(v1VarF, arrayList, arrayListG, bankcardA, bankcardC, k0VarD, fVarC, bankcardE, iOptInt2, i16, listI);
        } catch (Exception e16) {
            m2.e("MicroMsg.WalletQueryBankcardParser", "parseQueryBankcard Exception :" + e16.getMessage(), null);
            m2.n("MicroMsg.WalletQueryBankcardParser", e16, "", new Object[0]);
        }
    }

    public static void l(JSONObject jSONObject, v1 v1Var, boolean z16) {
        if (!z16) {
            v1Var.field_wallet_balance = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ka().x0().field_wallet_balance;
            v1Var.field_wallet_entrance_balance_switch_state = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ka().x0().field_wallet_entrance_balance_switch_state;
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("wallet_info");
        if (jSONObjectOptJSONObject != null) {
            v1Var.field_wallet_balance = jSONObjectOptJSONObject.optLong("wallet_balance", -1L);
            v1Var.field_wallet_entrance_balance_switch_state = jSONObjectOptJSONObject.optInt("wallet_entrance_balance_switch_state", -1);
            ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(y2.USERINFO_NEW_BALANCE_LONG_SYNC, Long.valueOf(v1Var.field_wallet_balance));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m(org.json.JSONObject r4) {
        /*
            java.lang.String r0 = "balance_notice"
            org.json.JSONArray r0 = r4.optJSONArray(r0)
            java.lang.String r1 = "fetch_notice"
            org.json.JSONArray r4 = r4.optJSONArray(r1)
            java.lang.String r1 = ""
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.toString()
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.f182599a
            if (r0 != 0) goto L19
        L18:
            r0 = r1
        L19:
            if (r4 == 0) goto L25
            java.lang.String r4 = r4.toString()
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.f182599a
            if (r4 != 0) goto L24
            goto L25
        L24:
            r1 = r4
        L25:
            java.lang.String r4 = "hy: balance notice: %s, fetchNotice: %s"
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r1}
            java.lang.String r3 = "MicroMsg.WalletQueryBankcardParser"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            rg0.j1.i()
            rg0.b0 r4 = rg0.j1.u()
            com.tencent.mm.storage.r2 r4 = r4.d()
            com.tencent.mm.storage.y2 r2 = com.tencent.mm.storage.y2.USERINFO_WALLET_BALANCE_NOTICE_STRING
            r4.x(r2, r0)
            rg0.j1.i()
            rg0.b0 r4 = rg0.j1.u()
            com.tencent.mm.storage.r2 r4 = r4.d()
            com.tencent.mm.storage.y2 r0 = com.tencent.mm.storage.y2.USERINFO_WALLET_FETCH_NOTICE_STRING
            r4.x(r0, r1)
            rg0.j1.i()
            rg0.b0 r4 = rg0.j1.u()
            com.tencent.mm.storage.r2 r4 = r4.d()
            r0 = 1
            r4.i(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rf4.r1.m(org.json.JSONObject):void");
    }
}
