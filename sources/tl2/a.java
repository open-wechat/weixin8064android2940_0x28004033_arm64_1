package tl2;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.q0;
import com.tencent.mm.plugin.finder.ui.fragment.FinderAllFeedGridFragment;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class a implements q0 {

    /* renamed from: a */
    public final /* synthetic */ FinderAllFeedGridFragment f365439a;

    public a(FinderAllFeedGridFragment finderAllFeedGridFragment) {
        this.f365439a = finderAllFeedGridFragment;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderAllFeedGridFragment finderAllFeedGridFragment = this.f365439a;
        com.tencent.mm.plugin.finder.feed.d dVar = finderAllFeedGridFragment.f121565x;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View viewP = dVar.p();
        if (viewP != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewP, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/fragment/FinderAllFeedGridFragment$initOnCreate$1$1", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewP.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewP, "com/tencent/mm/plugin/finder/ui/fragment/FinderAllFeedGridFragment$initOnCreate$1$1", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.plugin.finder.feed.d dVar2 = finderAllFeedGridFragment.f121565x;
            if (dVar2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView recyclerView = dVar2.getRecyclerView();
            if (recyclerView == null) {
                return;
            }
            recyclerView.setVisibility(0);
        }
    }
}
