package ja2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f278876d;

    public m(di5.l lVar) {
        this.f278876d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget$setBattleBarOnClickListener$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f278876d.invoke(Boolean.TRUE);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget$setBattleBarOnClickListener$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
