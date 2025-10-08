package f45;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class n extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        ux4.f fVar = new ux4.f();
        fVar.fromXml(state.f217732e);
        return fVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        ux4.f model = (ux4.f) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        n25.r rVar = new n25.r();
        ux4.f fVar = rVar.f308512b;
        rVar.f308512b = model;
        rVar.c(fVar, model);
        return rVar.a(getActivity());
    }
}
