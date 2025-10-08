package n10;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class l0 extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        vy4.a aVar = new vy4.a();
        aVar.fromXml(state.f217732e);
        return aVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        vy4.a model = (vy4.a) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        ((t75.l) ((t75.k) bv4.n0.c(t75.k.class))).Ca();
        in.c0 c0Var = new in.c0();
        vy4.a aVar2 = c0Var.f271138c;
        c0Var.f271138c = model;
        c0Var.c(aVar2, model);
        return c0Var.a(getActivity());
    }
}
