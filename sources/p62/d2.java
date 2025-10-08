package p62;

/* loaded from: classes8.dex */
public final class d2 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2 f324689d;

    public d2(k2 k2Var) {
        this.f324689d = k2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        k2 k2Var = this.f324689d;
        com.tencent.mm.sdk.platformtools.m2.j(k2Var.f324878e, "search device times:" + k2Var.f324881h, null);
        int i16 = k2Var.f324881h;
        boolean z16 = false;
        if (i16 >= k2Var.f324880g) {
            k2Var.f324881h = 0;
            c2 c2Var = k2Var.f324882i;
            if (c2Var == null) {
                return false;
            }
            ah0.v.V(new x2((b3) c2Var));
            return false;
        }
        k2Var.f324881h = i16 + 1;
        String strA = ue.t.a();
        String strB = ue.t.b();
        int i17 = u21.i0.f369134h;
        u21.i0 i0Var = u21.h0.f369130a;
        if (com.tencent.mm.sdk.platformtools.a2.b(strA) && com.tencent.mm.sdk.platformtools.a2.b(strB)) {
            z16 = true;
        }
        i0Var.f(z16);
        return true;
    }
}
