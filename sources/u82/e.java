package u82;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f371450d;

    public e(g gVar) {
        this.f371450d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/ktv/panel/FinderLiveKTVCloseTipsPanel$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = this.f371450d;
        g.w(gVar, 2);
        gVar.a();
        gVar.f371453i.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/ktv/panel/FinderLiveKTVCloseTipsPanel$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
