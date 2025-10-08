package wy2;

import bv4.n0;
import com.tencent.mm.autogen.events.IPCallNewXmlInfoChangeEvent;
import com.tencent.mm.autogen.events.UnreadChangeEvent;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.Map;
import nt0.ac;
import nt0.n8;
import yy0.j1;

/* loaded from: classes7.dex */
public class y implements ac {
    @Override // nt0.ac
    public void D0(p0 p0Var) {
        int iO;
        m2.j("WeChatOutListener", "WeChatOut onRecieveMsg", null);
        String strG = j1.g(p0Var.f66635a.f395287h);
        if (strG == null || strG.length() == 0) {
            m2.e("WeChatOutListener", "WeChatOut onReceiveMsg, msgContent is null", null);
            return;
        }
        Map mapC = da.c(strG, "sysmsg", null);
        if (mapC == null) {
            m2.e("WeChatOutListener", "WeChatOut onReceiveMsg, values is null", null);
            return;
        }
        if (mapC.containsKey(".sysmsg.WeChatOut.AccountRedDotType")) {
            iO = x8.O((String) mapC.get(".sysmsg.WeChatOut.AccountRedDotType"), -1);
            m2.j("WeChatOutListener", "WeChatOut AccountRedDotType: %d", Integer.valueOf(iO));
            n8.b().q().x(y2.USERFINO_IPCALL_ADDRESS_ACCOUNT_SHOW_REDDOT_TYPE_INT, Integer.valueOf(iO));
        } else {
            iO = -1;
        }
        if (mapC.containsKey(".sysmsg.WeChatOut.AcctRD")) {
            int iO2 = x8.O((String) mapC.get(".sysmsg.WeChatOut.AcctRD"), 0);
            m2.j("WeChatOutListener", "WeChatOut AcctRD: %d", Integer.valueOf(iO2));
            if (iO2 != 0) {
                n8.b().q().x(y2.USERINFO_IPCALL_ADDRESS_ACCOUNT_SHOW_REDDOT_BOOLEAN, Boolean.TRUE);
                g0.INSTANCE.c(13254, 2, 0, 0, Integer.valueOf(iO), -1, -1);
            } else {
                n8.b().q().x(y2.USERINFO_IPCALL_ADDRESS_ACCOUNT_SHOW_REDDOT_BOOLEAN, Boolean.FALSE);
            }
        }
        if (mapC.containsKey(".sysmsg.WeChatOut.TabRD")) {
            int iO3 = x8.O((String) mapC.get(".sysmsg.WeChatOut.TabRD"), 0);
            m2.j("WeChatOutListener", "WeChatOut TabRD: %d", Integer.valueOf(iO3));
            if (iO3 != 0) {
                n8.b().q().x(y2.USERFINO_IPCALL_HAS_ENTRY_FIND_REDDOT_NEWXML_BOOLEAN, Boolean.TRUE);
                g0.INSTANCE.c(13254, 1, 0, 0, -1, -1, -1);
            } else {
                n8.b().q().x(y2.USERFINO_IPCALL_HAS_ENTRY_FIND_REDDOT_NEWXML_BOOLEAN, Boolean.FALSE);
            }
        }
        if (mapC.containsKey(".sysmsg.WeChatOut.RechargeRD")) {
            int iO4 = x8.O((String) mapC.get(".sysmsg.WeChatOut.RechargeRD"), 0);
            m2.j("WeChatOutListener", "WeChatOut RechargeRD: %d", Integer.valueOf(iO4));
            if (iO4 != 0) {
                n8.b().q().x(y2.USERINFO_IPCALL_RECHARGE_SHOW_REDDOT_BOOLEAN, Boolean.TRUE);
                g0.INSTANCE.c(13254, 3, 0, 0, -1, -1, -1);
            } else {
                n8.b().q().x(y2.USERINFO_IPCALL_RECHARGE_SHOW_REDDOT_BOOLEAN, Boolean.FALSE);
            }
        }
        if (mapC.containsKey(".sysmsg.WeChatOut.RechargeWording")) {
            String str = (String) mapC.get(".sysmsg.WeChatOut.RechargeWording");
            m2.j("WeChatOutListener", "WeChatOut RechargeWording: %s", str);
            n8.b().q().x(y2.USERFINO_IPCALL_RECHARGE_STRING, str);
        }
        if (mapC.containsKey(".sysmsg.WeChatOut.PackagePurchaseWording")) {
            String str2 = (String) mapC.get(".sysmsg.WeChatOut.PackagePurchaseWording");
            m2.j("WeChatOutListener", "WeChatOut PackagePurchaseWording: %s", str2);
            n8.b().q().x(y2.USERINFO_IPCALL_PACKAGE_PURCHASE_STRING, str2);
        }
        if (mapC.containsKey(".sysmsg.WeChatOut.AccountWording")) {
            String str3 = (String) mapC.get(".sysmsg.WeChatOut.AccountWording");
            m2.j("WeChatOutListener", "WeChatOut AccountWording: %s", str3);
            n8.b().q().x(y2.USERFINO_IPCALL_ADDRESS_ACCOUNT_STRING, str3);
        }
        if (mapC.containsKey(".sysmsg.WeChatOut.RechargeWordingVersion")) {
            int iO5 = x8.O((String) mapC.get(".sysmsg.WeChatOut.RechargeWordingVersion"), 0);
            m2.j("WeChatOutListener", "WeChatOut RechargeWordingVersion: %d", Integer.valueOf(iO5));
            n8.b().q().x(y2.USERFINO_IPCALL_REDDOT_RECHARGE_VERSION_INT, Integer.valueOf(iO5));
        }
        if (mapC.containsKey(".sysmsg.WeChatOut.TabWording")) {
            String str4 = (String) mapC.get(".sysmsg.WeChatOut.TabWording");
            m2.j("WeChatOutListener", "WeChatOut TabWording: %s", str4);
            n8.b().q().x(y2.USERFINO_IPCALL_HAS_ENTRY_FIND_WORDING_STRING, str4);
        }
        if (mapC.containsKey(".sysmsg.WeChatOut.AccountActivityWording")) {
            String str5 = (String) mapC.get(".sysmsg.WeChatOut.AccountActivityWording");
            m2.j("WeChatOutListener", "WeChatOut AccountActivityWording: %s", str5);
            n8.b().q().x(y2.USERFINO_IPCALL_ADDRESS_ACCOUNT_ACTIVITY_STRING, str5);
        }
        if (mapC.containsKey(".sysmsg.WeChatOut.AccountActivityWordingClearType")) {
            int iO6 = x8.O((String) mapC.get(".sysmsg.WeChatOut.AccountActivityWordingClearType"), 0);
            m2.j("WeChatOutListener", "WeChatOut AccountActivityWordingClearType : %d", Integer.valueOf(iO6));
            n8.b().q().x(y2.USERINFO_IPCALL_ADDRESS_ACCOUNT_ACTIVITY_CLEAR_TYPE_INT, Integer.valueOf(iO6));
        }
        if (mapC.containsKey(".sysmsg.WeChatOut.AccountActivityWordingVersion")) {
            int iO7 = x8.O((String) mapC.get(".sysmsg.WeChatOut.AccountActivityWordingVersion"), 0);
            m2.j("WeChatOutListener", "WeChatOut AccountActivityWordingVersion: %d", Integer.valueOf(iO7));
            n8.b().q().x(y2.USERINFO_IPCALL_ADDRESS_ACCOUNT_ACTIVITY_TYPE_VERSION_INT, Integer.valueOf(iO7));
        }
        if (mapC.containsKey(".sysmsg.WeChatOut.TabRedDotType")) {
            int iO8 = x8.O((String) mapC.get(".sysmsg.WeChatOut.TabRedDotType"), 0);
            m2.j("WeChatOutListener", "WeChatOut TabRedDotType: %d", Integer.valueOf(iO8));
            g0.INSTANCE.c(13254, 0, 0, 0, -1, -1, Integer.valueOf(iO8));
            n8.b().q().x(y2.USERFINO_IPCALL_HAS_ENTRY_FIND_REDDOT_TYPE_INT, Integer.valueOf(iO8));
        }
        int iIndexOf = strG.indexOf("<ActivityInfo>");
        int iIndexOf2 = strG.indexOf("</ActivityInfo>");
        if (iIndexOf > 0 && iIndexOf2 > 0 && iIndexOf2 > iIndexOf) {
            String strSubstring = strG.substring(iIndexOf, iIndexOf2 + 15);
            m2.j("WeChatOutListener", "WeChatOut ActivityInfo: %s", strSubstring);
            bz2.a aVarA = bz2.a.a(strSubstring);
            if (aVarA != null && x8.K0(aVarA.f18717a) && x8.K0(aVarA.f18718b)) {
                m2.j("WeChatOutListener", "clear activity", null);
                n8.b().q().x(y2.USERFINO_IPCALL_HAS_ACTIVITY_BOOLEAN, Boolean.FALSE);
                n8.b().q().x(y2.USERFINO_IPCALL_ACTIVITY_STRING, "");
            } else if (aVarA != null) {
                if (!x8.K0(aVarA.f18719c)) {
                    ((c30.i) ((d30.z) n0.c(d30.z.class))).da(aVarA.f18719c, null);
                }
                n8.b().q().x(y2.USERFINO_IPCALL_HAS_ACTIVITY_BOOLEAN, Boolean.TRUE);
                n8.b().q().x(y2.USERFINO_IPCALL_ACTIVITY_STRING, strSubstring);
            }
        }
        new IPCallNewXmlInfoChangeEvent().e();
        new UnreadChangeEvent().e();
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }
}
