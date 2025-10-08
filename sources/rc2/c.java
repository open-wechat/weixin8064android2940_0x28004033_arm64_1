package rc2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f344162d;

    public c(f0 f0Var) {
        this.f344162d = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveAnchorPromoteView$addItemWidget$2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f0.R(this.f344162d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveAnchorPromoteView$addItemWidget$2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
