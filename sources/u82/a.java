package u82;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c f371441d;

    public a(c cVar) {
        this.f371441d = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/ktv/panel/FinderLiveKTVCloseLinkTipsPanel$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c cVar = this.f371441d;
        c.w(cVar, 1);
        cVar.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/ktv/panel/FinderLiveKTVCloseLinkTipsPanel$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
