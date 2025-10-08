package f45;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class l extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        ux4.d dVar = new ux4.d();
        dVar.fromXml(state.f217732e);
        return dVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        ux4.d model = (ux4.d) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        n25.m mVar = new n25.m();
        ux4.d dVar = mVar.f308486c;
        mVar.f308486c = model;
        mVar.c(dVar, model);
        return mVar.a(getActivity());
    }
}
