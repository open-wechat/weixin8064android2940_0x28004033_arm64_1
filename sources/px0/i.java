package px0;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.Map;
import nt0.g9;
import r53.b4;
import r53.i3;
import yy0.j1;

/* loaded from: classes7.dex */
public class i implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, p0 p0Var) {
        m2.j("MicroMsg.OpenIMChatRoomAddChatRoomMemberReceiver", "onNewXmlReceived() ", null);
        if (map != null) {
            wq4.b4 b4Var = p0Var.f66635a;
            int i16 = b4Var.f395286g;
            boolean z16 = x8.f182599a;
            if (!(i16 == 10002)) {
                m2.j("MicroMsg.OpenIMChatRoomAddChatRoomMemberReceiver", "not new xml type:%d ", Integer.valueOf(i16));
                return;
            }
            String strG = j1.g(b4Var.f395287h);
            if (x8.K0(strG)) {
                m2.s("MicroMsg.OpenIMChatRoomAddChatRoomMemberReceiver", "msg content is null", null);
                return;
            }
            String strG2 = j1.g(b4Var.f395284e);
            i8 i8VarH2 = ((u1) ((i3) rg0.j1.s(i3.class))).Ka().H2(strG2, b4Var.f395294r);
            boolean z17 = i8VarH2.getMsgId() > 0;
            i8VarH2.v1(b4Var.f395294r);
            i8VarH2.h1(g9.m(strG2, b4Var.f395291o));
            i8VarH2.setType(10002);
            i8VarH2.g1(strG);
            i8VarH2.p1(0);
            i8VarH2.G1(strG2);
            i8VarH2.r3(b4Var.f395292p);
            i8VarH2.t1(i8VarH2.F & (-129));
            g9.n(i8VarH2, p0Var);
            if (z17) {
                ((u1) ((i3) rg0.j1.s(i3.class))).Ka().Db(b4Var.f395294r, i8VarH2);
            } else {
                g9.x(i8VarH2);
            }
        }
    }
}
