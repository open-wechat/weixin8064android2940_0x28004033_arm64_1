package hp1;

import com.tencent.mm.sdk.platformtools.x8;
import nt0.y7;

/* loaded from: classes.dex */
public class j2 implements y7 {

    /* renamed from: a */
    public final /* synthetic */ k2 f263973a;

    public j2(k2 k2Var, long j16) {
        this.f263973a = k2Var;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        if (z16) {
            boolean z17 = x8.f182599a;
            System.currentTimeMillis();
            ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
            com.tencent.mm.modelavatar.g.f(str, 3);
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.b1.aa().j(str);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CollectPayInfoPreference", "getContact failed", null);
        }
        rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
        k2 k2Var = this.f263973a;
        ((com.tencent.mm.feature.avatar.w) zVar).aa(k2Var.M, k2Var.N);
    }
}
