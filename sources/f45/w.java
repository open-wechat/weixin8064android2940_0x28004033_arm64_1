package f45;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import n25.r0;

/* loaded from: classes7.dex */
public final class w extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        lz4.c cVar = new lz4.c();
        cVar.fromXml(state.f217732e);
        return cVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) throws Exception {
        lz4.c model = (lz4.c) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        r0 r0Var = new r0();
        lz4.c cVar = r0Var.f308514b;
        r0Var.f308514b = model;
        r0Var.c(cVar, model);
        return r0Var.a(getActivity());
    }
}
