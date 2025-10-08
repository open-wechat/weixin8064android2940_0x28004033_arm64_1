package ke2;

import java.util.ArrayList;
import java.util.List;
import od2.d7;

/* loaded from: classes9.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d0 f288837d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d0 d0Var) {
        super(0);
        this.f288837d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        d7 d7Var = this.f288837d.f288846f;
        if (d7Var == null) {
            kotlin.jvm.internal.o.o("rvAdapter");
            throw null;
        }
        List list = d7Var.f318090s;
        ph5.h0.D(list);
        d7Var.notifyItemRemoved(((ArrayList) list).size());
        return oh5.f0.f319900a;
    }
}
