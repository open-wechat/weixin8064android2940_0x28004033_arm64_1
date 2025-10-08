package wk2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f392954d;

    public l0(m0 m0Var) {
        this.f392954d = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        x72.l lVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingAnchorManageHeaderHolder$update$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q0 q0Var = this.f392954d.f392964c;
        if (q0Var != null) {
            uk2.h1 h1Var = ((uk2.m) q0Var).f373781a;
            h1Var.t();
            com.tencent.mm.plugin.finder.live.plugin.i iVar = h1Var.f373700h;
            if (iVar != null && (lVar = (x72.l) iVar.T0(x72.l.class)) != null) {
                ld2.u.d(lVar, null, null, new x72.k(lVar, null), 3, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingAnchorManageHeaderHolder$update$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
