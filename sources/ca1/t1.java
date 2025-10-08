package ca1;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.Map;
import nt0.g9;
import r53.a4;
import r53.i3;
import wq4.b4;

/* loaded from: classes7.dex */
public enum t1 implements a4 {
    INSTANCE;

    @Override // r53.a4
    public com.tencent.mm.modelbase.q0 B6(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        b4 b4Var;
        String strV0;
        p3 p3VarP;
        if (str == null || !str.equals("subscribesysmsg")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaSubscribeSysmsgHandler", "subType is err, return", null);
            return null;
        }
        String str2 = (String) map.get(".sysmsg.subscribesysmsg.content_template.link_list.link.share_key");
        if (x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaSubscribeSysmsgHandler", "shareKey is null, return", null);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaSubscribeSysmsgHandler", "consumeNewXml subType:%s", str);
        int iO = x8.O((String) map.get(".sysmsg.subscribesysmsg.content_template.link_list.link.updatable_msg_type"), 0);
        if (iO != 1) {
            vn0.e eVarDa = ((k2) ((vt0.q0) bv4.n0.c(vt0.q0.class))).da(str2);
            if (eVarDa == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaSubscribeSysmsgHandler", "shareKey:%s wxaUpdateableMsg is null, ingore", str2);
                return null;
            }
            int i16 = eVarDa.field_btnState;
            if (i16 != 2) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaSubscribeSysmsgHandler", "shareKey:%s btnState:%d msgState:%d ingore", str2, Integer.valueOf(i16), Integer.valueOf(eVarDa.field_msgState));
                return null;
            }
        }
        if (p0Var == null || (b4Var = p0Var.f66635a) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaSubscribeSysmsgHandler", "addMsgInfo or addMsgInfo.addMsg is null! should not happen", null);
            return null;
        }
        String strG = yy0.j1.g(b4Var.f395287h);
        String strG2 = yy0.j1.g(b4Var.f395284e);
        String strG3 = yy0.j1.g(b4Var.f395285f);
        i8 i8VarH2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().H2(strG2, b4Var.f395294r);
        boolean z16 = i8VarH2.getMsgId() > 0;
        i8VarH2.v1(b4Var.f395294r);
        if (!p0Var.f66636b || !p0Var.f66638d) {
            i8VarH2.h1(g9.m(strG2, b4Var.f395291o));
        }
        i8VarH2.setType(603979825);
        i8VarH2.g1(strG);
        i8VarH2.p1(0);
        i8VarH2.C1(3);
        if (strG2.equals(nt0.w1.s())) {
            i8VarH2.G1(strG3);
        } else {
            i8VarH2.G1(strG2);
        }
        i8VarH2.r3(b4Var.f395292p);
        g9.n(i8VarH2, p0Var);
        if (z16) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().Db(b4Var.f395294r, i8VarH2);
        } else {
            g9.x(i8VarH2);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaSubscribeSysmsgHandler", "consumeNewXml msgContent:%s", strG);
        if (iO == 0 && (p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().p((strV0 = i8VarH2.V0()))) != null) {
            p3VarP.f2(TPMediaCodecProfileLevel.HEVCHighTierLevel62);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaSubscribeSysmsgHandler", "username:%s ok:%b", strV0, Integer.valueOf(((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().a0(p3VarP, strV0, true, true)));
        }
        return null;
    }
}
