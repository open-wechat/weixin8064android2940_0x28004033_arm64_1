package y62;

import wq4.ko1;

/* loaded from: classes3.dex */
public final class ro implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ to f431641d;

    public ro(to toVar) {
        this.f431641d = toVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        StringBuilder sb6 = new StringBuilder("onTimerUpdate remainTime:");
        to toVar = this.f431641d;
        sb6.append(((Number) ((kotlinx.coroutines.flow.g3) toVar.f431836s).getValue()).intValue());
        sb6.append(", statue = ");
        ko1 ko1Var = toVar.f431840w;
        sb6.append(ko1Var != null ? Integer.valueOf(ko1Var.getInteger(6)) : null);
        com.tencent.mm.sdk.platformtools.m2.j(toVar.f431830m, sb6.toString(), null);
        ko1 ko1Var2 = toVar.f431840w;
        if (ko1Var2 != null && ko1Var2.getInteger(6) == 1) {
            ah0.v.V(new lo(toVar));
        } else {
            toVar.f431835r.d();
        }
        return true;
    }
}
