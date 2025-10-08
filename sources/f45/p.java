package f45;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class p extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        ux4.h hVar = new ux4.h();
        hVar.fromXml(state.f217732e);
        return hVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        ux4.h model = (ux4.h) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        n25.w wVar = new n25.w();
        ux4.h hVar = wVar.f308531c;
        wVar.f308531c = model;
        wVar.c(hVar, model);
        return wVar.a(getActivity());
    }
}
