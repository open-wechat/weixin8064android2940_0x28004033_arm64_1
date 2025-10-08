package f45;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class o extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        ux4.g gVar = new ux4.g();
        gVar.fromXml(state.f217732e);
        return gVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        ux4.g model = (ux4.g) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        n25.u uVar = new n25.u();
        ux4.g gVar = uVar.f308524b;
        uVar.f308524b = model;
        uVar.c(gVar, model);
        return uVar.a(getActivity());
    }
}
