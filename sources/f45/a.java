package f45;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;

/* loaded from: classes7.dex */
public final class a extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        dx4.a aVar = new dx4.a();
        aVar.fromXml(state.f217732e);
        return aVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        dx4.a model = (dx4.a) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        ((t75.l) ((t75.k) n0.c(t75.k.class))).Ca();
        in.b bVar = new in.b();
        dx4.a aVar2 = bVar.f271129b;
        bVar.f271129b = model;
        bVar.c(aVar2, model);
        return bVar.a(getActivity());
    }
}
