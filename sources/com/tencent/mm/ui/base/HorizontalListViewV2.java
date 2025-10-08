package com.tencent.mm.ui.base;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.Scroller;
import androidx.core.widget.i;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI;
import com.tencent.mm.plugin.luckymoney.model.i5;
import com.tencent.mm.sdk.platformtools.x8;
import g4.o1;
import g4.x0;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.WeakHashMap;
import tw4.a0;
import tw4.b0;
import tw4.c0;
import tw4.x;
import tw4.y;
import tw4.z;
import w13.q;

/* loaded from: classes12.dex */
public class HorizontalListViewV2 extends AdapterView<ListAdapter> {
    public static final /* synthetic */ int H = 0;
    public final i A;
    public int B;
    public boolean C;
    public boolean D;
    public View.OnClickListener E;
    public final DataSetObserver F;
    public final Runnable G;

    /* renamed from: d, reason: collision with root package name */
    public final Scroller f185674d;

    /* renamed from: e, reason: collision with root package name */
    public final GestureDetector f185675e;

    /* renamed from: f, reason: collision with root package name */
    public int f185676f;

    /* renamed from: g, reason: collision with root package name */
    public ListAdapter f185677g;

    /* renamed from: h, reason: collision with root package name */
    public final List f185678h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f185679i;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f185680m;

    /* renamed from: n, reason: collision with root package name */
    public View f185681n;

    /* renamed from: o, reason: collision with root package name */
    public int f185682o;

    /* renamed from: p, reason: collision with root package name */
    public Drawable f185683p;

    /* renamed from: q, reason: collision with root package name */
    public int f185684q;

    /* renamed from: r, reason: collision with root package name */
    public int f185685r;

    /* renamed from: s, reason: collision with root package name */
    public Integer f185686s;

    /* renamed from: t, reason: collision with root package name */
    public int f185687t;

    /* renamed from: u, reason: collision with root package name */
    public int f185688u;

    /* renamed from: v, reason: collision with root package name */
    public int f185689v;

    /* renamed from: w, reason: collision with root package name */
    public int f185690w;

    /* renamed from: x, reason: collision with root package name */
    public c0 f185691x;

    /* renamed from: y, reason: collision with root package name */
    public b0 f185692y;

    /* renamed from: z, reason: collision with root package name */
    public final i f185693z;

