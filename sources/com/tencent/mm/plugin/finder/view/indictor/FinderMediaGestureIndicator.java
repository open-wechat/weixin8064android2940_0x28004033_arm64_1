package com.tencent.mm.plugin.finder.view.indictor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m1;
import androidx.recyclerview.widget.w2;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import go2.e;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa.b;
import s65.n1;
import s65.o1;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0014&'B\u001b\b\u0016\u0012\u0006\u0010!\u001a\u00020 \u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u00a2\u0006\u0004\b$\u0010%J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0016R\u0017\u0010\u0019\u001a\u00020\u00148\u0006\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001f\u001a\u00020\u001a8\u0006\u00a2\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\u00a8\u0006("}, d2 = {"Lcom/tencent/mm/plugin/finder/view/indictor/FinderMediaGestureIndicator;", "Landroidx/recyclerview/widget/RecyclerView;", "Ls65/o1;", "", "isShow", "Loh5/f0;", "setShowOnlyOneIndicator", "", "count", "setCount", "getCount", b.INDEX, "setCurrentIndex", "getCurrentIndex", "Landroid/view/View;", "getView", "Ls65/n1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnSelectedPageListener", "getOnSelectedPageListener", "Lgo2/e;", "U1", "Lgo2/e;", "getSliderAdapter", "()Lgo2/e;", "sliderAdapter", "Lcom/tencent/mm/plugin/finder/view/indictor/FinderMediaGestureIndicator$SliderLayoutManager;", "V1", "Lcom/tencent/mm/plugin/finder/view/indictor/FinderMediaGestureIndicator$SliderLayoutManager;", "getSliderLayoutManager", "()Lcom/tencent/mm/plugin/finder/view/indictor/FinderMediaGestureIndicator$SliderLayoutManager;", "sliderLayoutManager", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "go2/f", "SliderLayoutManager", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMediaGestureIndicator extends RecyclerView implements o1 {

    /* renamed from: U1, reason: from kotlin metadata */
    public final e sliderAdapter;

    /* renamed from: V1, reason: from kotlin metadata */
    public final SliderLayoutManager sliderLayoutManager;
    public n1 W1;
    public int X1;
    public int Y1;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/indictor/FinderMediaGestureIndicator$SliderLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static final class SliderLayoutManager extends LinearLayoutManager {

        /* renamed from: v, reason: collision with root package name */
        public final float f124395v;

        /* renamed from: w, reason: collision with root package name */
        public RecyclerView f124396w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SliderLayoutManager(Context context) {
            super(context);
            o.g(context, "context");
            Q(0);
            this.f124395v = 50.0f;
        }

        public final void W() {
            float width = getWidth() / 2.0f;
            int childCount = getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = getChildAt(i16);
                o.d(childAt);
                float fSqrt = 1 - (((float) Math.sqrt(Math.abs(width - ((getDecoratedLeft(childAt) + getDecoratedRight(childAt)) / 2.0f)) / getWidth())) * 0.66f);
                childAt.setScaleX(fSqrt);
                childAt.setScaleY(fSqrt);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onAttachedToWindow(RecyclerView recyclerView) {
            super.onAttachedToWindow(recyclerView);
            o.d(recyclerView);
            this.f124396w = recyclerView;
            m1 m1Var = new m1();
            RecyclerView recyclerView2 = this.f124396w;
            if (recyclerView2 != null) {
                m1Var.b(recyclerView2);
            } else {
                o.o("recyclerView");
                throw null;
            }
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onLayoutChildren(w2 w2Var, e3 state) {
            o.g(state, "state");
            super.onLayoutChildren(w2Var, state);
            W();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onScrollStateChanged(int i16) {
            super.onScrollStateChanged(i16);
            if (i16 == 0) {
                RecyclerView recyclerView = this.f124396w;
                if (recyclerView == null) {
                    o.o("recyclerView");
                    throw null;
                }
                int right = recyclerView.getRight();
                RecyclerView recyclerView2 = this.f124396w;
                if (recyclerView2 == null) {
                    o.o("recyclerView");
                    throw null;
                }
                int left = (right - recyclerView2.getLeft()) / 2;
                RecyclerView recyclerView3 = this.f124396w;
                if (recyclerView3 == null) {
                    o.o("recyclerView");
                    throw null;
                }
                int left2 = left + recyclerView3.getLeft();
                RecyclerView recyclerView4 = this.f124396w;
                if (recyclerView4 == null) {
                    o.o("recyclerView");
                    throw null;
                }
                int childCount = recyclerView4.getChildCount();
                int i17 = Integer.MAX_VALUE;
                for (int i18 = 0; i18 < childCount; i18++) {
                    RecyclerView recyclerView5 = this.f124396w;
                    if (recyclerView5 == null) {
                        o.o("recyclerView");
                        throw null;
                    }
                    View childAt = recyclerView5.getChildAt(i18);
                    int iAbs = Math.abs((getDecoratedLeft(childAt) + ((getDecoratedRight(childAt) - getDecoratedLeft(childAt)) / 2)) - left2);
                    if (iAbs < i17) {
                        RecyclerView recyclerView6 = this.f124396w;
                        if (recyclerView6 == null) {
                            o.o("recyclerView");
                            throw null;
                        }
                        recyclerView6.u0(childAt);
                        i17 = iAbs;
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public int scrollHorizontallyBy(int i16, w2 w2Var, e3 e3Var) {
            if (this.f7543d != 0) {
                return 0;
            }
            int iScrollHorizontallyBy = super.scrollHorizontallyBy(i16, w2Var, e3Var);
            W();
            return iScrollHorizontallyBy;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
            o.g(recyclerView, "recyclerView");
            a aVar = new a(this, recyclerView.getContext());
            aVar.f7684a = i16;
            startSmoothScroll(aVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMediaGestureIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        e eVar = new e();
        this.sliderAdapter = eVar;
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        SliderLayoutManager sliderLayoutManager = new SliderLayoutManager(context2);
        this.sliderLayoutManager = sliderLayoutManager;
        setAdapter(eVar);
        setLayoutManager(sliderLayoutManager);
        setHasFixedSize(true);
        setClipToPadding(false);
    }

    @Override // s65.o1
    /* renamed from: getCount, reason: from getter */
    public int getX1() {
        return this.X1;
    }

    /* renamed from: getCurrentIndex, reason: from getter */
    public int getY1() {
        return this.Y1;
    }

    /* renamed from: getOnSelectedPageListener, reason: from getter */
    public n1 getW1() {
        return this.W1;
    }

    public final e getSliderAdapter() {
        return this.sliderAdapter;
    }

    public final SliderLayoutManager getSliderLayoutManager() {
        return this.sliderLayoutManager;
    }

    @Override // s65.o1
    public View getView() {
        return this;
    }

    @Override // s65.o1
    public void setCount(int i16) {
        this.X1 = i16;
        setCurrentIndex(0);
        ArrayList arrayList = new ArrayList();
        for (int i17 = 0; i17 < i16; i17++) {
            arrayList.add(Integer.valueOf(i17));
        }
        e eVar = this.sliderAdapter;
        eVar.getClass();
        ArrayList arrayList2 = eVar.f254809d;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        eVar.notifyDataSetChanged();
    }

    @Override // s65.o1
    public void setCurrentIndex(int i16) {
        int i17 = this.Y1;
        e eVar = this.sliderAdapter;
        eVar.notifyItemChanged(i17);
        this.Y1 = i16;
        eVar.f254810e = i16;
        eVar.notifyItemChanged(i16);
        int i18 = i17 + (i16 - i17);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/indictor/FinderMediaGestureIndicator", "setCurrentIndex", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
        b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(this, "com/tencent/mm/plugin/finder/view/indictor/FinderMediaGestureIndicator", "setCurrentIndex", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
    }

    @Override // s65.o1
    public void setOnSelectedPageListener(n1 listener) {
        o.g(listener, "listener");
        this.W1 = listener;
    }

    @Override // s65.o1
    public void setShowOnlyOneIndicator(boolean z16) {
    }
}
