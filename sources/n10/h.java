package n10;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class h extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        ey4.a aVar = new ey4.a();
        aVar.fromXml(state.f217732e);
        return aVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) throws Throwable {
        ey4.a model = (ey4.a) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        ((t75.l) ((t75.k) bv4.n0.c(t75.k.class))).Ca();
        in.y yVar = new in.y();
        ey4.a aVar2 = yVar.f271204c;
        yVar.f271204c = model;
        yVar.c(aVar2, model);
        return yVar.a(getActivity());
    }
}
