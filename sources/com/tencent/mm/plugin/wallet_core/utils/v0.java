package com.tencent.mm.plugin.wallet_core.utils;

import android.database.Cursor;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.BankcardScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pb0.a3;

/* loaded from: classes10.dex */
public abstract class v0 {
    public static Bankcard a(BankcardScene bankcardScene) {
        Bankcard bankcard = new Bankcard(bankcardScene.F2, bankcardScene.G2, bankcardScene.H2, bankcardScene.I2, bankcardScene.J2, bankcardScene.K2, bankcardScene.L2, bankcardScene.M2, bankcardScene.N2, bankcardScene.O2, bankcardScene.P2, bankcardScene.Q2, bankcardScene.R2, bankcardScene.S2, bankcardScene.T2, bankcardScene.U2, bankcardScene.V2, bankcardScene.W2, bankcardScene.X2, bankcardScene.Y2, bankcardScene.Z2, bankcardScene.f169564a3, bankcardScene.f169565b3, bankcardScene.f169566c3, bankcardScene.f169567d3, bankcardScene.f169568e3, bankcardScene.f169569f3, bankcardScene.f169570g3, bankcardScene.f169571h3, bankcardScene.f169572i3, bankcardScene.f169573j3, bankcardScene.f169574k3, bankcardScene.f169575l3, bankcardScene.f169576m3, bankcardScene.f169577n3);
        bankcard.field_bindSerial = bankcardScene.field_bindSerial;
        bankcard.field_defaultCardState = bankcardScene.field_defaultCardState;
        bankcard.field_cardType = bankcardScene.field_cardType;
        bankcard.field_bankcardState = bankcardScene.field_bankcardState;
        bankcard.field_forbidWord = bankcardScene.field_forbidWord;
        bankcard.field_bankName = bankcardScene.field_bankName;
        bankcard.field_bankcardType = bankcardScene.field_bankcardType;
        bankcard.field_bankcardTypeName = bankcardScene.field_bankcardTypeName;
        bankcard.field_bankcardTag = bankcardScene.field_bankcardTag;
        bankcard.field_bankcardTail = bankcardScene.field_bankcardTail;
        bankcard.field_supportTag = bankcardScene.field_supportTag;
        bankcard.field_mobile = bankcardScene.field_mobile;
        bankcard.field_trueName = bankcardScene.field_trueName;
        bankcard.field_desc = bankcardScene.field_desc;
        bankcard.field_bankPhone = bankcardScene.field_bankPhone;
        bankcard.field_bizUsername = bankcardScene.field_bizUsername;
        bankcard.field_onceQuotaKind = bankcardScene.field_onceQuotaKind;
        bankcard.field_onceQuotaVirtual = bankcardScene.field_onceQuotaVirtual;
        bankcard.field_dayQuotaKind = bankcardScene.field_dayQuotaKind;
        bankcard.field_dayQuotaVirtual = bankcardScene.field_dayQuotaVirtual;
        bankcard.field_fetchArriveTime = bankcardScene.field_fetchArriveTime;
        bankcard.field_fetchArriveTimeWording = bankcardScene.field_fetchArriveTimeWording;
        bankcard.field_repay_url = bankcardScene.field_repay_url;
        bankcard.field_wxcreditState = bankcardScene.field_wxcreditState;
        bankcard.field_bankcardClientType = bankcardScene.field_bankcardClientType;
        bankcard.field_ext_msg = bankcardScene.field_ext_msg;
        bankcard.field_support_micropay = bankcardScene.field_support_micropay;
        bankcard.field_arrive_type = bankcardScene.field_arrive_type;
        bankcard.field_avail_save_wording = bankcardScene.field_avail_save_wording;
        bankcard.field_fetch_charge_rate = bankcardScene.field_fetch_charge_rate;
        bankcard.field_full_fetch_charge_fee = bankcardScene.field_full_fetch_charge_fee;
        bankcard.field_fetch_charge_info = bankcardScene.field_fetch_charge_info;
        bankcard.field_tips = bankcardScene.field_tips;
        bankcard.field_forbid_title = bankcardScene.field_forbid_title;
        bankcard.field_forbid_url = bankcardScene.field_forbid_url;
        bankcard.field_no_micro_word = bankcardScene.field_no_micro_word;
        bankcard.field_card_bottom_wording = bankcardScene.field_card_bottom_wording;
        bankcard.field_support_lqt_turn_in = bankcardScene.field_support_lqt_turn_in;
        bankcard.field_support_lqt_turn_out = bankcardScene.field_support_lqt_turn_out;
        bankcard.field_is_hightlight_pre_arrive_time_wording = bankcardScene.field_is_hightlight_pre_arrive_time_wording;
        bankcard.field_card_state_name = bankcardScene.field_card_state_name;
        bankcard.field_prompt_info_prompt_text = bankcardScene.field_prompt_info_prompt_text;
        bankcard.field_prompt_info_jump_text = bankcardScene.field_prompt_info_jump_text;
        bankcard.field_prompt_info_jump_url = bankcardScene.field_prompt_info_jump_url;
        return bankcard;
    }

