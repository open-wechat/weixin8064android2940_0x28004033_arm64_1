package y62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class al implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ fl f430242d;

    public al(fl flVar) {
        this.f430242d = flVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveMilestoneLotteryMainController$showMainPage$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f430242d.N3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveMilestoneLotteryMainController$showMainPage$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
