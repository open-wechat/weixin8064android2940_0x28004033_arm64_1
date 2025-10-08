package f45;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class g extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        bx4.a aVar = new bx4.a();
        aVar.fromXml(state.f217732e);
        return aVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        bx4.a model = (bx4.a) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        n25.d dVar = new n25.d();
        bx4.a aVar2 = dVar.f308434c;
        dVar.f308434c = model;
        dVar.c(aVar2, model);
        return dVar.a(getActivity());
    }
}
