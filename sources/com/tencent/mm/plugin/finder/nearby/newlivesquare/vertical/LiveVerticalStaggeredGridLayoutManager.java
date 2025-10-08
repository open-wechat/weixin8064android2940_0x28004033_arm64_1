package com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical;

import android.view.View;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.plugin.finder.nest.FinderChildRecyclerView;
import com.tencent.mm.plugin.finder.nest.FinderParentRecyclerView;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/vertical/LiveVerticalStaggeredGridLayoutManager;", "Lcom/tencent/mm/plugin/finder/view/manager/FinderStaggeredGridLayoutManager;", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class LiveVerticalStaggeredGridLayoutManager extends FinderStaggeredGridLayoutManager {
    public final FinderParentRecyclerView F;
    public boolean G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveVerticalStaggeredGridLayoutManager(int i16, int i17, FinderParentRecyclerView parent) {
        super(i16, i17);
        o.g(parent, "parent");
        this.F = parent;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void addDisappearingView(View view) {
        try {
            super.addDisappearingView(view);
        } catch (Exception e16) {
            m2.e("LiveVerticalStaggeredGridLayoutManager", "addDisappearingView e", e16);
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically */
    public boolean getF116385r() {
        if (!this.G) {
            return super.getF116385r();
        }
        FinderParentRecyclerView finderParentRecyclerView = this.F;
        FinderChildRecyclerView finderChildRecyclerViewF1 = finderParentRecyclerView.f1();
        AtomicBoolean atomicBoolean = finderParentRecyclerView.f115302h2;
        atomicBoolean.get();
        if (finderChildRecyclerViewF1 != null) {
            finderChildRecyclerViewF1.f1();
        }
        String str = z.f182616a;
        return atomicBoolean.get() || finderChildRecyclerViewF1 == null || finderChildRecyclerViewF1.f1();
    }

    @Override // com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager, androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 w2Var, e3 e3Var) {
        try {
            super.onLayoutChildren(w2Var, e3Var);
        } catch (Exception e16) {
            m2.e("LiveVerticalStaggeredGridLayoutManager", "onLayoutChildren e", e16);
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager, androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 w2Var, e3 e3Var) {
        try {
            return super.scrollVerticallyBy(i16, w2Var, e3Var);
        } catch (Exception e16) {
            m2.e("LiveVerticalStaggeredGridLayoutManager", "scrollVerticallyBy e", e16);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        if (this.G) {
            return false;
        }
        return super.supportsPredictiveItemAnimations();
    }
}
