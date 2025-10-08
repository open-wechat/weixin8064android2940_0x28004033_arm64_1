package q52;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u0 f333200d;

    public d0(u0 u0Var) {
        this.f333200d = u0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/helper/FinderOriginSheetHelper$initAnnounceView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.view.m mVar = this.f333200d.f333290i;
        if (mVar != null) {
            ep2.g gVar = mVar.f124592a;
            gVar.isShowing();
            if (gVar.isShowing()) {
                gVar.d();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/helper/FinderOriginSheetHelper$initAnnounceView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
