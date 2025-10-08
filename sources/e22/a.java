package e22;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b f218012d;

    public a(b bVar) {
        this.f218012d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/handler/FinderActivityInvalidHandler$initInvalidView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b bVar = this.f218012d;
        if (!bVar.f218013a.isFinishing()) {
            bVar.f218013a.finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/handler/FinderActivityInvalidHandler$initInvalidView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
