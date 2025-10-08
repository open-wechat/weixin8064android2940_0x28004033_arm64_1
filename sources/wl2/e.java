package wl2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f393412d;

    public e(o oVar) {
        this.f393412d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f393412d;
        o.b(oVar);
        oVar.c();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
