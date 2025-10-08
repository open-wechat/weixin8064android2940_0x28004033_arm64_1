package wl2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f393421d;

    public n(o oVar) {
        this.f393421d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget$9$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o.a(this.f393421d, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget$9$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
