package com.tencent.mm.view.layoutmanager;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/view/layoutmanager/Flip3DLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class Flip3DLayoutManager extends LinearLayoutManager {

    /* renamed from: v, reason: collision with root package name */
    public final boolean f200257v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f200258w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Flip3DLayoutManager(Context context, int i16, boolean z16) {
        super(context, i16, z16);
        o.g(context, "context");
        this.f200257v = true;
        this.f200258w = true;
    }

    public final void W() {
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt != null) {
                float width = getWidth() / 2.0f;
                float left = ((((childAt.getLeft() + childAt.getRight()) / 2) - width) / getWidth()) * 45.0f;
                childAt.setPivotX(width);
                childAt.setPivotY(getHeight() / 2.0f);
                if (left < 0.0f) {
                    childAt.setPivotX(getWidth());
                } else {
                    childAt.setPivotX(0.0f);
                }
                childAt.setRotationY(left);
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollHorizontally */
    public boolean getF92972n() {
        return super.getF92972n() && this.f200258w;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically */
    public boolean getF116385r() {
        return super.getF116385r() && this.f200257v;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(e3 e3Var) {
        super.onLayoutCompleted(e3Var);
        W();
        m2.j("MicroMsg.Flip3DLayoutManager", "onLayoutCompleted childCount:" + getChildCount(), null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, w2 recycler, e3 state) {
        o.g(recycler, "recycler");
        o.g(state, "state");
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i16, recycler, state);
        W();
        m2.j("MicroMsg.Flip3DLayoutManager", "scrollHorizontallyBy childCount:" + getChildCount() + ", dx:" + i16, null);
        return iScrollHorizontallyBy;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i16) {
        super.scrollToPosition(i16);
        m2.j("MicroMsg.Flip3DLayoutManager", "scrollToPosition childCount:" + getChildCount() + ", position:" + i16, null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        super.smoothScrollToPosition(recyclerView, e3Var, i16);
        m2.j("MicroMsg.Flip3DLayoutManager", "smoothScrollToPosition childCount:" + getChildCount() + ", position:" + i16, null);
    }
}
