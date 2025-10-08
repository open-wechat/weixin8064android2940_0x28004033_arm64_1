package tl2;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.feed.jd;
import com.tencent.mm.plugin.finder.feed.model.internal.q0;
import com.tencent.mm.plugin.finder.ui.fragment.FinderLikeFeedGridFragment;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class t implements q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLikeFeedGridFragment f365469a;

    public t(FinderLikeFeedGridFragment finderLikeFeedGridFragment) {
        this.f365469a = finderLikeFeedGridFragment;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderLikeFeedGridFragment finderLikeFeedGridFragment = this.f365469a;
        jd jdVar = finderLikeFeedGridFragment.f121588v;
        if (jdVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View viewP = jdVar.p();
        if (viewP != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewP, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/fragment/FinderLikeFeedGridFragment$initOnCreate$1$1", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewP.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewP, "com/tencent/mm/plugin/finder/ui/fragment/FinderLikeFeedGridFragment$initOnCreate$1$1", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            jd jdVar2 = finderLikeFeedGridFragment.f121588v;
            if (jdVar2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView recyclerView = jdVar2.getRecyclerView();
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
            }
            new FeedUpdateEvent().e();
        }
    }
}
