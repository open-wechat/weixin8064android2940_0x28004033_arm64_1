package wk2;

import android.view.View;
import java.util.ArrayList;
import wq4.vm3;
import wq4.yw3;

/* loaded from: classes3.dex */
public final class l3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b4 f392957d;

    /* renamed from: e */
    public final /* synthetic */ vm3 f392958e;

    public l3(b4 b4Var, vm3 vm3Var) {
        this.f392957d = b4Var;
        this.f392958e = vm3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setupPrehotBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b4.n(this.f392957d, (yw3) this.f392958e.getCustom(7));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setupPrehotBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