    public static BankcardScene b(Bankcard bankcard) {
        BankcardScene bankcardScene = new BankcardScene(bankcard.B2, bankcard.C2, bankcard.D2, bankcard.E2, bankcard.F2, bankcard.G2, bankcard.H2, bankcard.I2, bankcard.J2, bankcard.K2, bankcard.L2, bankcard.M2, bankcard.N2, bankcard.O2, bankcard.P2, bankcard.Q2, bankcard.R2, bankcard.S2, bankcard.T2, bankcard.U2, bankcard.V2, bankcard.W2, bankcard.X2, bankcard.Y2, bankcard.Z2, bankcard.f169544a3, bankcard.f169545b3, bankcard.f169546c3, bankcard.f169547d3, bankcard.f169548e3, bankcard.f169549f3, bankcard.f169550g3, bankcard.f169551h3, bankcard.f169552i3, bankcard.f169553j3);
        bankcardScene.field_bindSerial = bankcard.field_bindSerial;
        bankcardScene.field_defaultCardState = bankcard.field_defaultCardState;
        bankcardScene.field_cardType = bankcard.field_cardType;
        bankcardScene.field_bankcardState = bankcard.field_bankcardState;
        bankcardScene.field_forbidWord = bankcard.field_forbidWord;
        bankcardScene.field_bankName = bankcard.field_bankName;
        bankcardScene.field_bankcardType = bankcard.field_bankcardType;
        bankcardScene.field_bankcardTypeName = bankcard.field_bankcardTypeName;
        bankcardScene.field_bankcardTag = bankcard.field_bankcardTag;
        bankcardScene.field_bankcardTail = bankcard.field_bankcardTail;
        bankcardScene.field_supportTag = bankcard.field_supportTag;
        bankcardScene.field_mobile = bankcard.field_mobile;
        bankcardScene.field_trueName = bankcard.field_trueName;
        bankcardScene.field_desc = bankcard.field_desc;
        bankcardScene.field_bankPhone = bankcard.field_bankPhone;
        bankcardScene.field_bizUsername = bankcard.field_bizUsername;
        bankcardScene.field_onceQuotaKind = bankcard.field_onceQuotaKind;
        bankcardScene.field_onceQuotaVirtual = bankcard.field_onceQuotaVirtual;
        bankcardScene.field_dayQuotaKind = bankcard.field_dayQuotaKind;
        bankcardScene.field_dayQuotaVirtual = bankcard.field_dayQuotaVirtual;
        bankcardScene.field_fetchArriveTime = bankcard.field_fetchArriveTime;
        bankcardScene.field_fetchArriveTimeWording = bankcard.field_fetchArriveTimeWording;
        bankcardScene.field_repay_url = bankcard.field_repay_url;
        bankcardScene.field_wxcreditState = bankcard.field_wxcreditState;
        bankcardScene.field_bankcardClientType = bankcard.field_bankcardClientType;
        bankcardScene.field_ext_msg = bankcard.field_ext_msg;
        bankcardScene.field_support_micropay = bankcard.field_support_micropay;
        bankcardScene.field_arrive_type = bankcard.field_arrive_type;
        bankcardScene.field_avail_save_wording = bankcard.field_avail_save_wording;
        bankcardScene.field_fetch_charge_rate = bankcard.field_fetch_charge_rate;
        bankcardScene.field_full_fetch_charge_fee = bankcard.field_full_fetch_charge_fee;
        bankcardScene.field_fetch_charge_info = bankcard.field_fetch_charge_info;
        bankcardScene.field_tips = bankcard.field_tips;
        bankcardScene.field_forbid_title = bankcard.field_forbid_title;
        bankcardScene.field_forbid_url = bankcard.field_forbid_url;
        bankcardScene.field_no_micro_word = bankcard.field_no_micro_word;
        bankcardScene.field_card_bottom_wording = bankcard.field_card_bottom_wording;
        bankcardScene.field_support_lqt_turn_in = bankcard.field_support_lqt_turn_in;
        bankcardScene.field_support_lqt_turn_out = bankcard.field_support_lqt_turn_out;
        bankcardScene.field_is_hightlight_pre_arrive_time_wording = bankcard.field_is_hightlight_pre_arrive_time_wording;
        bankcardScene.field_card_state_name = bankcard.field_card_state_name;
        bankcardScene.field_prompt_info_prompt_text = bankcard.field_prompt_info_prompt_text;
        bankcardScene.field_prompt_info_jump_text = bankcard.field_prompt_info_jump_text;
        bankcardScene.field_prompt_info_jump_url = bankcard.field_prompt_info_jump_url;
        return bankcardScene;
    }

