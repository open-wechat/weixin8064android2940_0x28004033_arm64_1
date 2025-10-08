package wl2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f393420d;

    public m(o oVar) {
        this.f393420d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget$8$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o.a(this.f393420d, 0);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/sharerel/WxaAdFeedbackWidget$8$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
