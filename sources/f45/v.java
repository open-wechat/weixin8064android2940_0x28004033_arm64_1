package f45;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import n25.p0;

/* loaded from: classes7.dex */
public final class v extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        lz4.b bVar = new lz4.b();
        bVar.fromXml(state.f217732e);
        return bVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        lz4.b model = (lz4.b) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        p0 p0Var = new p0();
        lz4.b bVar = p0Var.f308506b;
        p0Var.f308506b = model;
        p0Var.c(bVar, model);
        return p0Var.a(getActivity());
    }
}
