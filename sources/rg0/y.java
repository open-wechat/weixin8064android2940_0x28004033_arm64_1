package rg0;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class y {

    /* renamed from: a */
    public final w f345591a;

    /* renamed from: b */
    public final com.tencent.mm.modelbase.s1 f345592b;

    /* renamed from: c */
    public final HashSet f345593c = new HashSet();

    /* renamed from: d */
    public final com.tencent.mm.network.s0 f345594d = new o(this);

    public y(com.tencent.mm.modelbase.g2 g2Var, w wVar) {
        if (com.tencent.mm.modelbase.s1.f66667y == null) {
            com.tencent.mm.modelbase.s1.f66667y = new com.tencent.mm.modelbase.s1(g2Var);
        }
        com.tencent.mm.modelbase.s1 s1Var = com.tencent.mm.modelbase.s1.f66667y;
        this.f345592b = s1Var;
        s1Var.f66670e = j1.e();
        c3.f66498b = new n(this);
        this.f345591a = wVar;
    }

    public void a(com.tencent.mm.network.s0 s0Var) {
        synchronized (this.f345593c) {
            this.f345593c.add(s0Var);
        }
    }

    public com.tencent.mm.modelbase.s1 b() {
        return this.f345592b;
    }

    public byte[] c(int i16) {
        com.tencent.mm.modelbase.s1 s1Var = this.f345592b;
        if (s1Var != null) {
            try {
                com.tencent.mm.network.s sVar = s1Var.f66669d;
                if (sVar != null && sVar.B() != null) {
                    return s1Var.f66669d.B().p(i16);
                }
            } catch (Exception e16) {
                m2.s("MMKernel.CoreNetwork", "get session key error, %s", e16.getMessage());
                boolean z16 = x8.f182599a;
                m2.e("MMKernel.CoreNetwork", "exception:%s", c4.c(e16));
            }
        }
        return null;
    }

    public void d(com.tencent.mm.network.s0 s0Var) {
        synchronized (this.f345593c) {
            this.f345593c.remove(s0Var);
        }
    }
}
