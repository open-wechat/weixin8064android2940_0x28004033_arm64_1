package wk2;

import android.view.View;
import java.util.ArrayList;
import wq4.xx3;
import wq4.yw3;

/* loaded from: classes3.dex */
public final class o3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b4 f393008d;

    /* renamed from: e */
    public final /* synthetic */ qd2.m0 f393009e;

    public o3(b4 b4Var, qd2.m0 m0Var) {
        this.f393008d = b4Var;
        this.f393009e = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setupPrehotConfigEntrance$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xx3 xx3Var = (xx3) this.f393009e.f335606v.getCustom(46);
        b4.n(this.f393008d, xx3Var != null ? (yw3) xx3Var.getCustom(3) : null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setupPrehotConfigEntrance$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
