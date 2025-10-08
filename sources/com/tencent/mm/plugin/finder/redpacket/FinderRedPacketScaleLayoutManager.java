package com.tencent.mm.plugin.finder.redpacket;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/redpacket/FinderRedPacketScaleLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "plugin-finder-publish_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FinderRedPacketScaleLayoutManager extends LinearLayoutManager {
    public final void W() {
        float width = getWidth() / 2.0f;
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt != null) {
                float fAbs = 1 - ((Math.abs(width - ((getDecoratedLeft(childAt) + getDecoratedRight(childAt)) / 2.0f)) * 0.12f) / width);
                childAt.setScaleX(fAbs);
                childAt.setScaleY(fAbs);
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 w2Var, e3 e3Var) {
        super.onLayoutChildren(w2Var, e3Var);
        W();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, w2 w2Var, e3 e3Var) {
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i16, w2Var, e3Var);
        W();
        return iScrollHorizontallyBy;
    }
}
