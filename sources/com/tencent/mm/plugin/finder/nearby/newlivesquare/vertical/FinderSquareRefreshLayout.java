package com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.plugin.finder.nest.FinderChildRecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/vertical/FinderSquareRefreshLayout;", "Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/vertical/FinderFixedRefreshLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderSquareRefreshLayout extends FinderFixedRefreshLayout {
    public LiveVerticalParentRecyclerView L;

    public FinderSquareRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.view.refreshLayout.WxRefreshLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.L == null) {
            int childCount = getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = getChildAt(i16);
                if (childAt instanceof LiveVerticalParentRecyclerView) {
                    this.L = (LiveVerticalParentRecyclerView) childAt;
                    return;
                }
            }
        }
    }

    @Override // com.tencent.mm.view.refreshLayout.WxRefreshLayout
    public boolean q() {
        LiveVerticalParentRecyclerView liveVerticalParentRecyclerView = this.L;
        if (liveVerticalParentRecyclerView == null) {
            return false;
        }
        FinderChildRecyclerView finderChildRecyclerViewF1 = liveVerticalParentRecyclerView.f1();
        return !((finderChildRecyclerViewF1 != null && !finderChildRecyclerViewF1.f1()) ^ true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderSquareRefreshLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(attrs, "attrs");
    }
}
