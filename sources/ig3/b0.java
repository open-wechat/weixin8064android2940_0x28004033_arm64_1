package ig3;

import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.plugin.profile.ui.tab.list.BizProfileTabVideoFragment;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class b0 implements ng3.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BizProfileTabVideoFragment f269919a;

    public b0(BizProfileTabVideoFragment bizProfileTabVideoFragment) {
        this.f269919a = bizProfileTabVideoFragment;
    }

    @Override // ng3.n
    public void a() {
        AppBarLayout appBarLayout;
        BizProfileTabVideoFragment bizProfileTabVideoFragment = this.f269919a;
        com.tencent.mm.plugin.profile.ui.tab.v vVar = bizProfileTabVideoFragment.f145267f;
        if (vVar != null && (appBarLayout = vVar.F) != null) {
            appBarLayout.d(true, true, true);
        }
        BizProfileRecyclerView bizProfileRecyclerViewS = bizProfileTabVideoFragment.S();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(bizProfileRecyclerViewS, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabVideoFragment$onCreateView$1", "onScrollToTop", "()V", "Undefined", "scrollToPosition", "(I)V");
        bizProfileRecyclerViewS.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(bizProfileRecyclerViewS, "com/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabVideoFragment$onCreateView$1", "onScrollToTop", "()V", "Undefined", "scrollToPosition", "(I)V");
    }
}
