package f45;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import n25.g0;

/* loaded from: classes7.dex */
public final class t extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        sx4.c cVar = new sx4.c();
        cVar.fromXml(state.f217732e);
        return cVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        sx4.c model = (sx4.c) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        g0 g0Var = new g0();
        sx4.c cVar = g0Var.f308453c;
        g0Var.f308453c = model;
        g0Var.c(cVar, model);
        return g0Var.a(getActivity());
    }
}
