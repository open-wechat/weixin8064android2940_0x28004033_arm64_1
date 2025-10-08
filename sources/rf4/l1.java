package rf4;

import android.text.TextUtils;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pb0.a3;

/* loaded from: classes10.dex */
public abstract class l1 {
    public static ArrayList a(boolean z16) {
        m2.j("MicroMsg.WalletPayOrderMgr", "sort bankcard isPos: %s", Boolean.valueOf(z16));
        ArrayList arrayListC = z16 ? ((a3) bv4.n0.c(a3.class)).Ma().c(true) : ((a3) bv4.n0.c(a3.class)).Ma().a(true);
        x1 x1VarMa = ((a3) bv4.n0.c(a3.class)).Ma();
        List list = x1VarMa.f345174l;
        List<g> list2 = (list == null || list.size() <= 0) ? null : x1VarMa.f345174l;
        if (list2 == null) {
            m2.s("MicroMsg.WalletPayOrderMgr", "empty bankinfo list", null);
            return arrayListC;
        }
        ArrayList arrayList = new ArrayList();
        for (g gVar : list2) {
            Iterator it = arrayListC.iterator();
            while (true) {
                if (it.hasNext()) {
                    Bankcard bankcard = (Bankcard) it.next();
                    if (bankcard.field_bindSerial.equals(gVar.f345026a)) {
                        arrayListC.remove(bankcard);
                        arrayList.add(bankcard);
                        break;
                    }
                }
            }
        }
        if (!arrayListC.isEmpty()) {
            m2.s("MicroMsg.WalletPayOrderMgr", "has unsort bankcard", null);
            arrayList.addAll(arrayListC);
        }
        return arrayList;
    }

    public static boolean b(Bankcard bankcard) {
        if (bankcard == null) {
            m2.j("MicroMsg.WalletPayOrderMgr", "canSetAsOfflinePayDefaultCard bankcard is null", null);
            return false;
        }
        int i16 = bankcard.field_defaultCardState;
        if (!bankcard.I0()) {
            return i16 != 1;
        }
        m2.j("MicroMsg.WalletPayOrderMgr", "canSetAsOfflinePayDefaultCard bankcard is fqf", null);
        return i16 == 2;
    }

