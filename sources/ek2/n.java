package ek2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f221920d;

    public n(t tVar) {
        this.f221920d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/replay/widget/FinderLiveReplayMiniView$miniWindowCloseClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f221920d;
        tVar.f221927e.c(xb5.o.f422295d);
        tVar.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/replay/widget/FinderLiveReplayMiniView$miniWindowCloseClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
