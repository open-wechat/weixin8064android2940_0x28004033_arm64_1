package ei2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f221563d;

    public m(p pVar) {
        this.f221563d = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLivePlayTogetherBottomBarUIC$showBottomBar$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p pVar = this.f221563d;
        kotlinx.coroutines.l.d(pVar.getLifecycleScope(), null, null, new l(pVar, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLivePlayTogetherBottomBarUIC$showBottomBar$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
