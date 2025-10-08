package f45;

import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import n25.z;

/* loaded from: classes7.dex */
public final class q extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        by4.a aVar = new by4.a();
        aVar.fromXml(state.f217732e);
        return aVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) throws Resources.NotFoundException {
        by4.a cardViewModel = (by4.a) aVar;
        kotlin.jvm.internal.o.g(cardViewModel, "cardViewModel");
        z zVar = new z();
        by4.a aVar2 = zVar.f308538b;
        zVar.f308538b = cardViewModel;
        zVar.c(aVar2, cardViewModel);
        return zVar.a(getActivity());
    }
}
