package sf2;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class q0 implements s0 {
    @Override // sf2.s0
    public boolean a(RecyclerView recyclerView, int i16) {
        View viewFindViewByPosition;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null || (viewFindViewByPosition = linearLayoutManager.findViewByPosition(i16)) == null) {
            return false;
        }
        androidx.recyclerview.widget.h3 h3VarV0 = recyclerView.v0(viewFindViewByPosition);
        c75.s0 s0Var = h3VarV0 instanceof c75.s0 ? (c75.s0) h3VarV0 : null;
        com.tencent.mm.plugin.finder.feed.model.internal.r0 r0Var = s0Var != null ? (j5) s0Var.f20435i : null;
        if (!(r0Var instanceof j5)) {
            r0Var = null;
        }
        BaseFinderFeed baseFinderFeed = r0Var instanceof BaseFinderFeed ? (BaseFinderFeed) r0Var : null;
        return baseFinderFeed != null && baseFinderFeed.h() == 4;
    }
}
