package f45;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import n25.k0;

/* loaded from: classes7.dex */
public final class x extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        oz4.a aVar = new oz4.a();
        aVar.fromXml(state.f217732e);
        return aVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        oz4.a model = (oz4.a) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        k0 k0Var = new k0();
        oz4.a aVar2 = k0Var.f308478c;
        k0Var.f308478c = model;
        k0Var.c(aVar2, model);
        return k0Var.a(getActivity());
    }
}
