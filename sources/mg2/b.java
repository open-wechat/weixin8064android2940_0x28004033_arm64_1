package mg2;

import android.view.View;
import com.tencent.mm.plugin.finder.nearby.live.square.operation.FinderLiveOperationFragment;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveOperationFragment f304879d;

    public b(FinderLiveOperationFragment finderLiveOperationFragment) {
        this.f304879d = finderLiveOperationFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/live/square/operation/FinderLiveOperationFragment$onCreateView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        FinderLiveOperationFragment finderLiveOperationFragment = this.f304879d;
        if (jCurrentTimeMillis - finderLiveOperationFragment.f114603u < 300) {
            finderLiveOperationFragment.e0();
        }
        finderLiveOperationFragment.f114603u = jCurrentTimeMillis;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/live/square/operation/FinderLiveOperationFragment$onCreateView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
