package wk2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class n3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b4 f392996d;

    /* renamed from: e */
    public final /* synthetic */ tb2.e f392997e;

    /* renamed from: f */
    public final /* synthetic */ qd2.m0 f392998f;

    public n3(b4 b4Var, tb2.e eVar, qd2.m0 m0Var) {
        this.f392996d = b4Var;
        this.f392997e = eVar;
        this.f392998f = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setupPrehotBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b4 b4Var = this.f392996d;
        kotlinx.coroutines.x0 x0Var = b4Var.f20430d;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new m3(b4Var, this.f392997e, this.f392998f, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setupPrehotBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
