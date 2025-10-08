package wk2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f392935d;

    public j0(m0 m0Var) {
        this.f392935d = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingAnchorManageHeaderHolder$update$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q0 q0Var = this.f392935d.f392964c;
        if (q0Var != null) {
            uk2.h1 h1Var = ((uk2.m) q0Var).f373781a;
            h1Var.d();
            if (h1Var.w()) {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).lb(2, 6, 0);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingAnchorManageHeaderHolder$update$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
