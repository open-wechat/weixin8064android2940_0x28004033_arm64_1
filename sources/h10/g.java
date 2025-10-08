package h10;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class g extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        o.g(state, "state");
        o.g(initAction, "initAction");
        ex4.a aVar = new ex4.a();
        aVar.fromXml(state.f217732e);
        return aVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        ex4.a cardViewModel = (ex4.a) aVar;
        o.g(cardViewModel, "cardViewModel");
        n25.b bVar = new n25.b();
        ex4.a aVar2 = bVar.f308424c;
        bVar.f308424c = cardViewModel;
        bVar.c(aVar2, cardViewModel);
        return bVar.a(getActivity());
    }
}
