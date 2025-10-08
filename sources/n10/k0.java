package n10;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class k0 extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        ky4.b bVar = new ky4.b();
        bVar.fromXml(state.f217732e);
        return bVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        ky4.b model = (ky4.b) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        n25.e0 e0Var = new n25.e0();
        ky4.b bVar = e0Var.f308440b;
        e0Var.f308440b = model;
        e0Var.c(bVar, model);
        return e0Var.a(getActivity());
    }
}
