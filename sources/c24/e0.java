package c24;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ boolean f19136d;

    /* renamed from: e */
    public final /* synthetic */ q0 f19137e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(boolean z16, q0 q0Var) {
        super(0);
        this.f19136d = z16;
        this.f19137e = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        q0 q0Var = this.f19137e;
        boolean z16 = this.f19136d;
        if (z16) {
            int size = q0Var.f19218i.size();
            int i16 = q0Var.f19220n;
            if (i16 >= 0 && i16 < size) {
                ArrayList arrayList = q0Var.f19218i;
                arrayList.remove(i16);
                h hVar = q0Var.f19215f;
                ((j24.a1) hVar).h(0, arrayList);
                ((j24.a1) hVar).f(0, q0Var.f19220n, 1);
                ((j24.a1) hVar).d();
            }
        }
        ((j24.a1) q0Var.f19215f).b(z16);
        q0Var.f19220n = -1;
        return oh5.f0.f319900a;
    }
}
