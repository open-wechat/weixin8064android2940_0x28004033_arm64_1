package n10;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class n0 extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        kz4.a aVar = new kz4.a();
        aVar.fromXml(state.f217732e);
        return aVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        kz4.a model = (kz4.a) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        ((t75.l) ((t75.k) bv4.n0.c(t75.k.class))).Ca();
        in.e0 e0Var = new in.e0();
        kz4.a aVar2 = e0Var.f271145b;
        e0Var.f271145b = model;
        e0Var.c(aVar2, model);
        return e0Var.a(getActivity());
    }
}
