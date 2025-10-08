package f45;

import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class h extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        ux4.a aVar = new ux4.a();
        aVar.fromXml(state.f217732e);
        return aVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) throws Resources.NotFoundException {
        ux4.a model = (ux4.a) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        n25.i iVar = new n25.i();
        ux4.a aVar2 = iVar.f308462c;
        iVar.f308462c = model;
        iVar.c(aVar2, model);
        return iVar.a(getActivity());
    }
}
