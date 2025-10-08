package f45;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class m extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        ux4.e eVar = new ux4.e();
        eVar.fromXml(state.f217732e);
        return eVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        ux4.e model = (ux4.e) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        n25.o oVar = new n25.o();
        ux4.e eVar = oVar.f308496c;
        oVar.f308496c = model;
        oVar.c(eVar, model);
        return oVar.a(getActivity());
    }
}
