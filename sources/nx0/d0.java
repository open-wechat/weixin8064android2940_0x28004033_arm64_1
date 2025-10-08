package nx0;

import com.tencent.mm.modelbase.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import ox0.i2;
import wq4.b4;
import yy0.j1;

/* loaded from: classes7.dex */
public final class d0 extends nt0.j implements i1 {
    @Override // nt0.j
    public i8 b(com.tencent.mm.modelbase.p0 addMsgInfo, String str, String str2, String str3) {
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        b4 b4Var = addMsgInfo.f66635a;
        j0 j0VarA = n0.a(j1.g(b4Var.f395287h));
        if (j0VarA == null) {
            m2.e("MicroMsg.OpenIMKefuCardExtension", "kefuCard content parse failed", null);
            return super.b(addMsgInfo, str, str2, str3);
        }
        if (b4Var.f395286g == 67) {
            ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Ma(j0VarA.f315054e);
        }
        if (j0VarA.f315050a.length() > 0) {
            com.tencent.mm.modelavatar.q0 q0Var = new com.tencent.mm.modelavatar.q0();
            q0Var.f66410a = j0VarA.f315050a;
            q0Var.f66411b = 3;
            q0Var.f66415f = 1;
            q0Var.f66414e = j0VarA.f315052c;
            q0Var.f66413d = j0VarA.f315053d;
            q0Var.f66418i = -1;
            com.tencent.mm.modelavatar.b1.ma().x0(q0Var);
        }
        return super.b(addMsgInfo, str, str2, str3);
    }
}