    public HorizontalListViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Scroller scroller = new Scroller(getContext());
        this.f185674d = scroller;
        a0 a0Var = new a0(this, null);
        this.f185678h = new ArrayList();
        this.f185679i = false;
        this.f185680m = new Rect();
        this.f185681n = null;
        this.f185682o = 0;
        this.f185683p = null;
        this.f185686s = null;
        this.f185687t = Integer.MAX_VALUE;
        this.f185691x = null;
        this.f185692y = b0.SCROLL_STATE_IDLE;
        this.C = false;
        this.D = false;
        this.F = new y(this);
        this.G = new z(this);
        this.f185693z = new i(context);
        this.A = new i(context);
        this.f185675e = new GestureDetector(context, a0Var);
        setOnTouchListener(new x(this));
        f();
        setWillNotDraw(false);
        scroller.setFriction(0.009f);
    }

    public static void b(HorizontalListViewV2 horizontalListViewV2, int i16) {
        i iVar;
        i iVar2 = horizontalListViewV2.f185693z;
        if (iVar2 == null || (iVar = horizontalListViewV2.A) == null) {
            return;
        }
        int i17 = horizontalListViewV2.f185684q + i16;
        Scroller scroller = horizontalListViewV2.f185674d;
        if (scroller == null || scroller.isFinished()) {
            if (i17 < 0) {
                iVar2.c(Math.abs(i16) / horizontalListViewV2.getRenderWidth());
                if (iVar.b()) {
                    return;
                }
                iVar.e();
                return;
            }
            if (i17 > horizontalListViewV2.f185687t) {
                iVar.c(Math.abs(i16) / horizontalListViewV2.getRenderWidth());
                if (iVar2.b()) {
                    return;
                }
                iVar2.e();
            }
        }
    }

    private View getLeftmostChild() {
        return getChildAt(0);
    }

    private int getRenderHeight() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private int getRenderWidth() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private View getRightmostChild() {
        return getChildAt(getChildCount() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrentScrollState(b0 b0Var) {
        c0 c0Var;
        if (this.f185692y != b0Var && (c0Var = this.f185691x) != null) {
            q qVar = (q) c0Var;
            if (b0Var == b0.SCROLL_STATE_IDLE) {
                LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI = qVar.f388384a;
                if (((ArrayList) luckyMoneyF2FQRCodeUI.f136419u).size() >= 5 && ((ArrayList) luckyMoneyF2FQRCodeUI.f136419u).size() < luckyMoneyF2FQRCodeUI.L && luckyMoneyF2FQRCodeUI.f136417t.getLastVisiblePosition() == ((ArrayList) luckyMoneyF2FQRCodeUI.f136419u).size() - 1 && !x8.K0(luckyMoneyF2FQRCodeUI.G)) {
                    luckyMoneyF2FQRCodeUI.doSceneProgress(new i5(luckyMoneyF2FQRCodeUI.G, 5, ((ArrayList) luckyMoneyF2FQRCodeUI.f136419u).size(), null, "v1.0"));
                }
            } else {
                qVar.getClass();
            }
        }
        this.f185692y = b0Var;
    }

    public final void c(View view, int i16) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -1);
        }
        addViewInLayout(view, i16, layoutParams, true);
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new ViewGroup.LayoutParams(-2, -1);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(this.B, getPaddingTop() + getPaddingBottom(), layoutParams2.height);
        int i17 = layoutParams2.width;
        view.measure(i17 > 0 ? View.MeasureSpec.makeMeasureSpec(i17, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0), childMeasureSpec);
    }

    public final int d(int i16, int i17) {
        int childCount = getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            Rect rect = this.f185680m;
            childAt.getHitRect(rect);
            if (rect.contains(i16, i17)) {
                return i18;
            }
        }
        return -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSetPressed(boolean z16) {
    }

    public final View e(int i16) {
        int itemViewType = this.f185677g.getItemViewType(i16);
        List list = this.f185678h;
        if (itemViewType < ((ArrayList) list).size()) {
            return (View) ((Queue) ((ArrayList) list).get(itemViewType)).poll();
        }
        return null;
    }

    public final void f() {
        this.f185688u = -1;
        this.f185689v = -1;
        this.f185676f = 0;
        this.f185684q = 0;
        this.f185685r = 0;
        this.f185687t = Integer.MAX_VALUE;
        setCurrentScrollState(b0.SCROLL_STATE_IDLE);
    }

    public boolean g(MotionEvent motionEvent) {
        int iD;
        Scroller scroller = this.f185674d;
        this.C = !scroller.isFinished();
        scroller.forceFinished(true);
        setCurrentScrollState(b0.SCROLL_STATE_IDLE);
        k();
        if (!this.C && (iD = d((int) motionEvent.getX(), (int) motionEvent.getY())) >= 0) {
            View childAt = getChildAt(iD);
            this.f185681n = childAt;
            if (childAt != null) {
                childAt.setPressed(true);
                refreshDrawableState();
            }
        }
        return true;
    }

    @Override // android.widget.AdapterView
    public int getFirstVisiblePosition() {
        return this.f185688u;
    }

    @Override // android.widget.AdapterView
    public int getLastVisiblePosition() {
        return this.f185689v;
    }

    @Override // android.view.View
    public float getLeftFadingEdgeStrength() {
        int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength();
        int i16 = this.f185684q;
        if (i16 == 0) {
            return 0.0f;
        }
        if (i16 < horizontalFadingEdgeLength) {
            return i16 / horizontalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength();
        int i16 = this.f185684q;
        int i17 = this.f185687t;
        if (i16 == i17) {
            return 0.0f;
        }
        if (i17 - i16 < horizontalFadingEdgeLength) {
            return (i17 - i16) / horizontalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.widget.AdapterView
    public View getSelectedView() {
        int i16 = this.f185690w;
        int i17 = this.f185688u;
        if (i16 < i17 || i16 > this.f185689v) {
            return null;
        }
        return getChildAt(i16 - i17);
    }

    public boolean h(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        this.f185674d.fling(this.f185685r, 0, (int) (-f16), 0, 0, this.f185687t, 0, 0);
        setCurrentScrollState(b0.SCROLL_STATE_FLING);
        requestLayout();
        return true;
    }

    public final void i(Boolean bool) {
        if (this.D != bool.booleanValue()) {
            for (View view = this; view.getParent() instanceof View; view = (View) view.getParent()) {
                if ((view.getParent() instanceof ListView) || (view.getParent() instanceof ScrollView)) {
                    view.getParent().requestDisallowInterceptTouchEvent(bool.booleanValue());
                    this.D = bool.booleanValue();
                    return;
                }
            }
        }
    }

    public void j(int i16) {
        Scroller scroller = this.f185674d;
        int i17 = this.f185685r;
        scroller.startScroll(i17, 0, i16 - i17, 0);
        setCurrentScrollState(b0.SCROLL_STATE_FLING);
        requestLayout();
    }

    public final void k() {
        View view = this.f185681n;
        if (view != null) {
            view.setPressed(false);
            refreshDrawableState();
            this.f185681n = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r9) {
        /*
            r8 = this;
            super.onDraw(r9)
            int r0 = r8.getChildCount()
            int r1 = r8.getPaddingTop()
            android.graphics.Rect r2 = r8.f185680m
            r2.top = r1
            int r3 = r8.getRenderHeight()
            int r1 = r1 + r3
            r2.bottom = r1
            r1 = 0
            r3 = r1
        L18:
            if (r3 >= r0) goto L9b
            int r4 = r0 + (-1)
            if (r3 != r4) goto L2e
            int r4 = r8.f185689v
            android.widget.ListAdapter r5 = r8.f185677g
            int r5 = r5.getCount()
            r6 = 1
            int r5 = r5 - r6
            if (r4 != r5) goto L2b
            goto L2c
        L2b:
            r6 = r1
        L2c:
            if (r6 != 0) goto L97
        L2e:
            android.view.View r4 = r8.getChildAt(r3)
            int r5 = r4.getRight()
            r2.left = r5
            int r5 = r4.getRight()
            int r6 = r8.f185682o
            int r5 = r5 + r6
            r2.right = r5
            int r5 = r2.left
            int r6 = r8.getPaddingLeft()
            if (r5 >= r6) goto L4f
            int r5 = r8.getPaddingLeft()
            r2.left = r5
        L4f:
            int r5 = r2.right
            int r6 = r8.getWidth()
            int r7 = r8.getPaddingRight()
            int r6 = r6 - r7
            if (r5 <= r6) goto L67
            int r5 = r8.getWidth()
            int r6 = r8.getPaddingRight()
            int r5 = r5 - r6
            r2.right = r5
        L67:
            android.graphics.drawable.Drawable r5 = r8.f185683p
            if (r5 == 0) goto L73
            r5.setBounds(r2)
            android.graphics.drawable.Drawable r5 = r8.f185683p
            r5.draw(r9)
        L73:
            if (r3 != 0) goto L97
            int r5 = r4.getLeft()
            int r6 = r8.getPaddingLeft()
            if (r5 <= r6) goto L97
            int r5 = r8.getPaddingLeft()
            r2.left = r5
            int r4 = r4.getLeft()
            r2.right = r4
            android.graphics.drawable.Drawable r4 = r8.f185683p
            if (r4 == 0) goto L97
            r4.setBounds(r2)
            android.graphics.drawable.Drawable r4 = r8.f185683p
            r4.draw(r9)
        L97:
            int r3 = r3 + 1
            goto L18
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.base.HorizontalListViewV2.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        List list;
        View rightmostChild;
        int i26;
        super.onLayout(z16, i16, i17, i18, i19);
        if (this.f185677g == null) {
            return;
        }
        invalidate();
        boolean z17 = false;
        if (this.f185679i) {
            int i27 = this.f185684q;
            f();
            removeAllViewsInLayout();
            this.f185685r = i27;
            this.f185679i = false;
        }
        Integer num = this.f185686s;
        if (num != null) {
            this.f185685r = num.intValue();
            this.f185686s = null;
        }
        Scroller scroller = this.f185674d;
        if (scroller.computeScrollOffset()) {
            this.f185685r = scroller.getCurrX();
        }
        int i28 = this.f185685r;
        b0 b0Var = b0.SCROLL_STATE_IDLE;
        if (i28 < 0) {
            this.f185685r = 0;
            i iVar = this.f185693z;
            if (iVar.b()) {
                iVar.f6777a.onAbsorb((int) scroller.getCurrVelocity());
            }
            scroller.forceFinished(true);
            setCurrentScrollState(b0Var);
        } else {
            int i29 = this.f185687t;
            if (i28 > i29) {
                this.f185685r = i29;
                i iVar2 = this.A;
                if (iVar2.b()) {
                    iVar2.f6777a.onAbsorb((int) scroller.getCurrVelocity());
                }
                scroller.forceFinished(true);
                setCurrentScrollState(b0Var);
            }
        }
        int i36 = this.f185684q - this.f185685r;
        View leftmostChild = getLeftmostChild();
        while (true) {
            list = this.f185678h;
            if (leftmostChild == null || leftmostChild.getRight() + i36 > 0) {
                break;
            }
            this.f185676f += this.f185688u == this.f185677g.getCount() - 1 ? leftmostChild.getMeasuredWidth() : this.f185682o + leftmostChild.getMeasuredWidth();
            int itemViewType = this.f185677g.getItemViewType(this.f185688u);
            ArrayList arrayList = (ArrayList) list;
            if (itemViewType < arrayList.size()) {
                ((Queue) arrayList.get(itemViewType)).offer(leftmostChild);
            }
            removeViewInLayout(leftmostChild);
            this.f185688u++;
            leftmostChild = getLeftmostChild();
        }
        View rightmostChild2 = getRightmostChild();
        while (rightmostChild2 != null && rightmostChild2.getLeft() + i36 >= getWidth()) {
            int itemViewType2 = this.f185677g.getItemViewType(this.f185689v);
            ArrayList arrayList2 = (ArrayList) list;
            if (itemViewType2 < arrayList2.size()) {
                ((Queue) arrayList2.get(itemViewType2)).offer(rightmostChild2);
            }
            removeViewInLayout(rightmostChild2);
            this.f185689v--;
            rightmostChild2 = getRightmostChild();
        }
        View rightmostChild3 = getRightmostChild();
        int right = rightmostChild3 != null ? rightmostChild3.getRight() : 0;
        while (right + i36 + this.f185682o < getWidth() && this.f185689v + 1 < this.f185677g.getCount()) {
            int i37 = this.f185689v + 1;
            this.f185689v = i37;
            if (this.f185688u < 0) {
                this.f185688u = i37;
            }
            View view = this.f185677g.getView(i37, e(i37), this);
            c(view, -1);
            right += (this.f185689v == 0 ? 0 : this.f185682o) + view.getMeasuredWidth();
        }
        View leftmostChild2 = getLeftmostChild();
        int left = leftmostChild2 != null ? leftmostChild2.getLeft() : 0;
        while ((left + i36) - this.f185682o > 0 && (i26 = this.f185688u) >= 1) {
            int i38 = i26 - 1;
            this.f185688u = i38;
            View view2 = this.f185677g.getView(i38, e(i38), this);
            c(view2, 0);
            left -= this.f185688u == 0 ? view2.getMeasuredWidth() : this.f185682o + view2.getMeasuredWidth();
            this.f185676f -= left + i36 == 0 ? view2.getMeasuredWidth() : view2.getMeasuredWidth() + this.f185682o;
        }
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = this.f185676f + i36;
            this.f185676f = measuredWidth;
            for (int i39 = 0; i39 < childCount; i39++) {
                View childAt = getChildAt(i39);
                int paddingLeft = getPaddingLeft() + measuredWidth;
                int paddingTop = getPaddingTop();
                childAt.layout(paddingLeft, paddingTop, childAt.getMeasuredWidth() + paddingLeft, childAt.getMeasuredHeight() + paddingTop);
                measuredWidth += childAt.getMeasuredWidth() + this.f185682o;
            }
        }
        this.f185684q = this.f185685r;
        if ((this.f185689v == this.f185677g.getCount() - 1) && (rightmostChild = getRightmostChild()) != null) {
            int i46 = this.f185687t;
            int right2 = (this.f185684q + (rightmostChild.getRight() - getPaddingLeft())) - getRenderWidth();
            this.f185687t = right2;
            if (right2 < 0) {
                this.f185687t = 0;
            }
            if (this.f185687t != i46) {
                z17 = true;
            }
        }
        if (z17) {
            onLayout(z16, i16, i17, i18, i19);
            return;
        }
        if (scroller.isFinished()) {
            if (this.f185692y == b0.SCROLL_STATE_FLING) {
                setCurrentScrollState(b0Var);
            }
        } else {
            Runnable runnable = this.G;
            WeakHashMap weakHashMap = o1.f235921a;
            x0.m(this, runnable);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        this.B = i17;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f185686s = Integer.valueOf(bundle.getInt("BUNDLE_ID_CURRENT_X"));
            super.onRestoreInstanceState(bundle.getParcelable("BUNDLE_ID_PARENT_STATE"));
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("BUNDLE_ID_PARENT_STATE", super.onSaveInstanceState());
        bundle.putInt("BUNDLE_ID_CURRENT_X", this.f185684q);
        return bundle;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        i iVar = this.A;
        i iVar2 = this.f185693z;
        if (action == 1) {
            Scroller scroller = this.f185674d;
            if (scroller == null || scroller.isFinished()) {
                setCurrentScrollState(b0.SCROLL_STATE_IDLE);
            }
            i(Boolean.FALSE);
            if (iVar2 != null) {
                iVar2.e();
            }
            if (iVar != null) {
                iVar.e();
            }
        } else if (motionEvent.getAction() == 3) {
            k();
            if (iVar2 != null) {
                iVar2.e();
            }
            if (iVar != null) {
                iVar.e();
            }
            i(Boolean.FALSE);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setDivider(Drawable drawable) {
        this.f185683p = drawable;
        if (drawable != null) {
            setDividerWidth(drawable.getIntrinsicWidth());
        } else {
            setDividerWidth(0);
        }
    }

    public void setDividerWidth(int i16) {
        this.f185682o = i16;
        requestLayout();
        invalidate();
    }

    @Override // android.widget.AdapterView, android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.E = onClickListener;
    }

    public void setOnScrollStateChangedListener(c0 c0Var) {
        this.f185691x = c0Var;
    }

    @Override // android.widget.AdapterView
    public void setSelection(int i16) {
        this.f185690w = i16;
    }

    @Override // android.widget.AdapterView
    public ListAdapter getAdapter() {
        return this.f185677g;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        ListAdapter listAdapter2 = this.f185677g;
        DataSetObserver dataSetObserver = this.F;
        if (listAdapter2 != null) {
            listAdapter2.unregisterDataSetObserver(dataSetObserver);
        }
        if (listAdapter != null) {
            this.f185677g = listAdapter;
            listAdapter.registerDataSetObserver(dataSetObserver);
        }
        ListAdapter listAdapter3 = this.f185677g;
        if (listAdapter3 != null) {
            int viewTypeCount = listAdapter3.getViewTypeCount();
            ArrayList arrayList = (ArrayList) this.f185678h;
            arrayList.clear();
            for (int i16 = 0; i16 < viewTypeCount; i16++) {
                arrayList.add(new LinkedList());
            }
        }
        f();
        removeAllViewsInLayout();
        requestLayout();
    }
}
