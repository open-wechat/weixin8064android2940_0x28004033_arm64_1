package gz0;

import bv4.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.Map;
import r53.b4;
import rg0.j1;
import tq4.lf;

/* loaded from: classes9.dex */
public class g implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, p0 p0Var) {
        boolean z16;
        int iO = x8.O((String) map.get(".sysmsg.paymsg.PayMsgType"), 0);
        int i16 = lf.f366620a;
        if (iO == 32) {
            int iO2 = x8.O((String) map.get(".sysmsg.paymsg.receiveorpayreddot"), -1);
            int iO3 = x8.O((String) map.get(".sysmsg.paymsg.grouppayreddot"), -1);
            int iO4 = x8.O((String) map.get(".sysmsg.paymsg.facingreceivereddot"), -1);
            int iO5 = x8.O((String) map.get(".sysmsg.paymsg.f2fhongbaoreddot"), -1);
            int iO6 = x8.O((String) map.get(".sysmsg.paymsg.rewardcodereddot"), -1);
            int iO7 = x8.O((String) map.get(".sysmsg.paymsg.android_minclientversion"), -1);
            String str2 = (String) map.get(".sysmsg.paymsg.facingreceivereddotwording");
            if (str2 == null) {
                str2 = "";
            }
            j1.i();
            j1.u().d().x(y2.USERINFO_WALLET_FACING_REDDOT_WORDING_STRING_SYNC, str2);
            m2.j("AARedDotReceiver", "recvOrPay: %s, aa: %s, collect\uff1a %s, f2fhb: %s, qrreward: %s, version\uff1a %s", Integer.valueOf(iO2), Integer.valueOf(iO3), Integer.valueOf(iO4), Integer.valueOf(iO5), Integer.valueOf(iO6), Integer.valueOf(iO7));
            if (lf.f366626g >= iO7) {
                if (iO2 == 1) {
                    m2.j("AARedDotReceiver", "mark recv or pay red dot", null);
                    ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                    ke0.a.g().p(262159, true);
                } else if (iO2 == 0) {
                    ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                    ke0.a.g().p(262159, false);
                }
                if (iO3 == 1) {
                    m2.j("AARedDotReceiver", "mark group pay red dot", null);
                    ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                    ke0.a.g().q(y2.NEW_BANDAGE_DATASOURCE_GROUP_PAY_STRING_SYNC, true);
                    z16 = true;
                } else {
                    if (iO3 == 0) {
                        ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                        ke0.a.g().q(y2.NEW_BANDAGE_DATASOURCE_GROUP_PAY_STRING_SYNC, false);
                    }
                    z16 = false;
                }
                if (iO4 == 1) {
                    m2.j("AARedDotReceiver", "mark f2f recv red dot", null);
                    ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                    ke0.a.g().q(y2.NEW_BANDAGE_DATASOURCE_F2F_COLLECT_STRING_SYNC, true);
                    z16 = true;
                } else if (iO4 == 0) {
                    ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                    ke0.a.g().q(y2.NEW_BANDAGE_DATASOURCE_F2F_COLLECT_STRING_SYNC, false);
                }
                if (iO5 == 1) {
                    m2.j("AARedDotReceiver", "mark f2f hb red dot", null);
                    ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                    ke0.a.g().q(y2.NEW_BANDAGE_DATASOURCE_F2F_HB_STRING_SYNC, true);
                    z16 = true;
                } else if (iO5 == 0) {
                    ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                    ke0.a.g().q(y2.NEW_BANDAGE_DATASOURCE_F2F_HB_STRING_SYNC, false);
                }
                if (iO6 == 1) {
                    m2.j("AARedDotReceiver", "mark qr reward red dot", null);
                    ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                    ke0.a.g().q(y2.NEW_BANDAGE_DATASOURCE_QR_REWARD_STRING_SYNC, true);
                    z16 = true;
                } else if (iO6 == 0) {
                    ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                    ke0.a.g().q(y2.NEW_BANDAGE_DATASOURCE_QR_REWARD_STRING_SYNC, false);
                }
                if (z16) {
                    j1.u().d().x(y2.USERINFO_PAY_OR_RECV_HAS_SHOW_RED_DOT_BOOLEAN_SYNC, Boolean.FALSE);
                }
            }
            g0.INSTANCE.c(14396, 1);
        }
    }
}
