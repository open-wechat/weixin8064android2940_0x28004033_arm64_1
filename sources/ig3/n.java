package ig3;

import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.plugin.profile.ui.tab.list.BizProfileTabMsgFragment;
import com.tencent.mm.plugin.profile.ui.tab.view.GradientBackgroundRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class n implements ng3.n {

    /* renamed from: a */
    public final /* synthetic */ BizProfileTabMsgFragment f269985a;

    public n(BizProfileTabMsgFragment bizProfileTabMsgFragment) {
        this.f269985a = bizProfileTabMsgFragment;
    }

    @Override // ng3.n
    public void a() {
        AppBarLayout appBarLayout;
        BizProfileTabMsgFragment bizProfileTabMsgFragment = this.f269985a;
        com.tencent.mm.plugin.profile.ui.tab.v vVar = bizProfileTabMsgFragment.f145267f;
        if (vVar != null && (appBarLayout = vVar.F) != null) {
            appBarLayout.d(true, true, true);
        }
        GradientBackgroundRecyclerView gradientBackgroundRecyclerViewS = bizProfileTabMsgFragment.S();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(gradientBackgroundRecyclerViewS, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabMsgFragment$onCreateView$1", "onScrollToTop", "()V", "Undefined", "scrollToPosition", "(I)V");
        gradientBackgroundRecyclerViewS.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(gradientBackgroundRecyclerViewS, "com/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabMsgFragment$onCreateView$1", "onScrollToTop", "()V", "Undefined", "scrollToPosition", "(I)V");
    }
}
