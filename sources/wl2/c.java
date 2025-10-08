package wl2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f393410d;

    public c(o oVar) {
        this.f393410d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget$10$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o.a(this.f393410d, 2);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget$10$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
