package com.tencent.mm.plugin.story.ui.layout;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/layout/GalleryLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class GalleryLayoutManager extends LinearLayoutManager {
    public boolean A;

    /* renamed from: v */
    public int f161987v;

    /* renamed from: w */
    public boolean f161988w;

    /* renamed from: x */
    public int f161989x;

    /* renamed from: y */
    public p f161990y;

    /* renamed from: z */
    public p f161991z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryLayoutManager(Context context, int i16) {
        super(context, i16, false);
        o.g(context, "context");
        this.f161989x = -1;
        this.A = true;
    }

    public final void W(boolean z16) {
        int i16 = 0;
        if (getChildCount() != 1) {
            if (super.getF92972n()) {
                int width = getWidth() / 2;
                int childCount = getChildCount();
                while (i16 < childCount) {
                    View childAt = getChildAt(i16);
                    o.d(childAt);
                    int left = childAt.getLeft();
                    View childAt2 = getChildAt(i16);
                    o.d(childAt2);
                    if ((left + childAt2.getRight()) / 2 == width) {
                        break;
                    } else {
                        i16++;
                    }
                }
                i16 = -1;
            } else {
                int height = getHeight() / 2;
                int childCount2 = getChildCount();
                while (i16 < childCount2) {
                    View childAt3 = getChildAt(i16);
                    o.d(childAt3);
                    int top = childAt3.getTop();
                    View childAt4 = getChildAt(i16);
                    o.d(childAt4);
                    if ((top + childAt4.getBottom()) / 2 == height) {
                        break;
                    } else {
                        i16++;
                    }
                }
                i16 = -1;
            }
        }
        if (i16 >= 0) {
            View childAt5 = getChildAt(i16);
            o.d(childAt5);
            int position = getPosition(childAt5);
            if (position != this.f161989x || z16) {
                this.f161989x = position;
                p pVar = this.f161990y;
                if (pVar != null) {
                    pVar.invoke(Integer.valueOf(position), childAt5);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollHorizontally */
    public boolean getF92972n() {
        return this.A && super.getF92972n();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically */
    public boolean getF116385r() {
        return this.A && getItemCount() > 1 && super.getF116385r();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i16, int i17) {
        o.g(recyclerView, "recyclerView");
        super.onItemsAdded(recyclerView, i16, i17);
        int i18 = this.f161989x;
        if (i18 < i16 || i18 >= i16 + i17) {
            return;
        }
        this.f161988w = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        o.g(recyclerView, "recyclerView");
        m2.j("MicroMsg.GalleryLayoutManager", "LogStory: onItemsChanged", null);
        this.f161988w = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i16, int i17) {
        o.g(recyclerView, "recyclerView");
        m2.j("MicroMsg.GalleryLayoutManager", "LogStory: onItemsRemoved " + i16 + ", " + i17, null);
        super.onItemsRemoved(recyclerView, i16, i17);
        int i18 = this.f161989x;
        if (i18 < i16 || i18 >= i16 + i17) {
            return;
        }
        this.f161988w = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i16, int i17) {
        o.g(recyclerView, "recyclerView");
        m2.j("MicroMsg.GalleryLayoutManager", "LogStory: onItemsUpdated " + i16 + ", " + i17, null);
        super.onItemsUpdated(recyclerView, i16, i17);
        int i18 = this.f161989x;
        if (i18 < i16 || i18 >= i16 + i17) {
            return;
        }
        this.f161988w = true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(e3 e3Var) {
        m2.j("MicroMsg.GalleryLayoutManager", "LogStory: onLayoutCompleted", null);
        super.onLayoutCompleted(e3Var);
        W(this.f161988w);
        this.f161988w = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i16) {
        m2.j("MicroMsg.GalleryLayoutManager", "LogStory: onScrollStateChanged " + i16, null);
        super.onScrollStateChanged(i16);
        this.f161987v = i16;
        if (i16 == 0) {
            W(false);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, w2 recycler, e3 state) {
        o.g(recycler, "recycler");
        o.g(state, "state");
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i16, recycler, state);
        if ((i16 + 1 <= iScrollHorizontallyBy && iScrollHorizontallyBy < 0) && this.f161987v == 1) {
            View childAt = getChildAt(0);
            ViewParent parent = childAt != null ? childAt.getParent() : null;
            RecyclerView recyclerView = parent instanceof RecyclerView ? (RecyclerView) parent : null;
            m2.j("MicroMsg.GalleryLayoutManager", "horizontal Drag to end, " + i16 + ' ' + iScrollHorizontallyBy + ", " + recyclerView, null);
            if (recyclerView != null) {
                recyclerView.e1();
            }
        }
        return iScrollHorizontallyBy;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i16) {
        StringBuilder sb6 = new StringBuilder("LogStory: scrollToPosition ");
        sb6.append(i16);
        sb6.append(' ');
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.GalleryLayoutManager", sb6.toString(), null);
        super.scrollToPosition(i16);
        p pVar = this.f161991z;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(i16), Float.valueOf(0.0f));
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 recycler, e3 state) {
        int decoratedLeft;
        int decoratedMeasuredWidth;
        float f16;
        int position;
        o.g(recycler, "recycler");
        o.g(state, "state");
        int iScrollVerticallyBy = super.scrollVerticallyBy(i16, recycler, state);
        m2.j("MicroMsg.GalleryLayoutManager", "LogStory: vertical " + i16 + ' ' + iScrollVerticallyBy, null);
        if ((i16 + 1 <= iScrollVerticallyBy && iScrollVerticallyBy < 0) && this.f161987v == 1) {
            View childAt = getChildAt(0);
            ViewParent parent = childAt != null ? childAt.getParent() : null;
            RecyclerView recyclerView = parent instanceof RecyclerView ? (RecyclerView) parent : null;
            m2.j("MicroMsg.GalleryLayoutManager", "vertical Drag to end, " + i16 + ' ' + iScrollVerticallyBy + ", " + recyclerView, null);
            if (recyclerView != null) {
                recyclerView.e1();
            }
        }
        if (getChildCount() != 0) {
            if (getChildCount() == 1) {
                View childAt2 = getChildAt(0);
                o.d(childAt2);
                position = getPosition(childAt2);
                f16 = 0.0f;
            } else {
                View childAt3 = getChildAt(0);
                o.d(childAt3);
                int position2 = getPosition(childAt3);
                if (getF116385r()) {
                    decoratedLeft = getDecoratedTop(childAt3);
                    decoratedMeasuredWidth = getDecoratedMeasuredHeight(childAt3);
                } else {
                    decoratedLeft = getDecoratedLeft(childAt3);
                    decoratedMeasuredWidth = getDecoratedMeasuredWidth(childAt3);
                }
                f16 = (-decoratedLeft) / decoratedMeasuredWidth;
                position = position2;
            }
            p pVar = this.f161991z;
            if (pVar != null) {
                pVar.invoke(Integer.valueOf(position), Float.valueOf(f16));
            }
        }
        return iScrollVerticallyBy;
    }
}
