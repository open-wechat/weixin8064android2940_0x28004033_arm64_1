package ux;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.ConcurrentHashMap;

@cv4.b
/* loaded from: classes4.dex */
public final class y0 extends bv4.w implements ox.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f376678d = oh5.h.a(x0.f376674d);

    public final boolean aa() {
        if (a3.q()) {
            return true;
        }
        nx.p.a(nx.p.f314980a, "Not main process!", null, 2, null);
        return false;
    }

    public final boolean da(String str) {
        aa();
        if (!x8.K0(str) && ma().containsKey(str)) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftSendSessionMgr", "checkValidWithSendGiftTicket passed ticket invalid:%s", str);
        ox.s1 s1Var = (ox.s1) bv4.n0.c(ox.s1.class);
        int i16 = uy.d.f376845a;
        ((s0) s1Var).aa(6, "");
        return false;
    }

    public String fa() {
        aa();
        String strX = x8.X(10);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftSendSessionMgr", "genSendGiftTicket sendGiftTicket:" + strX, null);
        ConcurrentHashMap concurrentHashMapMa = ma();
        kotlin.jvm.internal.o.d(strX);
        concurrentHashMapMa.put(strX, new ox.u1());
        return strX;
    }

    public String ga(String str) {
        ox.u1 u1Var;
        String str2;
        aa();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftSendSessionMgr", "getSendGiftSessionChatroomUsernameByTicket passedTicket:" + str + " currentTicket:" + str, null);
        return (!da(str) || (u1Var = (ox.u1) ma().get(str)) == null || (str2 = u1Var.f322805b) == null) ? "" : str2;
    }

    public final ConcurrentHashMap ma() {
        return (ConcurrentHashMap) ((oh5.n) this.f376678d).getValue();
    }

    public void sa(String str, String str2) {
        ox.u1 u1Var;
        aa();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftSendSessionMgr", "updateSendGiftSessionChatroomUsername passedTicket:" + str2, null);
        if (da(str2) && (u1Var = (ox.u1) ma().get(str2)) != null) {
            u1Var.f322805b = str;
        }
    }
}
