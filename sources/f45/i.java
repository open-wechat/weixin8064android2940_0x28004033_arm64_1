package f45;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class i extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        ux4.b bVar = new ux4.b();
        bVar.fromXml(state.f217732e);
        return bVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        ux4.b model = (ux4.b) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        n25.k kVar = new n25.k();
        ux4.b bVar = kVar.f308475b;
        kVar.f308475b = model;
        kVar.c(bVar, model);
        return kVar.a(getActivity());
    }
}
