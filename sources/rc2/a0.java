package rc2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f344145d;

    public a0(f0 f0Var) {
        this.f344145d = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveAnchorPromoteView$register$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f0.R(this.f344145d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveAnchorPromoteView$register$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