    public static ArrayList c(int i16) {
        ArrayList arrayList;
        uf4.c cVarMa = ((a3) bv4.n0.c(a3.class)).ma();
        cVarMa.getClass();
        StringBuilder sb6 = new StringBuilder("select * from WalletBankcardScene where (cardType <= 7 OR cardType & 256 != 0 OR cardType & 128 != 0) and scene=");
        ht4.e0 e0Var = BankcardScene.f169563o3;
        sb6.append(i16);
        Cursor cursorA = cVarMa.f372637d.a(sb6.toString(), null, 2);
        if (cursorA == null) {
            arrayList = null;
        } else {
            if (cursorA.moveToFirst()) {
                arrayList = new ArrayList();
                do {
                    BankcardScene bankcardScene = new BankcardScene();
                    bankcardScene.convertFrom(cursorA);
                    arrayList.add(bankcardScene);
                } while (cursorA.moveToNext());
            } else {
                arrayList = null;
            }
            cursorA.close();
        }
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(a((BankcardScene) it.next()));
        }
        return arrayList2;
    }

    public static boolean d(Bankcard bankcard, int i16) {
        if (bankcard == null) {
            return false;
        }
        if (i16 != 8 && i16 != 12 && i16 != 26) {
            return ((a3) bv4.n0.c(a3.class)).sa().insert(bankcard);
        }
        BankcardScene bankcardSceneB = b(bankcard);
        bankcardSceneB.field_scene = i16;
        return ((a3) bv4.n0.c(a3.class)).ma().insert(bankcardSceneB);
    }

    public static boolean e(List list, int i16) {
        if (list == null) {
            return false;
        }
        if (i16 != 8 && i16 != 12 && i16 != 26) {
            ((a3) bv4.n0.c(a3.class)).sa().O0(list);
            return true;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BankcardScene bankcardSceneB = b((Bankcard) it.next());
            bankcardSceneB.field_scene = i16;
            arrayList.add(bankcardSceneB);
        }
        ((a3) bv4.n0.c(a3.class)).ma().G0(arrayList);
        return true;
    }
}
