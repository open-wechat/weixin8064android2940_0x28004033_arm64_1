package f45;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class f extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        ty4.a aVar = new ty4.a();
        aVar.fromXml(state.f217732e);
        return aVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        ty4.a cardViewModel = (ty4.a) aVar;
        kotlin.jvm.internal.o.g(cardViewModel, "cardViewModel");
        n25.c cVar = new n25.c();
        ty4.a aVar2 = cVar.f308428b;
        cVar.f308428b = cardViewModel;
        cVar.c(aVar2, cardViewModel);
        return cVar.a(getActivity());
    }
}
