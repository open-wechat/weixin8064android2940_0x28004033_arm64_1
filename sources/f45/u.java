package f45;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import n25.n0;

/* loaded from: classes7.dex */
public final class u extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        lz4.a aVar = new lz4.a();
        aVar.fromXml(state.f217732e);
        return aVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        lz4.a model = (lz4.a) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        n0 n0Var = new n0();
        lz4.a aVar2 = n0Var.f308493b;
        n0Var.f308493b = model;
        n0Var.c(aVar2, model);
        return n0Var.a(getActivity());
    }
}
