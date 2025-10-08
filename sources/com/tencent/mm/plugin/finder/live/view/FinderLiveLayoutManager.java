package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import kotlin.Metadata;
import x52.nl;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lio2/x;", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public class FinderLiveLayoutManager extends LinearLayoutManager implements io2.x {
    public static final int E = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36506cn);
    public di5.a A;
    public final boolean B;
    public final int C;
    public di5.p D;

    /* renamed from: v, reason: collision with root package name */
    public final Context f109625v;

    /* renamed from: w, reason: collision with root package name */
    public int f109626w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f109627x;

    /* renamed from: y, reason: collision with root package name */
    public int f109628y;

    /* renamed from: z, reason: collision with root package name */
    public di5.r f109629z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveLayoutManager(Context context, int i16, boolean z16) {
        super(context, i16, z16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f109625v = context;
        this.f109628y = -1;
        nl nlVar = nl.f420402a;
        this.B = ((Number) ((o32.g) ((oh5.n) nl.f420557t2).getValue()).p()).intValue() == 0;
        this.C = E + s65.x.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 1.0f);
    }

    public static void Y(FinderLiveLayoutManager finderLiveLayoutManager, boolean z16, boolean z17, FeedUpdateEvent feedUpdateEvent, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateSelectedChild");
        }
        int i17 = 0;
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        if ((i16 & 4) != 0) {
            feedUpdateEvent = null;
        }
        if (finderLiveLayoutManager.getChildCount() != 1) {
            if (super.canScrollHorizontally()) {
                int width = finderLiveLayoutManager.getWidth() / 2;
                int childCount = finderLiveLayoutManager.getChildCount();
                while (i17 < childCount) {
                    View childAt = finderLiveLayoutManager.getChildAt(i17);
                    kotlin.jvm.internal.o.d(childAt);
                    int left = childAt.getLeft();
                    View childAt2 = finderLiveLayoutManager.getChildAt(i17);
                    kotlin.jvm.internal.o.d(childAt2);
                    if ((left + childAt2.getRight()) / 2 == width) {
                        break;
                    } else {
                        i17++;
                    }
                }
                i17 = -1;
            } else {
                int height = finderLiveLayoutManager.getHeight() / 2;
                int childCount2 = finderLiveLayoutManager.getChildCount();
                while (i17 < childCount2) {
                    View childAt3 = finderLiveLayoutManager.getChildAt(i17);
                    kotlin.jvm.internal.o.d(childAt3);
                    int top = childAt3.getTop();
                    View childAt4 = finderLiveLayoutManager.getChildAt(i17);
                    kotlin.jvm.internal.o.d(childAt4);
                    if ((top + childAt4.getBottom()) / 2 == height) {
                        break;
                    } else {
                        i17++;
                    }
                }
                i17 = -1;
            }
        }
        if (i17 >= 0) {
            View childAt5 = finderLiveLayoutManager.getChildAt(i17);
            kotlin.jvm.internal.o.d(childAt5);
            int position = finderLiveLayoutManager.getPosition(childAt5);
            if (position != finderLiveLayoutManager.f109628y || z16 || z17) {
                finderLiveLayoutManager.f109628y = position;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveLayoutManager", "selectedPosition:" + finderLiveLayoutManager.f109628y, null);
                di5.r rVar = finderLiveLayoutManager.f109629z;
                if (rVar != null) {
                    rVar.E(Integer.valueOf(finderLiveLayoutManager.f109628y), childAt5, Boolean.valueOf(z17), feedUpdateEvent);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int G(androidx.recyclerview.widget.e3 e3Var) {
        int i16;
        return (!this.B || (i16 = this.C) == -1) ? super.G(e3Var) : i16;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void P(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveLayoutManager", "lxltest scrollToPositionWithOffset position:" + i16 + ", offset:" + i17, null);
        super.P(i16, i17);
    }

    public final boolean W(int i16, int i17, int i18) {
        int mode = View.MeasureSpec.getMode(i17);
        int size = View.MeasureSpec.getSize(i17);
        if (i18 > 0 && i16 != i18) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i16;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i16;
        }
        return true;
    }

    public final boolean X(View view, int i16, int i17, RecyclerView.LayoutParams layoutParams) {
        return (!view.isLayoutRequested() && isMeasurementCacheEnabled() && W(view.getWidth(), i16, ((ViewGroup.MarginLayoutParams) layoutParams).width) && W(view.getHeight(), i17, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return super.canScrollHorizontally();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically */
    public boolean getF116385r() {
        ei0.v0 v0Var;
        if (this.f7543d != 1 || this.f109625v.getResources().getConfiguration().orientation != 1) {
            return false;
        }
        View viewFindViewByPosition = findViewByPosition(this.f109628y);
        View viewFindViewById = viewFindViewByPosition != null ? viewFindViewByPosition.findViewById(R.id.f41374fq1) : null;
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = viewFindViewById instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) viewFindViewById : null;
        if (finderLiveVisitorPluginLayout != null ? finderLiveVisitorPluginLayout.isInputMode() : false) {
            return false;
        }
        if ((md2.k4.f304092a.A1() || (v0Var = qb2.nc.f334685c) == null || !v0Var.V()) ? false : true) {
            return false;
        }
        View viewFindViewByPosition2 = findViewByPosition(this.f109628y);
        KeyEvent.Callback callbackFindViewById = viewFindViewByPosition2 != null ? viewFindViewByPosition2.findViewById(R.id.fkn) : null;
        FinderLiveInterceptTouchRelativeLayout finderLiveInterceptTouchRelativeLayout = callbackFindViewById instanceof FinderLiveInterceptTouchRelativeLayout ? (FinderLiveInterceptTouchRelativeLayout) callbackFindViewById : null;
        if (finderLiveInterceptTouchRelativeLayout != null ? finderLiveInterceptTouchRelativeLayout.getInterceptTouch() : false) {
            return false;
        }
        zd2.v0 v0Var2 = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
        return !(v0Var2 != null && v0Var2.P2);
    }

    @Override // io2.x
    public void h(di5.p pVar) {
        this.D = pVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChild(View child, int i16, int i17) {
        kotlin.jvm.internal.o.g(child, "child");
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
        calculateItemDecorationsForChild(child, new Rect());
        int childMeasureSpec = RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + i16, ((ViewGroup.MarginLayoutParams) layoutParams2).width, canScrollHorizontally());
        int childMeasureSpec2 = RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + i17, ((ViewGroup.MarginLayoutParams) layoutParams2).height, getF116385r());
        try {
            if (X(child, childMeasureSpec, childMeasureSpec2, layoutParams2)) {
                child.measure(childMeasureSpec, childMeasureSpec2);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderLiveLayoutManager", "measureChild error", th6);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChildWithMargins(View child, int i16, int i17) {
        kotlin.jvm.internal.o.g(child, "child");
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
        calculateItemDecorationsForChild(child, new Rect());
        int childMeasureSpec = RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + i16, ((ViewGroup.MarginLayoutParams) layoutParams2).width, canScrollHorizontally());
        int childMeasureSpec2 = RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i17, ((ViewGroup.MarginLayoutParams) layoutParams2).height, getF116385r());
        try {
            if (X(child, childMeasureSpec, childMeasureSpec2, layoutParams2)) {
                child.measure(childMeasureSpec, childMeasureSpec2);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderLiveLayoutManager", "measureChildWithMargins error", th6);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(androidx.recyclerview.widget.e3 e3Var) {
        super.onLayoutCompleted(e3Var);
        ah0.v.T(0L, new m7(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i16) {
        super.onScrollStateChanged(i16);
        this.f109626w = i16;
        if (i16 == 0) {
            di5.a aVar = this.A;
            if (aVar != null) {
                boolean zBooleanValue = ((Boolean) aVar.invoke()).booleanValue();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveLayoutManager", "isNeedCheck = " + zBooleanValue, null);
                if (zBooleanValue) {
                    Y(this, true, false, null, 6, null);
                } else {
                    Y(this, false, false, null, 7, null);
                }
            }
            if (this.A == null) {
                Y(this, false, false, null, 7, null);
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveLayoutManager", "lxltest scrollToPosition position:" + i16, null);
        super.scrollToPosition(i16);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, androidx.recyclerview.widget.w2 w2Var, androidx.recyclerview.widget.e3 e3Var) {
        long jCurrentTimeMillis = this.D == null ? 0L : System.currentTimeMillis();
        try {
            return super.scrollVerticallyBy(i16, w2Var, e3Var);
        } finally {
            di5.p pVar = this.D;
            if (pVar != null && jCurrentTimeMillis > 0) {
                pVar.invoke(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), e3Var);
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveLayoutManager", "lxltest smoothScrollToPosition state:" + e3Var + ", position:" + i16, null);
        super.smoothScrollToPosition(recyclerView, e3Var, i16);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return false;
    }
}
