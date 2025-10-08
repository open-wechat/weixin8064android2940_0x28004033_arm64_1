package i52;

import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderRecommendReasonFragment;
import com.tencent.mm.plugin.finder.feed.wp;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class o0 implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a */
    public final /* synthetic */ FinderRecommendReasonFragment f267100a;

    public o0(FinderRecommendReasonFragment finderRecommendReasonFragment) {
        this.f267100a = finderRecommendReasonFragment;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderRecommendReasonFragment finderRecommendReasonFragment = this.f267100a;
        wp wpVar = finderRecommendReasonFragment.f104304v;
        if (wpVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View viewP = wpVar.p();
        if (viewP != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewP, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderRecommendReasonFragment$initOnCreate$1$1", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewP.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewP, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderRecommendReasonFragment$initOnCreate$1$1", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            wp wpVar2 = finderRecommendReasonFragment.f104304v;
            if (wpVar2 != null) {
                wpVar2.getRecyclerView().setVisibility(0);
            } else {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
        }
    }
}
