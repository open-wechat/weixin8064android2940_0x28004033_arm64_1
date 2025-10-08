package com.tencent.mm.xcompat.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.tencent.mm.xcompat.recyclerview.widget.RecyclerView;
import com.tencent.mm.xcompat.recyclerview.widget.b1;
import com.tencent.mm.xcompat.recyclerview.widget.e0;
import com.tencent.mm.xcompat.recyclerview.widget.k1;
import com.tencent.mm.xcompat.recyclerview.widget.m0;
import com.tencent.mm.xcompat.recyclerview.widget.u0;
import com.tencent.mm.xcompat.recyclerview.widget.w0;
import g4.i1;
import g4.o1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public final class ViewPager2 extends ViewGroup {

    /* renamed from: d */
    public final Rect f201354d;

    /* renamed from: e */
    public final Rect f201355e;

    /* renamed from: f */
    public final c f201356f;

    /* renamed from: g */
    public int f201357g;

    /* renamed from: h */
    public boolean f201358h;

    /* renamed from: i */
    public final w0 f201359i;

    /* renamed from: m */
    public e0 f201360m;

    /* renamed from: n */
    public int f201361n;

    /* renamed from: o */
    public Parcelable f201362o;

    /* renamed from: p */
    public RecyclerView f201363p;

    /* renamed from: q */
    public m0 f201364q;

    /* renamed from: r */
    public g f201365r;

    /* renamed from: s */
    public c f201366s;

    /* renamed from: t */
    public d f201367t;

    /* renamed from: u */
    public e f201368u;

    /* renamed from: v */
    public b1 f201369v;

    /* renamed from: w */
    public boolean f201370w;

    /* renamed from: x */
    public boolean f201371x;

    /* renamed from: y */
    public int f201372y;

    /* renamed from: z */
    public l f201373z;

    /* loaded from: classes12.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new w();

        /* renamed from: d */
        public int f201374d;

        /* renamed from: e */
        public int f201375e;

        /* renamed from: f */
        public Parcelable f201376f;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f201374d = parcel.readInt();
            this.f201375e = parcel.readInt();
            this.f201376f = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeInt(this.f201374d);
            parcel.writeInt(this.f201375e);
            parcel.writeParcelable(this.f201376f, i16);
        }
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f201354d = new Rect();
        this.f201355e = new Rect();
        this.f201356f = new c(3);
        this.f201358h = false;
        this.f201359i = new h(this);
        this.f201361n = -1;
        this.f201369v = null;
        this.f201370w = false;
        this.f201371x = true;
        this.f201372y = -1;
        a(context, attributeSet);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        this.f201373z = new s(this);
        v vVar = new v(this, context);
        this.f201363p = vVar;
        vVar.setId(View.generateViewId());
        this.f201363p.setDescendantFocusability(131072);
        n nVar = new n(this, context);
        this.f201360m = nVar;
        this.f201363p.setLayoutManager(nVar);
        this.f201363p.setScrollingTouchSlop(1);
        int[] iArr = pa5.a.f326219b;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        WeakHashMap weakHashMap = o1.f235921a;
        if (Build.VERSION.SDK_INT >= 29) {
            i1.d(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.f201363p.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            RecyclerView recyclerView = this.f201363p;
            k kVar = new k(this);
            if (recyclerView.H == null) {
                recyclerView.H = new ArrayList();
            }
            ((ArrayList) recyclerView.H).add(kVar);
            g gVar = new g(this);
            this.f201365r = gVar;
            this.f201367t = new d(this, gVar, this.f201363p);
            u uVar = new u(this);
            this.f201364q = uVar;
            RecyclerView recyclerView2 = this.f201363p;
            RecyclerView recyclerView3 = uVar.f201113a;
            if (recyclerView3 != recyclerView2) {
                k1 k1Var = uVar.f201114b;
                if (recyclerView3 != null) {
                    List list = recyclerView3.A1;
                    if (list != null) {
                        ((ArrayList) list).remove(k1Var);
                    }
                    uVar.f201113a.setOnFlingListener(null);
                }
                uVar.f201113a = recyclerView2;
                if (recyclerView2 != null) {
                    if (recyclerView2.getOnFlingListener() != null) {
                        throw new IllegalStateException("An instance of OnFlingListener already set.");
                    }
                    uVar.f201113a.h(k1Var);
                    uVar.f201113a.setOnFlingListener(uVar);
                    new Scroller(uVar.f201113a.getContext(), new DecelerateInterpolator());
                    uVar.c();
                }
            }
            this.f201363p.h(this.f201365r);
            c cVar = new c(3);
            this.f201366s = cVar;
            this.f201365r.f201383a = cVar;
            i iVar = new i(this);
            j jVar = new j(this);
            ((ArrayList) cVar.f201378a).add(iVar);
            ((ArrayList) this.f201366s.f201378a).add(jVar);
            this.f201373z.a(this.f201366s, this.f201363p);
            ((ArrayList) this.f201366s.f201378a).add(this.f201356f);
            e eVar = new e(this.f201360m);
            this.f201368u = eVar;
            ((ArrayList) this.f201366s.f201378a).add(eVar);
            RecyclerView recyclerView4 = this.f201363p;
            attachViewToParent(recyclerView4, 0, recyclerView4.getLayoutParams());
        } catch (Throwable th6) {
            typedArrayObtainStyledAttributes.recycle();
            throw th6;
        }
    }

    public final void b() {
        u0 adapter;
        if (this.f201361n == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        if (this.f201362o != null) {
            this.f201362o = null;
        }
        int iMax = Math.max(0, Math.min(this.f201361n, adapter.a() - 1));
        this.f201357g = iMax;
        this.f201361n = -1;
        RecyclerView recyclerView = this.f201363p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iMax));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/xcompat/viewpager2/widget/ViewPager2", "restorePendingState", "()V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.b0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/xcompat/viewpager2/widget/ViewPager2", "restorePendingState", "()V", "Undefined", "scrollToPosition", "(I)V");
        ((s) this.f201373z).c();
    }

    public void c(int i16, boolean z16) {
        o oVar;
        u0 adapter = getAdapter();
        if (adapter == null) {
            if (this.f201361n != -1) {
                this.f201361n = Math.max(i16, 0);
                return;
            }
            return;
        }
        if (adapter.a() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i16, 0), adapter.a() - 1);
        int i17 = this.f201357g;
        if (iMin == i17) {
            if (this.f201365r.f201388f == 0) {
                return;
            }
        }
        if (iMin == i17 && z16) {
            return;
        }
        double d16 = i17;
        this.f201357g = iMin;
        ((s) this.f201373z).c();
        g gVar = this.f201365r;
        if (!(gVar.f201388f == 0)) {
            gVar.e();
            f fVar = gVar.f201389g;
            d16 = fVar.f201380a + fVar.f201381b;
        }
        g gVar2 = this.f201365r;
        gVar2.getClass();
        gVar2.f201387e = z16 ? 2 : 3;
        gVar2.f201395m = false;
        boolean z17 = gVar2.f201391i != iMin;
        gVar2.f201391i = iMin;
        gVar2.c(2);
        if (z17 && (oVar = gVar2.f201383a) != null) {
            oVar.c(iMin);
        }
        if (!z16) {
            RecyclerView recyclerView = this.f201363p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iMin));
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/xcompat/viewpager2/widget/ViewPager2", "setCurrentItemInternal", "(IZ)V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.b0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/xcompat/viewpager2/widget/ViewPager2", "setCurrentItemInternal", "(IZ)V", "Undefined", "scrollToPosition", "(I)V");
            return;
        }
        double d17 = iMin;
        if (Math.abs(d17 - d16) <= 3.0d) {
            RecyclerView recyclerView2 = this.f201363p;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(iMin));
            Collections.reverse(arrayList2);
            ie0.a.d(recyclerView2, arrayList2.toArray(), "com/tencent/mm/xcompat/viewpager2/widget/ViewPager2", "setCurrentItemInternal", "(IZ)V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView2.e0(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(recyclerView2, "com/tencent/mm/xcompat/viewpager2/widget/ViewPager2", "setCurrentItemInternal", "(IZ)V", "Undefined", "smoothScrollToPosition", "(I)V");
            return;
        }
        RecyclerView recyclerView3 = this.f201363p;
        int i18 = d17 > d16 ? iMin - 3 : iMin + 3;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(Integer.valueOf(i18));
        Collections.reverse(arrayList3);
        ie0.a.d(recyclerView3, arrayList3.toArray(), "com/tencent/mm/xcompat/viewpager2/widget/ViewPager2", "setCurrentItemInternal", "(IZ)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView3.b0(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(recyclerView3, "com/tencent/mm/xcompat/viewpager2/widget/ViewPager2", "setCurrentItemInternal", "(IZ)V", "Undefined", "scrollToPosition", "(I)V");
        RecyclerView recyclerView4 = this.f201363p;
        recyclerView4.post(new x(iMin, recyclerView4));
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i16) {
        return this.f201363p.canScrollHorizontally(i16);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i16) {
        return this.f201363p.canScrollVertically(i16);
    }

    public void d() {
        m0 m0Var = this.f201364q;
        if (m0Var == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewB = m0Var.b(this.f201360m);
        if (viewB == null) {
            return;
        }
        int iO = this.f201360m.o(viewB);
        if (iO != this.f201357g && getScrollState() == 0) {
            this.f201366s.c(iO);
        }
        this.f201358h = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i16 = ((SavedState) parcelable).f201374d;
            sparseArray.put(this.f201363p.getId(), (Parcelable) sparseArray.get(i16));
            sparseArray.remove(i16);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        l lVar = this.f201373z;
        lVar.getClass();
        if (!(lVar instanceof s)) {
            return super.getAccessibilityClassName();
        }
        this.f201373z.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public u0 getAdapter() {
        return this.f201363p.getAdapter();
    }

    public int getCurrentItem() {
        return this.f201357g;
    }

    public int getItemDecorationCount() {
        return this.f201363p.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f201372y;
    }

    public int getOrientation() {
        return this.f201360m.f201115n == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f201363p;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f201365r.f201388f;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int iA;
        int iA2;
        int iA3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = ((s) this.f201373z).f201405d;
        if (viewPager2.getAdapter() == null) {
            iA = 0;
            iA2 = 0;
        } else if (viewPager2.getOrientation() == 1) {
            iA = viewPager2.getAdapter().a();
            iA2 = 1;
        } else {
            iA2 = viewPager2.getAdapter().a();
            iA = 1;
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(iA, iA2, false, 0));
        u0 adapter = viewPager2.getAdapter();
        if (adapter == null || (iA3 = adapter.a()) == 0 || !viewPager2.f201371x) {
            return;
        }
        if (viewPager2.f201357g > 0) {
            accessibilityNodeInfo.addAction(8192);
        }
        if (viewPager2.f201357g < iA3 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int measuredWidth = this.f201363p.getMeasuredWidth();
        int measuredHeight = this.f201363p.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f201354d;
        rect.left = paddingLeft;
        rect.right = (i18 - i16) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i19 - i17) - getPaddingBottom();
        Rect rect2 = this.f201355e;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.f201363p.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.f201358h) {
            d();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        measureChild(this.f201363p, i16, i17);
        int measuredWidth = this.f201363p.getMeasuredWidth();
        int measuredHeight = this.f201363p.getMeasuredHeight();
        int measuredState = this.f201363p.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i16, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i17, measuredState << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f201361n = savedState.f201375e;
        this.f201362o = savedState.f201376f;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f201374d = this.f201363p.getId();
        int i16 = this.f201361n;
        if (i16 == -1) {
            i16 = this.f201357g;
        }
        savedState.f201375e = i16;
        Parcelable parcelable = this.f201362o;
        if (parcelable != null) {
            savedState.f201376f = parcelable;
        } else {
            this.f201363p.getAdapter();
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i16, Bundle bundle) {
        ((s) this.f201373z).getClass();
        if (!(i16 == 8192 || i16 == 4096)) {
            return super.performAccessibilityAction(i16, bundle);
        }
        s sVar = (s) this.f201373z;
        sVar.getClass();
        if (!(i16 == 8192 || i16 == 4096)) {
            throw new IllegalStateException();
        }
        ViewPager2 viewPager2 = sVar.f201405d;
        int currentItem = i16 == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        if (viewPager2.f201371x) {
            viewPager2.c(currentItem, true);
        }
        return true;
    }

    public void setAdapter(u0 u0Var) {
        u0 adapter = this.f201363p.getAdapter();
        s sVar = (s) this.f201373z;
        if (adapter != null) {
            adapter.f201266a.unregisterObserver(sVar.f201404c);
        } else {
            sVar.getClass();
        }
        w0 w0Var = this.f201359i;
        if (adapter != null) {
            adapter.f201266a.unregisterObserver(w0Var);
        }
        this.f201363p.setAdapter(u0Var);
        this.f201357g = 0;
        b();
        s sVar2 = (s) this.f201373z;
        sVar2.c();
        if (u0Var != null) {
            u0Var.f201266a.registerObserver(sVar2.f201404c);
        }
        if (u0Var != null) {
            u0Var.f201266a.registerObserver(w0Var);
        }
    }

    public void setCurrentItem(int i16) {
        if (this.f201367t.f201379a.f201395m) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        c(i16, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i16) {
        super.setLayoutDirection(i16);
        ((s) this.f201373z).c();
    }

    public void setOffscreenPageLimit(int i16) {
        if (i16 < 1 && i16 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f201372y = i16;
        this.f201363p.requestLayout();
    }

    public void setOrientation(int i16) {
        this.f201360m.Y(i16);
        ((s) this.f201373z).c();
    }

    public void setPageTransformer(t tVar) {
        if (tVar != null) {
            if (!this.f201370w) {
                this.f201369v = this.f201363p.getItemAnimator();
                this.f201370w = true;
            }
            this.f201363p.setItemAnimator(null);
        } else if (this.f201370w) {
            this.f201363p.setItemAnimator(this.f201369v);
            this.f201369v = null;
            this.f201370w = false;
        }
        this.f201368u.getClass();
        if (tVar == null) {
            return;
        }
        this.f201368u.getClass();
        this.f201368u.getClass();
    }

    public void setUserInputEnabled(boolean z16) {
        this.f201371x = z16;
        ((s) this.f201373z).c();
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f201354d = new Rect();
        this.f201355e = new Rect();
        this.f201356f = new c(3);
        this.f201358h = false;
        this.f201359i = new h(this);
        this.f201361n = -1;
        this.f201369v = null;
        this.f201370w = false;
        this.f201371x = true;
        this.f201372y = -1;
        a(context, attributeSet);
    }
}
