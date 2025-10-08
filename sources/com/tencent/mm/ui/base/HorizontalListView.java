package com.tencent.mm.ui.base;

import android.content.Context;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;
import tw4.t;
import tw4.u;
import tw4.v;
import tw4.w;

/* loaded from: classes12.dex */
public class HorizontalListView extends AdapterView<ListAdapter> {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f185658v = 0;

    /* renamed from: d, reason: collision with root package name */
    public ListAdapter f185659d;

    /* renamed from: e, reason: collision with root package name */
    public int f185660e;

    /* renamed from: f, reason: collision with root package name */
    public int f185661f;

    /* renamed from: g, reason: collision with root package name */
    public int f185662g;

    /* renamed from: h, reason: collision with root package name */
    public int f185663h;

    /* renamed from: i, reason: collision with root package name */
    public int f185664i;

    /* renamed from: m, reason: collision with root package name */
    public int f185665m;

    /* renamed from: n, reason: collision with root package name */
    public Scroller f185666n;

    /* renamed from: o, reason: collision with root package name */
    public GestureDetector f185667o;

    /* renamed from: p, reason: collision with root package name */
    public final Queue f185668p;

    /* renamed from: q, reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f185669q;

    /* renamed from: r, reason: collision with root package name */
    public AdapterView.OnItemClickListener f185670r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f185671s;

    /* renamed from: t, reason: collision with root package name */
    public final DataSetObserver f185672t;

    /* renamed from: u, reason: collision with root package name */
    public final GestureDetector.OnGestureListener f185673u;

    public HorizontalListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185660e = -1;
        this.f185661f = 0;
        this.f185664i = Integer.MAX_VALUE;
        this.f185665m = 0;
        this.f185668p = new LinkedList();
        this.f185671s = false;
        this.f185672t = new t(this);
        this.f185673u = new v(this);
        c();
    }

    public final void a(View view, int i16) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        addViewInLayout(view, i16, layoutParams, true);
        view.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getHeight(), Integer.MIN_VALUE));
    }

    public final void b(int i16) {
        Queue queue;
        int i17;
        View childAt = getChildAt(getChildCount() - 1);
        int right = childAt != null ? childAt.getRight() : 0;
        while (true) {
            int i18 = right + i16;
            int width = getWidth();
            queue = this.f185668p;
            if (i18 >= width || this.f185661f >= this.f185659d.getCount()) {
                break;
            }
            View view = this.f185659d.getView(this.f185661f, (View) ((LinkedList) queue).poll(), this);
            a(view, -1);
            right += view.getMeasuredWidth();
            if (this.f185661f == this.f185659d.getCount() - 1) {
                this.f185664i = (this.f185662g + right) - getWidth();
            }
            if (this.f185664i < 0) {
                this.f185664i = 0;
            }
            this.f185661f++;
        }
        View childAt2 = getChildAt(0);
        int left = childAt2 != null ? childAt2.getLeft() : 0;
        while (left + i16 > 0 && (i17 = this.f185660e) >= 0) {
            View view2 = this.f185659d.getView(i17, (View) ((LinkedList) queue).poll(), this);
            a(view2, 0);
            left -= view2.getMeasuredWidth();
            this.f185660e--;
            this.f185665m -= view2.getMeasuredWidth();
        }
    }

    public final synchronized void c() {
        this.f185660e = -1;
        this.f185661f = 0;
        this.f185665m = 0;
        this.f185662g = 0;
        this.f185663h = 0;
        this.f185664i = Integer.MAX_VALUE;
        this.f185666n = new Scroller(getContext());
        this.f185667o = new GestureDetector(getContext(), this.f185673u);
    }

    public final void d(int i16) {
        Queue queue;
        View childAt = getChildAt(0);
        while (true) {
            queue = this.f185668p;
            if (childAt == null || childAt.getRight() + i16 > 0) {
                break;
            }
            this.f185665m += childAt.getMeasuredWidth();
            ((LinkedList) queue).offer(childAt);
            removeViewInLayout(childAt);
            this.f185660e++;
            childAt = getChildAt(0);
        }
        View childAt2 = getChildAt(getChildCount() - 1);
        while (childAt2 != null && childAt2.getLeft() + i16 >= getWidth()) {
            ((LinkedList) queue).offer(childAt2);
            removeViewInLayout(childAt2);
            this.f185661f--;
            childAt2 = getChildAt(getChildCount() - 1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        GestureDetector gestureDetector = this.f185667o;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/ui/base/HorizontalListView", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0));
        a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/ui/base/HorizontalListView", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        return zOnTouchEvent | zDispatchTouchEvent;
    }

    @Override // android.widget.AdapterView
    public View getSelectedView() {
        return null;
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public synchronized void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (this.f185659d == null) {
            return;
        }
        if (this.f185671s) {
            int i26 = this.f185662g;
            c();
            removeAllViewsInLayout();
            this.f185663h = i26;
            this.f185671s = false;
        }
        if (this.f185666n.computeScrollOffset()) {
            this.f185663h = this.f185666n.getCurrX();
        }
        if (this.f185663h <= 0) {
            this.f185663h = 0;
            this.f185666n.forceFinished(true);
        }
        int i27 = this.f185663h;
        int i28 = this.f185664i;
        if (i27 >= i28) {
            this.f185663h = i28;
            this.f185666n.forceFinished(true);
        }
        int i29 = this.f185662g - this.f185663h;
        d(i29);
        b(i29);
        if (getChildCount() > 0) {
            int i36 = this.f185665m + i29;
            this.f185665m = i36;
            int i37 = 0;
            while (i37 < getChildCount()) {
                View childAt = getChildAt(i37);
                int measuredWidth = childAt.getMeasuredWidth() + i36;
                childAt.layout(i36, 0, measuredWidth, childAt.getMeasuredHeight());
                i37++;
                i36 = measuredWidth;
            }
        }
        this.f185662g = this.f185663h;
        if (!this.f185666n.isFinished()) {
            post(new u(this));
        }
    }

    public void setDispatchTouchListener(w wVar) {
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.f185670r = onItemClickListener;
    }

    @Override // android.widget.AdapterView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f185669q = onItemSelectedListener;
    }

    @Override // android.widget.AdapterView
    public void setSelection(int i16) {
    }

    @Override // android.widget.AdapterView
    public ListAdapter getAdapter() {
        return this.f185659d;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        ListAdapter listAdapter2 = this.f185659d;
        DataSetObserver dataSetObserver = this.f185672t;
        if (listAdapter2 != null) {
            listAdapter2.unregisterDataSetObserver(dataSetObserver);
        }
        this.f185659d = listAdapter;
        listAdapter.registerDataSetObserver(dataSetObserver);
        synchronized (this) {
            c();
            removeAllViewsInLayout();
            requestLayout();
        }
    }
}
