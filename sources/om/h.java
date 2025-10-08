package om;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import nt0.s1;
import r53.z3;

/* loaded from: classes7.dex */
public class h implements z3 {
    @Override // r53.z3
    public void d0(i8 i8Var, p3 p3Var, boolean z16, s53.d0 d0Var) {
    }

    @Override // r53.z3
    public void j(i8 i8Var, s53.d0 d0Var, boolean[] zArr) {
    }

    @Override // r53.z3
    public void r0(i8 i8Var, p3 p3Var, boolean z16, s53.d0 d0Var) {
        if (z16) {
            m2.j("ConversationUpdateCallback", "new conversation %s", p3Var.l1());
            s1.c(p3Var.l1());
        }
    }
}
