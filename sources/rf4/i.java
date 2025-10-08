package rf4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.math.RoundingMode;
import java.net.URLDecoder;
import org.json.JSONObject;
import wq4.d25;
import wq4.ys;

/* loaded from: classes10.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public static i f345041a;

    public static i a() {
        if (f345041a == null) {
            f345041a = new i();
        }
        return f345041a;
    }

    public static Bankcard b(ys ysVar) {
        m2.j("MicroMsg.BankcardParser", "parseFromBindQueryRecord %s", ysVar);
        Bankcard bankcard = new Bankcard();
        try {
            bankcard.field_bankName = ysVar.f415449f;
            bankcard.field_bankcardTypeName = ysVar.P;
            bankcard.field_bankcardType = ysVar.f415451h;
            bankcard.field_bindSerial = ysVar.f415456o;
            boolean z16 = true;
            if (2 == x8.O(ysVar.f415452i, 2)) {
                bankcard.field_cardType |= 2;
            }
            if (!"NORMAL".equals(ysVar.D)) {
                bankcard.field_cardType |= 4;
            }
            if (!x8.K0(ysVar.f415470v)) {
                bankcard.field_mobile = URLDecoder.decode(ysVar.f415470v.replaceAll("x", "%"), ProtocolPackage.ServerEncoding);
            }
            bankcard.field_onceQuotaKind = com.tencent.mm.wallet_core.ui.r1.j(ysVar.f415477y, "100", 2, RoundingMode.HALF_UP);
            bankcard.field_onceQuotaVirtual = com.tencent.mm.wallet_core.ui.r1.j(ysVar.f415472w, "100", 2, RoundingMode.HALF_UP);
            bankcard.field_dayQuotaKind = com.tencent.mm.wallet_core.ui.r1.j(ysVar.f415466t, "100", 2, RoundingMode.HALF_UP);
            bankcard.field_dayQuotaVirtual = com.tencent.mm.wallet_core.ui.r1.j(ysVar.f415462r, "100", 2, RoundingMode.HALF_UP);
            bankcard.field_bankcardTail = ysVar.f415457p;
            String str = ysVar.B;
            bankcard.field_forbidWord = str;
            bankcard.field_repay_url = ysVar.F;
            bankcard.field_wxcreditState = 2;
            if (!x8.K0(str)) {
                bankcard.field_bankcardState = 8;
            } else if (1 == x8.O(ysVar.f415468u, 0)) {
                bankcard.field_bankcardState = 1;
            } else if (x8.O(ysVar.f415448e, 1) == 0) {
                bankcard.field_bankcardState = 2;
            } else {
                bankcard.field_bankcardState = 0;
            }
            bankcard.field_bankPhone = ysVar.f415450g;
            bankcard.field_fetchArriveTime = x8.U(ysVar.f415446J, 0L) * 1000;
            bankcard.field_fetchArriveTimeWording = ysVar.X;
            int iO = x8.O(ysVar.f415480z, 1);
            bankcard.field_bankcardTag = iO;
            if (iO == 2) {
                bankcard.field_cardType |= 1;
            }
            if (ysVar.G != 1) {
                z16 = false;
            }
            bankcard.field_support_micropay = z16;
            m2.j("MicroMsg.BankcardParser", "getBalance() support_micropay:" + ysVar.G, null);
            bankcard.field_arrive_type = ysVar.R;
            bankcard.field_avail_save_wording = ysVar.T;
            int i16 = ysVar.Y;
            m2.j("MicroMsg.BankcardParser", "fetch_charge_rate:" + i16, null);
            bankcard.field_fetch_charge_rate = ((double) i16) / 10000.0d;
            m2.j("MicroMsg.BankcardParser", "field_fetch_charge_rate:" + bankcard.field_fetch_charge_rate, null);
            int i17 = ysVar.Z;
            m2.j("MicroMsg.BankcardParser", "full_fetch_charge_fee:" + bankcard.field_full_fetch_charge_fee, null);
            bankcard.field_full_fetch_charge_fee = ((double) i17) / 100.0d;
            bankcard.field_fetch_charge_info = ysVar.f415458p0;
            bankcard.field_tips = ysVar.f415475x0;
            bankcard.field_forbid_title = ysVar.f415453l1;
            bankcard.field_forbid_url = ysVar.f415459p1;
            bankcard.field_no_micro_word = ysVar.S;
            bankcard.field_card_bottom_wording = ysVar.f415469u1;
            bankcard.field_support_lqt_turn_in = ysVar.f415476x1;
            bankcard.field_support_lqt_turn_out = ysVar.f415479y1;
            bankcard.field_is_hightlight_pre_arrive_time_wording = ysVar.f415473w1;
            d25 d25Var = ysVar.C1;
            if (d25Var != null) {
                bankcard.field_prompt_info_prompt_text = d25Var.f396984d;
                bankcard.field_prompt_info_jump_text = d25Var.f396985e;
                bankcard.field_prompt_info_jump_url = d25Var.f396986f;
            }
            f(bankcard);
            return bankcard;
        } catch (Exception e16) {
            m2.n("MicroMsg.BankcardParser", e16, "parseFromBindQueryRecord() error:" + e16.getMessage(), new Object[0]);
            return null;
        }
    }

    public static void d(Bankcard bankcard, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("minimch_info");
        if (jSONObjectOptJSONObject != null) {
            bankcard.field_minimch_key = jSONObjectOptJSONObject.optString("minimch_key");
            bankcard.field_minimch_avail_balance = jSONObjectOptJSONObject.optLong("minimch_avail_balance");
            bankcard.field_minimch_user_state = jSONObjectOptJSONObject.optInt("minimch_user_state");
            bankcard.field_minimch_system_state = jSONObjectOptJSONObject.optInt("minimch_system_state");
            bankcard.field_minimch_ext_msg = jSONObjectOptJSONObject.optString("minimch_ext_msg");
        }
    }

    public static void e(Bankcard bankcard, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("yht_info");
        if (jSONObjectOptJSONObject != null) {
            bankcard.field_yht_related_bank = jSONObjectOptJSONObject.optString("yht_related_bank");
            bankcard.field_yht_avail_balance = jSONObjectOptJSONObject.optLong("yht_avail_balance");
            bankcard.field_yht_system_state = jSONObjectOptJSONObject.optInt("yht_system_state");
            bankcard.field_yht_user_state = jSONObjectOptJSONObject.optInt("yht_user_state");
            bankcard.field_yht_ext_msg = jSONObjectOptJSONObject.optString("yht_ext_msg");
        }
    }

    public static void f(Bankcard bankcard) {
        if (bankcard == null) {
            return;
        }
        if (bankcard.E0()) {
            bankcard.field_desc = bankcard.field_bankName;
            return;
        }
        if (bankcard.J0()) {
            bankcard.field_desc = a3.f181960a.getString(R.string.kme, bankcard.f169544a3, com.tencent.mm.wallet_core.ui.r1.h(bankcard.X2, 8));
            return;
        }
        if (bankcard.F0()) {
            bankcard.field_desc = a3.f181960a.getString(R.string.kkj, bankcard.field_bankName, bankcard.field_bankcardTail);
            return;
        }
        if (bankcard.L0()) {
            bankcard.field_desc = a3.f181960a.getString(R.string.l28, bankcard.field_bankName, bankcard.field_bankcardTail);
            return;
        }
        if (bankcard.I0()) {
            bankcard.field_desc = bankcard.f169550g3;
            return;
        }
        if (bankcard.field_bankcardType.equals("YHT")) {
            bankcard.field_desc = String.format("%s(%s)", bankcard.field_bankName, bankcard.field_yht_ext_msg);
        } else if (bankcard.field_bankcardType.equals("MINIMCH")) {
            bankcard.field_desc = String.format("%s(%s)", bankcard.field_bankName, bankcard.field_minimch_ext_msg);
        } else {
            bankcard.field_desc = a3.f181960a.getString(R.string.kl9, bankcard.field_bankName, bankcard.field_bankcardTail);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.wallet_core.model.Bankcard c(org.json.JSONObject r19) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rf4.i.c(org.json.JSONObject):com.tencent.mm.plugin.wallet_core.model.Bankcard");
    }
}
