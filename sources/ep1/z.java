package ep1;

import com.tencent.mm.sdk.platformtools.x8;
import nt0.y7;

/* loaded from: classes10.dex */
public class z implements y7 {

    /* renamed from: a */
    public final /* synthetic */ a0 f222925a;

    /* renamed from: b */
    public final /* synthetic */ b0 f222926b;

    public z(c0 c0Var, long j16, a0 a0Var, b0 b0Var) {
        this.f222925a = a0Var;
        this.f222926b = b0Var;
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
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CollectPayerMsgAdapter", "getContact failed", null);
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f222925a.f222641f, this.f222926b.f222753d);
    }
}
