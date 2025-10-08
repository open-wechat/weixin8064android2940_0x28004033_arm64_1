package com.tencent.mm.plugin.bizui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import androidx.recyclerview.widget.v2;
import com.tencent.mm.pluginsdk.ui.tools.l3;
import com.tencent.mm.pluginsdk.ui.tools.m3;

/* loaded from: classes7.dex */
public class StoryListView extends ListView implements m3 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f88489d;

    public StoryListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.m3
    public View D(int i16, int i17) {
        return getChildAt(i16 - i17);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.m3
    public ViewGroup d() {
        return this;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.m3
    public void f(t2 t2Var) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.m3
    public int getFirstCompletelyVisiblePosition() {
        return getFirstVisiblePosition();
    }

    public v2 getRecycledViewPool() {
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.m3
    public void h(l3 l3Var) {
        if (l3Var instanceof ListAdapter) {
            super.setAdapter((ListAdapter) l3Var);
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView
    public void layoutChildren() {
        if (this.f88489d) {
            return;
        }
        super.layoutChildren();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.m3
    public View p(int i16) {
        return findViewById(i16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.m3
    public l3 q() {
        ListAdapter adapter = super.getAdapter();
        if (adapter instanceof l3) {
            return (l3) adapter;
        }
        return null;
    }

    public void setBlockLayoutChildren(boolean z16) {
        this.f88489d = z16;
    }

    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.m3
    public int w(int i16, int i17) {
        return Math.max(i16, i17 - getFirstVisiblePosition());
    }
}
