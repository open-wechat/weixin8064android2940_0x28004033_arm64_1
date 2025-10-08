package ne4;

import bv4.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.Map;
import r53.b4;
import rg0.j1;

/* loaded from: classes9.dex */
public class a implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, p0 p0Var) {
        if ("paymsg".equals(str) && String.valueOf(30).equals(map.get(".sysmsg.paymsg.PayMsgType"))) {
            int iO = x8.O((String) map.get(".sysmsg.paymsg.WalletRedDot"), 0);
            int iO2 = x8.O((String) map.get(".sysmsg.paymsg.BankCardRedDot"), 0);
            String str2 = (String) map.get(".sysmsg.paymsg.NewTagBankSerial");
            String str3 = (String) map.get(".sysmsg.paymsg.WalletRedDotWording");
            m2.j("BankCardRedDotReceiver", "moreTabWallet: %s, walletBankCard: %s, bankSerial: %s", Integer.valueOf(iO), Integer.valueOf(iO2), str2);
            if (iO == 1) {
                ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                ke0.a.g().q(y2.NEW_BANDAGE_DATASOURCE_WALLET_MORE_TAB_STRING_SYNC, true);
            } else {
                ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                ke0.a.g().q(y2.NEW_BANDAGE_DATASOURCE_WALLET_MORE_TAB_STRING_SYNC, false);
            }
            if (iO2 == 1) {
                ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                ke0.a.g().q(y2.NEW_BANDAGE_DATASOURCE_WALLET_BANKCARD_STRING_SYNC, true);
            } else {
                ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                ke0.a.g().q(y2.NEW_BANDAGE_DATASOURCE_WALLET_BANKCARD_STRING_SYNC, false);
            }
            if (!x8.K0(str3)) {
                j1.i();
                j1.u().d().x(y2.USERINFO_WALLET_MORE_TAB_REDDOT_WORDING_STRING_SYNC, str3);
            }
            if (x8.K0(str2)) {
                return;
            }
            j1.i();
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_WALLET_BANKCARD_SERIAL_STRING_SYNC;
            String str4 = (String) r2VarD.m(y2Var, "");
            if (!x8.K0(str4)) {
                str2 = str4 + "," + str2;
            }
            j1.i();
            j1.u().d().x(y2Var, str2);
        }
    }
}
