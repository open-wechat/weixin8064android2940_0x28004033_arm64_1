package u82;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f371451d;

    public f(g gVar) {
        this.f371451d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/ktv/panel/FinderLiveKTVCloseTipsPanel$initContentView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = this.f371451d;
        g.w(gVar, 3);
        gVar.a();
        gVar.f371454m.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/ktv/panel/FinderLiveKTVCloseTipsPanel$initContentView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
