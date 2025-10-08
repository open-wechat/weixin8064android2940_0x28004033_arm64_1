package c24;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q0 f19155d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(q0 q0Var) {
        super(0);
        this.f19155d = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        q0 q0Var = this.f19155d;
        int size = q0Var.f19218i.size();
        int i16 = q0Var.f19221o;
        if (i16 >= 0 && i16 < size) {
            ArrayList arrayList = q0Var.f19218i;
            arrayList.remove(i16);
            h hVar = q0Var.f19215f;
            ((j24.a1) hVar).h(0, arrayList);
            ((j24.a1) hVar).f(0, q0Var.f19221o, 1);
            ((j24.a1) hVar).d();
        }
        q0Var.f19221o = -1;
        return oh5.f0.f319900a;
    }
}
