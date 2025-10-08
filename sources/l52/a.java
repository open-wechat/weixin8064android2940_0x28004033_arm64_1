package l52;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f295857d;

    public a(q qVar) {
        this.f295857d = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/floatball/BaseFinderMiniViewHelper$addLiveMiniView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        q qVar = this.f295857d;
        if (jCurrentTimeMillis - qVar.f295945p <= 1000) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/floatball/BaseFinderMiniViewHelper$addLiveMiniView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        qVar.f295945p = jCurrentTimeMillis;
        qVar.l2().onClick(view);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/floatball/BaseFinderMiniViewHelper$addLiveMiniView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
