package qc2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f0 f335484d;

    public i(f0 f0Var) {
        this.f335484d = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveGiftPkgChooseView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f335484d.a(true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveGiftPkgChooseView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
