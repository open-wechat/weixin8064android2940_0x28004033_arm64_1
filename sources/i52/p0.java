package i52;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.l7;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderRecommendReasonFragment;
import com.tencent.mm.plugin.finder.feed.wp;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderRecommendReasonFragment f267105d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(FinderRecommendReasonFragment finderRecommendReasonFragment) {
        super(1);
        this.f267105d = finderRecommendReasonFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l7 it = (l7) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderRecommendReasonFragment finderRecommendReasonFragment = this.f267105d;
        wp wpVar = finderRecommendReasonFragment.f104304v;
        if (wpVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View view = wpVar.f101172t;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderRecommendReasonFragment$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderRecommendReasonLoader$FinderRecommendReasonResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderRecommendReasonFragment$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderRecommendReasonLoader$FinderRecommendReasonResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        wp wpVar2 = finderRecommendReasonFragment.f104304v;
        if (wpVar2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View view2 = wpVar2.f101172t;
        View viewFindViewById = view2 != null ? view2.findViewById(R.id.ilg) : null;
        if (viewFindViewById != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderRecommendReasonFragment$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderRecommendReasonLoader$FinderRecommendReasonResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderRecommendReasonFragment$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderRecommendReasonLoader$FinderRecommendReasonResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        wp wpVar3 = finderRecommendReasonFragment.f104304v;
        if (wpVar3 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View view3 = wpVar3.f101172t;
        View viewFindViewById2 = view3 != null ? view3.findViewById(R.id.ilh) : null;
        if (viewFindViewById2 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            View view4 = viewFindViewById2;
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderRecommendReasonFragment$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderRecommendReasonLoader$FinderRecommendReasonResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderRecommendReasonFragment$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderRecommendReasonLoader$FinderRecommendReasonResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
