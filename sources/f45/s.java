package f45;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import n25.c0;

/* loaded from: classes7.dex */
public final class s extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        iy4.a aVar = new iy4.a();
        aVar.fromXml(state.f217732e);
        return aVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        iy4.a model = (iy4.a) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        c0 c0Var = new c0();
        iy4.a aVar2 = c0Var.f308431c;
        c0Var.f308431c = model;
        c0Var.c(aVar2, model);
        return c0Var.a(getActivity());
    }
}
