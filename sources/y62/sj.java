package y62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class sj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wj f431712d;

    public sj(wj wjVar) {
        this.f431712d = wjVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveHonorVisitorGuideController$realShowCard$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f431712d.N3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveHonorVisitorGuideController$realShowCard$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
