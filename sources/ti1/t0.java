package ti1;

import com.tencent.mm.autogen.events.NetSceneGetChatroomMemberDetailEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.f2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.o3;
import dl.uk;
import java.util.concurrent.ConcurrentHashMap;
import nt0.n8;
import nt0.s9;
import nt0.w6;
import nt0.x7;
import r53.h4;
import r53.i3;
import wq4.b4;

/* loaded from: classes7.dex */
public class t0 implements h4 {
    @Override // r53.h4
    public void i(com.tencent.mm.protobuf.f fVar) {
        b4 b4Var = (b4) fVar;
        String strG = yy0.j1.g(b4Var.f395284e);
        if (d3.E4(strG)) {
            e2 e2VarG1 = ((f2) n8.b().m()).g1(strG);
            d3 d3VarN = ((o3) n8.b().r()).n(strG, true);
            if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
                ((w6) x7.a()).a(strG, null, new s0(this, e2VarG1, strG));
            } else if (e2VarG1.V0()) {
                NetSceneGetChatroomMemberDetailEvent netSceneGetChatroomMemberDetailEvent = new NetSceneGetChatroomMemberDetailEvent();
                uk ukVar = netSceneGetChatroomMemberDetailEvent.f51869g;
                ukVar.f214257a = strG;
                ukVar.f214258b = e2VarG1.K0();
                netSceneGetChatroomMemberDetailEvent.e();
            }
        }
        long j16 = b4Var.f395294r;
        int i16 = s9.f314453a;
        if (x8.K0(strG) || j16 <= 0) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = s9.f314454b;
        if (concurrentHashMap.containsKey(Long.valueOf(j16))) {
            i8 i8VarH2 = ((u1) ((i3) rg0.j1.s(i3.class))).Ka().H2(strG, j16);
            if (x8.K0(i8VarH2.V0()) || i8VarH2.P0() <= 0) {
                return;
            }
            m2.j("MicroMsg.MsgSourceHelper", "found sec msg of %s", Long.valueOf(j16));
            s9.N(i8VarH2, (String) concurrentHashMap.get(Long.valueOf(j16)), true);
            concurrentHashMap.remove(Long.valueOf(j16));
        }
    }

    @Override // r53.h4
    public void u0(com.tencent.mm.protobuf.f fVar) {
        String strG = yy0.j1.g(((b4) fVar).f395284e);
        if (x8.K0(strG) || ((u1) ((i3) rg0.j1.s(i3.class))).fa().j0(strG)) {
            return;
        }
        ((w6) x7.a()).f(strG, "");
    }
}
