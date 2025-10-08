package rz0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b8;
import com.tencent.mm.storage.i8;
import ox0.i2;
import wq4.b4;

/* loaded from: classes7.dex */
public class f extends nt0.j implements com.tencent.mm.modelbase.i1 {
    @Override // nt0.j
    public i8 b(com.tencent.mm.modelbase.p0 p0Var, String str, String str2, String str3) {
        b4 b4Var = p0Var.f66635a;
        String strG = yy0.j1.g(b4Var.f395287h);
        if (strG == null || strG.length() <= 0) {
            m2.e("MicroMsg.CardMsgExtension", "possible friend msg : content is null", null);
            return null;
        }
        b8 b8VarI = b8.i(strG);
        if (b4Var.f395286g == 66) {
            ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Ma(b8VarI.B);
        }
        String str4 = b8VarI.f183259a;
        boolean z16 = x8.f182599a;
        if (str4 == null) {
            str4 = "";
        }
        if (str4.length() > 0) {
            com.tencent.mm.modelavatar.q0 q0Var = new com.tencent.mm.modelavatar.q0();
            q0Var.f66410a = b8VarI.f183259a;
            q0Var.f66411b = 3;
            q0Var.f66415f = 1;
            q0Var.f66414e = b8VarI.f183280v;
            q0Var.f66413d = b8VarI.f183281w;
            q0Var.f66418i = -1;
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.b1.ma().x0(q0Var);
        }
        return super.b(p0Var, str, str2, str3);
    }
}
