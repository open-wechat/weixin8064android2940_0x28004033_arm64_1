package com.tencent.mm.plugin.story.ui.layout;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/layout/IndicatorLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class IndicatorLayoutManager extends LinearLayoutManager {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndicatorLayoutManager(Context context, int i16, boolean z16) {
        super(context, i16, z16);
        o.g(context, "context");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 recycler, e3 state) {
        o.g(recycler, "recycler");
        o.g(state, "state");
        super.onLayoutChildren(recycler, state);
        m2.j("MicroMsg.IndicatorLayoutManager", "onLayoutChildren: " + getItemCount() + ' ' + getChildCount(), null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, w2 w2Var, e3 e3Var) {
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i16, w2Var, e3Var);
        m2.j("MicroMsg.IndicatorLayoutManager", "scrollHorizontallyBy: " + getItemCount() + ' ' + getChildCount(), null);
        return iScrollHorizontallyBy;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i16) {
        int iT = t();
        int iX = x();
        if (i16 - iT < 2) {
            super.scrollToPosition(i16 - 2);
        } else if (iX - i16 < 2) {
            super.scrollToPosition(i16 + 2);
        }
    }
}
