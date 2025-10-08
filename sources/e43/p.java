package e43;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes9.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f218494d;

    public p(q qVar, String str) {
        this.f218494d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        Map mapC;
        Map map;
        Iterator it;
        String str;
        String str2;
        String str3;
        String str4;
        Map map2;
        Iterator it5;
        String str5;
        String str6;
        sf4.f.b().getClass();
        String str7 = this.f218494d;
        if (x8.K0(str7) || (mapC = da.c(str7, "sysmsg", null)) == null) {
            return;
        }
        int iO = x8.O((String) mapC.get(".sysmsg.paymsg.PayMsgType"), -1);
        if (iO == 31) {
            String str8 = (String) mapC.get(".sysmsg.paymsg.WalletRedDotWording");
            int iO2 = x8.O((String) mapC.get(".sysmsg.paymsg.WalletRedDot"), -1);
            int iO3 = x8.O((String) mapC.get(".sysmsg.paymsg.BalanceRedDot"), -1);
            int iO4 = x8.O((String) mapC.get(".sysmsg.paymsg.LQTRedDot"), -1);
            m2.j("MicroMsg.MallNewsManager", "walletEntryWording: %s, balanceRedDot: %s, lqtRedDot: %s", str8, Integer.valueOf(iO3), Integer.valueOf(iO4));
            j1.i();
            j1.u().d().x(y2.USERINFO_LQT_WALLET_RED_DOT_WORDING_STRING, str8);
            j1.i();
            j1.u().d().x(y2.USERINFO_LQT_WALLET_RED_DOT_INT, Integer.valueOf(iO2));
            j1.i();
            j1.u().d().x(y2.USERINFO_LQT_BALANCE_RED_DOT_INT, Integer.valueOf(iO3));
            j1.i();
            j1.u().d().x(y2.USERINFO_LQT_LINK_RED_DOT_INT, Integer.valueOf(iO4));
            sf4.f.a();
            return;
        }
        String str9 = "%s_expiretime";
        String str10 = "put redDotConfig json failed: %s";
        String str11 = ".$expire_time";
        String str12 = ".$wording";
        String str13 = ".sysmsg.paymsg.reddot.item";
        if (iO == 34) {
            Set setKeySet = mapC.keySet();
            m2.j("MicroMsg.MallNewsManager", "receive menu ui reddot msg: %s, keys: %s", str7, setKeySet.toString());
            if (setKeySet.size() > 0) {
                JSONObject jSONObject = new JSONObject();
                Iterator it6 = setKeySet.iterator();
                while (it6.hasNext()) {
                    String str14 = (String) it6.next();
                    if (str14.startsWith(".sysmsg.paymsg.reddot.item")) {
                        String str15 = (String) mapC.get(str14);
                        String strConcat = str14.concat(str12);
                        String strConcat2 = str14.concat(str11);
                        String str16 = (String) mapC.get(strConcat);
                        str5 = str11;
                        str6 = str12;
                        map2 = mapC;
                        it5 = it6;
                        long jU = x8.U((String) mapC.get(strConcat2), 0L) * 1000;
                        if (!x8.K0(str15)) {
                            m2.j("MicroMsg.MallNewsManager", "mall menu ui, %s has reddot, wording: %s, expireTime: %s", str15, str16, Long.valueOf(jU));
                            if ("mainentry_me".equals(str15)) {
                                j1.i();
                                j1.u().d().x(y2.USERINFO_WALLET_MY_ENTRY_TAB_REDDOT_BOOLEAN_SYNC, Boolean.TRUE);
                                if (jU > 0) {
                                    j1.i();
                                    j1.u().d().x(y2.USERINFO_WALLET_MY_ENTRY_TAB_REDDOT_EXPIRETIME_LONG_SYNC, Long.valueOf(jU));
                                }
                            } else if ("entry_wxpay_wallet".equals(str15)) {
                                j1.i();
                                j1.u().d().x(y2.USERINFO_WALLET_MY_ENTRY_REDDOT_BOOLEAN_SYNC, Boolean.TRUE);
                                if (x8.K0(str16)) {
                                    j1.i();
                                    j1.u().d().x(y2.USERINFO_WALLET_ENTRY_WORDING_STRING_SYNC, "");
                                } else {
                                    j1.i();
                                    j1.u().d().x(y2.USERINFO_WALLET_ENTRY_WORDING_STRING_SYNC, str16);
                                }
                                if (jU > 0) {
                                    j1.i();
                                    j1.u().d().x(y2.USERINFO_WALLET_MY_ENTRY_REDDOT_EXPIRETIME_LONG_SYNC, Long.valueOf(jU));
                                }
                            } else if ("entry_wxpay_paycenter".equals(str15)) {
                                j1.i();
                                j1.u().d().x(y2.USERINFO_WALLET_MALL_MENU_UI_REDDOT_CONFIG_BOOLEAN_SYNC, Boolean.TRUE);
                                if (jU > 0) {
                                    j1.i();
                                    j1.u().d().x(y2.USERINFO_WALLET_MALL_MENU_UI_REDDOT_CONFIG_EXPIRETIME_LONG_SYNC, Long.valueOf(jU));
                                }
                            } else {
                                try {
                                    jSONObject.put(str15, 1);
                                    if (jU > 0) {
                                        jSONObject.put(String.format("%s_expiretime", str15), jU);
                                    }
                                } catch (Exception e16) {
                                    m2.n("MicroMsg.MallNewsManager", e16, "put redDotConfig json failed: %s", e16.getMessage());
                                }
                            }
                        }
                    } else {
                        map2 = mapC;
                        it5 = it6;
                        str5 = str11;
                        str6 = str12;
                    }
                    it6 = it5;
                    str11 = str5;
                    str12 = str6;
                    mapC = map2;
                }
                m2.j("MicroMsg.MallNewsManager", "redDotConfig: %s", jSONObject.toString());
                if (jSONObject.length() > 0) {
                    j1.i();
                    j1.u().d().x(y2.USERINFO_WALLET_MENU_UI_REDDOT_CONFIG_STRING_SYNC, jSONObject.toString());
                    j1.i();
                    j1.u().d().x(y2.USERINFO_WALLET_MALL_MENU_UI_REDDOT_CONFIG_BOOLEAN_SYNC, Boolean.TRUE);
                    return;
                }
                return;
            }
            return;
        }
        String str17 = ".$expire_time";
        if (iO == 36) {
            String str18 = (String) mapC.get(".sysmsg.paymsg.WalletRedDotWording");
            int iO5 = x8.O((String) mapC.get(".sysmsg.paymsg.WalletRedDot"), -1);
            int iO6 = x8.O((String) mapC.get(".sysmsg.paymsg.LQBRedDot"), -1);
            m2.j("MicroMsg.MallNewsManager", "walletEntryWording: %s, walletRedDot: %s, lqbRedDot: %s", str18, Integer.valueOf(iO5), Integer.valueOf(iO6));
            j1.i();
            j1.u().d().x(y2.USERINFO_LQT_WALLET_RED_DOT_WORDING_STRING, str18);
            j1.i();
            j1.u().d().x(y2.USERINFO_LQT_WALLET_RED_DOT_INT, Integer.valueOf(iO5));
            j1.i();
            j1.u().d().x(y2.USERINFO_LQB_MALL_ENTRY_RED_DOT_INT, Integer.valueOf(iO6));
            sf4.f.a();
            return;
        }
        Map map3 = mapC;
        if (iO == 38) {
            Set setKeySet2 = map3.keySet();
            m2.j("MicroMsg.MallNewsManager", "receive menu ui reddot msg: %s, keys: %s", str7, setKeySet2.toString());
            if (setKeySet2.size() > 0) {
                int iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, -1)).intValue();
                m2.j("MicroMsg.MallNewsManager", "offline shorcut walletRegion : %s", Integer.valueOf(iIntValue));
                if (iIntValue == 0 || iIntValue == 1) {
                    JSONObject jSONObject2 = new JSONObject();
                    Iterator it7 = setKeySet2.iterator();
                    boolean z16 = false;
                    boolean z17 = false;
                    while (it7.hasNext()) {
                        String str19 = (String) it7.next();
                        if (str19.startsWith(str13)) {
                            it = it7;
                            if (str19.substring(str19.lastIndexOf(46)).startsWith(".item")) {
                                String str20 = (String) map3.get(str19);
                                str = str13;
                                String strConcat3 = str19.concat(".$wording");
                                str4 = str17;
                                String strConcat4 = str19.concat(str4);
                                String str21 = (String) map3.get(strConcat3);
                                String str22 = str9;
                                String str23 = str10;
                                long jU2 = x8.U((String) map3.get(strConcat4), 0L) * 1000;
                                if (x8.K0(str20)) {
                                    map = map3;
                                    str2 = str22;
                                    str3 = str23;
                                } else {
                                    m2.j("MicroMsg.MallNewsManager", "mall menu ui, %s has reddot, wording: %s, expireTime: %s", str20, str21, Long.valueOf(jU2));
                                    if ("mainentry_me".equals(str20)) {
                                        ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                                        ke0.a.g().q(y2.USERINFO_WALLET_New_MY_ENTRY_TAB_REDDOT_STRING_SYNC, true);
                                        j1.i();
                                        j1.u().d().x(y2.USERINFO_WALLET_New_MY_ENTRY_TAB_REDDOT_EXPIRETIME_LONG_SYNC, Long.valueOf(jU2));
                                        z17 = true;
                                    } else if ("entry_wxpay_pay".equals(str20)) {
                                        ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                                        ke0.a.g().q(y2.USERINFO_WALLET_New_MY_ENTRY_TAB_REDDOT_STRING_SYNC, true);
                                        if (x8.K0(str21)) {
                                            j1.i();
                                            j1.u().d().x(y2.USERINFO_WALLET_New_MY_ENTRY_WORDING_STRING_SYNC, "");
                                        } else {
                                            j1.i();
                                            j1.u().d().x(y2.USERINFO_WALLET_New_MY_ENTRY_WORDING_STRING_SYNC, str21);
                                        }
                                        j1.i();
                                        j1.u().d().x(y2.USERINFO_WALLET_New_MY_ENTRY_REDDOT_EXPIRETIME_LONG_SYNC, Long.valueOf(jU2));
                                        z16 = true;
                                    } else if ("entry_wxpay_pay_wallet".equals(str20)) {
                                        j1.i();
                                        j1.u().d().x(y2.USERINFO_WALLET_New_MALL_UI_REDDOT_CONFIG_BOOLEAN_SYNC, Boolean.TRUE);
                                        j1.i();
                                        j1.u().d().x(y2.USERINFO_WALLET_New_MALL_UI_REDDOT_CONFIG_EXPIRETIME_LONG_SYNC, Long.valueOf(jU2));
                                    } else if (str20.startsWith("bind_serial_")) {
                                        String strSubstring = str20.substring(12);
                                        j1.i();
                                        r2 r2VarD = j1.u().d();
                                        y2 y2Var = y2.USERINFO_WALLET_BANKCARD_SERIAL_STRING_SYNC;
                                        String str24 = (String) r2VarD.m(y2Var, "");
                                        if (!x8.K0(str24)) {
                                            strSubstring = str24 + "," + strSubstring;
                                        }
                                        j1.i();
                                        j1.u().d().x(y2Var, strSubstring);
                                    } else {
                                        try {
                                            jSONObject2.put(str20, 1);
                                            map = map3;
                                            str2 = str22;
                                            try {
                                                jSONObject2.put(String.format(str2, str20), jU2);
                                                jSONObject2.put(String.format("%s_wording", str20), str21);
                                                str3 = str23;
                                            } catch (Exception e17) {
                                                e = e17;
                                                str3 = str23;
                                                m2.n("MicroMsg.MallNewsManager", e, str3, e.getMessage());
                                                str9 = str2;
                                                str17 = str4;
                                                str10 = str3;
                                                it7 = it;
                                                map3 = map;
                                                str13 = str;
                                            }
                                        } catch (Exception e18) {
                                            e = e18;
                                            map = map3;
                                            str2 = str22;
                                        }
                                    }
                                    map = map3;
                                    str2 = str22;
                                    str3 = str23;
                                }
                                str9 = str2;
                                str17 = str4;
                                str10 = str3;
                                it7 = it;
                                map3 = map;
                                str13 = str;
                            } else {
                                map = map3;
                            }
                        } else {
                            map = map3;
                            it = it7;
                        }
                        str = str13;
                        str2 = str9;
                        str3 = str10;
                        str4 = str17;
                        str9 = str2;
                        str17 = str4;
                        str10 = str3;
                        it7 = it;
                        map3 = map;
                        str13 = str;
                    }
                    if (!z17) {
                        ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                        ke0.a.g().j(y2.USERINFO_WALLET_New_MY_ENTRY_TAB_REDDOT_STRING_SYNC, y2.USERINFO_NEW_BANDAGE_WATCHER_ME_TAB_STRING_SYNC);
                    }
                    if (!z16) {
                        ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                        ke0.a.g().j(y2.USERINFO_WALLET_New_MY_ENTRY_TAB_REDDOT_STRING_SYNC, y2.USERINFO_NEW_BANDAGE_WATCHER_PAY_ENTRANCE_STRING_SYNC);
                    }
                    m2.j("MicroMsg.MallNewsManager", "redDotConfig: %s", jSONObject2.toString());
                    if (jSONObject2.length() > 0) {
                        j1.i();
                        j1.u().d().x(y2.USERINFO_WALLET_New_MALL_UI_ITEM_REDDOT_CONFIG_STRING_SYNC, jSONObject2.toString());
                        j1.i();
                        j1.u().d().x(y2.USERINFO_WALLET_New_MALL_UI_REDDOT_CONFIG_BOOLEAN_SYNC, Boolean.TRUE);
                    }
                }
            }
        }
    }
}
