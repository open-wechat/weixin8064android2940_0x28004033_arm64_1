package kg2;

import android.view.View;
import com.tencent.mm.plugin.finder.nearby.live.square.find.FinderLiveFindPageFragment;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveFindPageFragment f289161d;

    public b(FinderLiveFindPageFragment finderLiveFindPageFragment) {
        this.f289161d = finderLiveFindPageFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/live/square/find/FinderLiveFindPageFragment$onCreateView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        FinderLiveFindPageFragment finderLiveFindPageFragment = this.f289161d;
        if (jCurrentTimeMillis - finderLiveFindPageFragment.f114593s < 300) {
            finderLiveFindPageFragment.e0();
        }
        finderLiveFindPageFragment.f114593s = jCurrentTimeMillis;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/live/square/find/FinderLiveFindPageFragment$onCreateView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
