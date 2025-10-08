package n10;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class b extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        tx4.a aVar = new tx4.a();
        aVar.fromXml(state.f217732e);
        aVar.set(aVar.f25376d + 6, Boolean.valueOf(!((Boolean) ((oh5.n) this.f285552g).getValue()).booleanValue()));
        return aVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        tx4.a model = (tx4.a) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        n25.f fVar = new n25.f();
        tx4.a aVar2 = fVar.f308443c;
        fVar.f308443c = model;
        fVar.c(aVar2, model);
        return fVar.a(getActivity());
    }
}
