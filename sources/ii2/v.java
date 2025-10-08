package ii2;

import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.HashMap;
import java.util.Map;
import nt0.kc;
import r53.a4;
import r53.i3;
import rg0.j1;
import s00.x0;
import sn0.g0;
import vj.z7;
import wq4.b4;

/* loaded from: classes9.dex */
public final class v implements a4 {

    /* renamed from: d, reason: collision with root package name */
    public volatile int f270286d;

    @Override // r53.a4
    public q0 B6(String str, Map values, p0 p0Var) {
        String strJ;
        String strJ2;
        kotlin.jvm.internal.o.g(values, "values");
        if (!j1.a()) {
            return null;
        }
        String str2 = (String) values.get(".sysmsg.finderliveclosenotifymsg.revoke_id");
        z52.k kVarO0 = ((v4) n0.c(v4.class)).dd().O0(str2);
        String str3 = (String) values.get(".sysmsg.finderliveclosenotifymsg.functionmsgid");
        m2.j("FinderLiveNotifyRevokeConsumer", "get close live notify, revokeID = " + str2 + " rowId = " + kVarO0.systemRowid + " exposure = " + kVarO0.field_exposureStatus + " , funcMsgId =  " + str3 + " ,msdId = " + kVarO0.field_msgId, null);
        if (kVarO0.systemRowid != -1) {
            i8 i8VarN = g0.U0.n("talker-ignore", kVarO0.field_msgId);
            if ((i8VarN != null ? i8VarN.getMsgId() : 0L) <= 0) {
                m2.j("FinderLiveNotifyRevokeConsumer", "msg info not exist, id = " + kVarO0.field_msgId, null);
                return null;
            }
            int I = (i8VarN == null || (strJ2 = i8VarN.j()) == null) ? 0 : wk5.n0.I(strJ2, "<status>", 0, false, 6, null);
            int I2 = (i8VarN == null || (strJ = i8VarN.j()) == null) ? 0 : wk5.n0.I(strJ, "</status>", 0, false, 6, null);
            if (I == -1 || I2 == -1) {
                ah0.z.a(np2.b.f313277b, "FinderLiveNotifyRevokeConsumer", false, null, null, false, false, new u(i8VarN), 60, null);
            } else {
                if (i8VarN != null) {
                    String strJ3 = i8VarN.j();
                    i8VarN.g1(strJ3 != null ? wk5.n0.X(strJ3, I + 8, I2, "0").toString() : null);
                }
                ((u1) ((i3) j1.s(i3.class))).Ka().sb(i8VarN != null ? i8VarN.getMsgId() : 0L, i8VarN);
                ((v4) n0.c(v4.class)).dd().S0(i8VarN.getMsgId(), 0);
                if (kc.e() > this.f270286d) {
                    if (str3 == null) {
                        str3 = "";
                    }
                    m2.j("FinderLiveNotifyRevokeConsumer", "[requestLiveNotify] funcMsgId:".concat(str3), null);
                    if (str3.length() > 0) {
                        this.f270286d = kc.e() + 1;
                        ((v4) ((x0) n0.c(x0.class))).getClass();
                        m2.j("Finder.FinderLiveNotifyFuncMsgExtension", "requestOnLiveClose", null);
                        HashMap map = new HashMap();
                        map.put(".sysmsg.functionmsg.cgi", "/cgi-bin/micromsg-bin/findergetlivetips");
                        map.put(".sysmsg.functionmsg.cmdid", "6407");
                        map.put(".sysmsg.functionmsg.functionmsgid", str3);
                        map.put(".sysmsg.functionmsg.businessid", String.valueOf(70001L));
                        k42.u.f286233f = (String) map.get(".sysmsg.functionmsg.functionmsgid");
                        ((yi.p) ((z7) n0.c(z7.class))).getClass();
                        rq.a.f347725a.b(new b4(), map, "requestOnLiveClose");
                    }
                } else {
                    m2.j("FinderLiveNotifyRevokeConsumer", "funcMsgId\uff1a" + str3 + " but Frequency limit", null);
                }
            }
        }
        return null;
    }
}