    public static Bankcard c(boolean z16) {
        ((a3) bv4.n0.c(a3.class)).Ma().getClass();
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().l(196633, null);
        m2.j("MicroMsg.WalletPayOrderMgr", " defaultLocalOfflineBankcard\uff1a%s\uff0cneedJudgeDefaultCardState\uff1a%s", str, Boolean.valueOf(z16));
        ArrayList arrayListB = ((a3) bv4.n0.c(a3.class)).Ma().b(true);
        if (arrayListB == null) {
            arrayListB = ((a3) bv4.n0.c(a3.class)).Ma().a(true);
        }
        m2.j("MicroMsg.WalletPayOrderMgr", "way1\uff1agetLastBankcard", null);
        for (int i16 = 0; !TextUtils.isEmpty(str) && i16 < arrayListB.size(); i16++) {
            Bankcard bankcard = (Bankcard) arrayListB.get(i16);
            if (bankcard != null) {
                m2.j("MicroMsg.WalletPayOrderMgr", "compared bankcard: %s status\uff1a%s", bankcard.field_bindSerial, Integer.valueOf(bankcard.field_defaultCardState));
            }
            if (bankcard != null && str.equals(bankcard.field_bindSerial)) {
                m2.j("MicroMsg.WalletPayOrderMgr", "find bindSerial:%s\uff0cmicropay: %s, forbidword: %s\uff0cdefaultCardState\uff1a%s", bankcard.field_bindSerial, Boolean.valueOf(bankcard.field_support_micropay), bankcard.field_forbidWord, Integer.valueOf(bankcard.field_defaultCardState));
                boolean zB = b(bankcard);
                if (!bankcard.field_support_micropay) {
                    continue;
                } else {
                    if (!z16) {
                        m2.j("MicroMsg.WalletPayOrderMgr", " final get LastBankcard", null);
                        return bankcard;
                    }
                    if (zB) {
                        m2.j("MicroMsg.WalletPayOrderMgr", " final get LastBankcard\uff08needJudgeDefaultCardState\uff09", null);
                        return bankcard;
                    }
                }
            }
        }
        m2.j("MicroMsg.WalletPayOrderMgr", "clear default bindserial", null);
        ((a3) bv4.n0.c(a3.class)).Ma().E("");
        m2.j("MicroMsg.WalletPayOrderMgr", "way2\uff1amainBankcard", null);
        ((a3) bv4.n0.c(a3.class)).Ma().getClass();
        Bankcard bankcardK = ((a3) bv4.n0.c(a3.class)).Ma().k(null, null, true, true);
        if (bankcardK == null) {
            m2.e("MicroMsg.WalletUserInfoManger", "defaultBankcards == null", null);
        }
        if (bankcardK != null && x8.K0(bankcardK.field_forbidWord)) {
            m2.j("MicroMsg.WalletPayOrderMgr", "mainBankcard bindSerial\uff1a%s, type\uff1a%s\uff0cdefaultCardState\uff1a%s", bankcardK.field_bindSerial, bankcardK.field_bankcardType, Integer.valueOf(bankcardK.field_defaultCardState));
            boolean zB2 = b(bankcardK);
            if (!z16) {
                m2.j("MicroMsg.WalletPayOrderMgr", "final get mainBankcard", null);
                return bankcardK;
            }
            if (zB2) {
                m2.j("MicroMsg.WalletPayOrderMgr", " final get mainBankcard\uff08needJudgeDefaultCardState\uff09", null);
                return bankcardK;
            }
        }
        m2.j("MicroMsg.WalletPayOrderMgr", "way3\uff1aget balance", null);
        Bankcard bankcard2 = ((a3) bv4.n0.c(a3.class)).Ma().f345170h;
        if (bankcard2 != null && bankcard2.field_support_micropay) {
            m2.j("MicroMsg.WalletPayOrderMgr", "get balance\uff1a%s\uff0ctype\uff1a%s\uff0cdefaultCardState\uff1a%s", bankcard2.field_bindSerial, bankcard2.field_bankcardType, Integer.valueOf(bankcard2.field_defaultCardState));
            boolean zB3 = b(bankcard2);
            if (!z16) {
                m2.j("MicroMsg.WalletPayOrderMgr", " final get balance", null);
                return bankcard2;
            }
            if (zB3) {
                m2.j("MicroMsg.WalletPayOrderMgr", " final get balance\uff08needJudgeDefaultCardState\uff09", null);
                return bankcard2;
            }
        }
        m2.j("MicroMsg.WalletPayOrderMgr", "way4\uff1aget first card", null);
        for (int i17 = 0; i17 < arrayListB.size(); i17++) {
            Bankcard bankcard3 = (Bankcard) arrayListB.get(i17);
            if (bankcard3 != null && bankcard3.field_support_micropay && !bankcard3.E0()) {
                m2.j("MicroMsg.WalletPayOrderMgr", "get first card:%s\uff0ctype\uff1a%s\uff0cdefaultCardState\uff1a%s", bankcard3.field_bindSerial, bankcard3.field_bankcardType, Integer.valueOf(bankcard3.field_defaultCardState));
                boolean zB4 = b(bankcard3);
                if (!z16) {
                    m2.j("MicroMsg.WalletPayOrderMgr", " final get first card", null);
                    return bankcard3;
                }
                if (zB4) {
                    m2.j("MicroMsg.WalletPayOrderMgr", " final get first card\uff08needJudgeDefaultCardState\uff09", null);
                    return bankcard3;
                }
            }
        }
        m2.j("MicroMsg.WalletPayOrderMgr", "way5\uff1aget lqt ", null);
        Bankcard bankcard4 = ((a3) bv4.n0.c(a3.class)).Ma().f345175m;
        if (bankcard4 != null && bankcard4.field_support_micropay && x8.K0(bankcard4.field_forbidWord)) {
            m2.j("MicroMsg.WalletPayOrderMgr", " get lqt : %s\uff0ctype\uff1a%s\uff0cdefaultCardState\uff1a%s", Integer.valueOf(bankcard4.field_defaultCardState), bankcard4.field_bankcardType, Integer.valueOf(bankcard4.field_defaultCardState));
            boolean zB5 = b(bankcard4);
            if (!z16) {
                m2.j("MicroMsg.WalletPayOrderMgr", " final get lqt", null);
                return bankcard4;
            }
            if (zB5) {
                m2.j("MicroMsg.WalletPayOrderMgr", " final get lqt\uff08needJudgeDefaultCardState\uff09", null);
                return bankcard4;
            }
        }
        if (z16) {
            m2.j("MicroMsg.WalletPayOrderMgr", "final way", null);
            for (int i18 = 0; i18 < arrayListB.size(); i18++) {
                Bankcard bankcard5 = (Bankcard) arrayListB.get(i18);
                if (bankcard5 != null && bankcard5.field_support_micropay) {
                    m2.j("MicroMsg.WalletPayOrderMgr", "final get card\uff1a%s\uff0ctype\uff1a%s", bankcard5.field_bindSerial, bankcard5.field_bankcardType);
                    return bankcard5;
                }
            }
        }
        m2.j("MicroMsg.WalletPayOrderMgr", " do not get any card", null);
        return null;
    }
}
