package t32;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.Map;
import nt0.g9;
import r53.a4;
import r53.i3;
import wq4.b4;
import wq4.o3;

/* loaded from: classes7.dex */
public final class v1 implements a4 {
    @Override // r53.a4
    public com.tencent.mm.modelbase.q0 B6(String str, Map values, com.tencent.mm.modelbase.p0 addMsgInfo) {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        Object obj = addMsgInfo.f66641g;
        if ((obj instanceof o3) && addMsgInfo.f66642h == 1) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.AddBypMsg");
            String str2 = ((o3) obj).f406212e;
            m2.j("FinderPrivateSysMsgConsumer", String.valueOf(str), null);
            b4 b4Var = addMsgInfo.f66635a;
            if (x8.K0(yy0.j1.g(b4Var != null ? b4Var.f395287h : null))) {
                m2.s("FinderPrivateSysMsgConsumer", "msg content is null", null);
                return null;
            }
            String strG = yy0.j1.g(b4Var != null ? b4Var.f395284e : null);
            i8 i8VarH2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().H2(strG, b4Var != null ? b4Var.f395294r : 0L);
            i8VarH2.v1(b4Var != null ? b4Var.f395294r : 0L);
            i8VarH2.h1(g9.m(strG, b4Var != null ? b4Var.f395291o : 0L));
            i8VarH2.setType(10000);
            i8VarH2.g1((String) values.get(".sysmsg.SysMsgContent"));
            i8VarH2.p1(0);
            i8VarH2.G1(str2);
            i8VarH2.r3(b4Var != null ? b4Var.f395292p : null);
            i8VarH2.t1(i8VarH2.F & (-129));
            g9.x(i8VarH2);
        }
        return null;
    }
}
