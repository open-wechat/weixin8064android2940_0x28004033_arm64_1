package ce2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f23202d;

    public i(t tVar) {
        this.f23202d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC$initLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f23202d;
        tVar.getClass();
        Object objM = j1.u().d().m(y2.USERINFO_FINDER_LIVE_CHARGE_ANCHOR_LICENSE_BOOLEAN_SYNC, Boolean.FALSE);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) objM).booleanValue()) {
            tVar.E3();
        } else {
            ek2.d dVar = new ek2.d(tVar.getContext(), true, false, 0L);
            String string = dVar.getContext().getResources().getString(R.string.d9m);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = dVar.getContext().getResources().getString(R.string.d9h);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            dVar.b(false, string, string2, new n(tVar));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC$initLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
