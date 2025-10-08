package ca1;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.Map;
import r53.a4;
import wq4.lj3;
import wq4.mj3;

/* loaded from: classes6.dex */
public enum o2 implements a4 {
    INSTANCE;

    @Override // r53.a4
    public com.tencent.mm.modelbase.q0 B6(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        if (str == null || !str.equals("UpdateWxaUserSwitchNotify")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaNotifySwitchMsgHandler", "subType not match, return", null);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaNotifySwitchMsgHandler", "consumeNewXml subType:%s", str);
        if (x8.K0(yy0.j1.g(p0Var.f66635a.f395287h))) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaNotifySwitchMsgHandler", "msg content is null", null);
            return null;
        }
        Iterator it = map.keySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            final c1 c1Var = c1.INSTANCE;
            if (!zHasNext) {
                lj3 lj3Var = new lj3();
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66577d = 2709;
                lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/getuserswitch";
                lVar.f66574a = lj3Var;
                lVar.f66575b = new mj3();
                com.tencent.mm.modelbase.o oVarA = lVar.a();
                ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new com.tencent.mm.ipcinvoker.wx_extension.v() { // from class: ca1.c1$$a
                    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
                    public final void a(int i16, int i17, String str2, com.tencent.mm.modelbase.o oVar) {
                        com.tencent.mm.protobuf.f fVar;
                        c1Var.getClass();
                        if (i16 == 0 && i17 == 0 && oVar != null && (fVar = oVar.f66621b.f66604a) != null && (fVar instanceof mj3)) {
                            com.tencent.mm.plugin.appbrand.app.k0.f70805a.a().putInt(".sysmsg.UpdateWxaUserSwitchNotify.DiscoveryEntranceUseFake", ((mj3) fVar).f404937d);
                        }
                    }
                });
                return null;
            }
            String str2 = (String) it.next();
            if (str2.startsWith(".sysmsg.UpdateWxaUserSwitchNotify.")) {
                com.tencent.mm.plugin.appbrand.app.k0.f70805a.a().putInt(str2, x8.O((String) map.get(str2), 0));
            }
        }
    }
}
