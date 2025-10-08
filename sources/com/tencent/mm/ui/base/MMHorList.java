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
import tw4.j3;
import tw4.k3;
import tw4.l3;
import tw4.m3;
import w34.c;
import w34.d;

/* loaded from: classes12.dex */
public class MMHorList extends AdapterView<ListAdapter> {
    public static final /* synthetic */ int E = 0;
    public boolean A;
    public boolean B;
    public final DataSetObserver C;
    public final GestureDetector.OnGestureListener D;

    /* renamed from: d */
    public m3 f185830d;

    /* renamed from: e */
    public int f185831e;

    /* renamed from: f */
    public int f185832f;

    /* renamed from: g */
    public int f185833g;

    /* renamed from: h */
    public int f185834h;

    /* renamed from: i */
    public int f185835i;

    /* renamed from: m */
    public int f185836m;

    /* renamed from: n */
    public final Queue f185837n;

    /* renamed from: o */
    public boolean f185838o;

    /* renamed from: p */
    public boolean f185839p;

    /* renamed from: q */
    public Scroller f185840q;

    /* renamed from: r */
    public GestureDetector f185841r;

    /* renamed from: s */
    public AdapterView.OnItemSelectedListener f185842s;

    /* renamed from: t */
    public AdapterView.OnItemClickListener f185843t;

    /* renamed from: u */
    public ListAdapter f185844u;

    /* renamed from: v */
    public final Runnable f185845v;

    /* renamed from: w */
    public boolean f185846w;

    /* renamed from: x */
    public boolean f185847x;

    /* renamed from: y */
    public int f185848y;

    /* renamed from: z */
    public int f185849z;

    public MMHorList(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185836m = 536870912;
        this.f185837n = new LinkedList();
        this.f185838o = false;
        this.f185839p = false;
        this.f185845v = new j3(this);
        this.f185846w = false;
        this.f185847x = false;
        this.f185848y = 0;
        this.f185849z = 0;
        this.A = false;
        this.B = false;
        this.C = new k3(this);
        this.D = new l3(this);
        b();
    }

    private int getChildViewTotalWidth() {
        return this.f185844u.getCount() * this.f185848y;
    }

    public final void a(View view, int i16) {
        this.f185839p = true;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        addViewInLayout(view, i16, layoutParams, true);
        view.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getHeight(), Integer.MIN_VALUE));
    }

    public final void b() {
        this.f185840q = new Scroller(getContext());
        this.f185831e = -1;
        this.f185832f = 0;
        this.f185833g = 0;
        this.f185834h = 0;
        this.f185835i = 0;
        this.f185838o = false;
        this.f185836m = 536870912;
        this.f185841r = new GestureDetector(getContext(), this.D);
    }

    public void c(int i16) {
        this.f185840q.forceFinished(true);
        Scroller scroller = this.f185840q;
        int i17 = this.f185834h;
        scroller.startScroll(i17, 0, i16 - i17, 0);
        this.B = true;
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.f185841r;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/ui/base/MMHorList", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0));
        a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/ui/base/MMHorList", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        if (motionEvent.getAction() == 0) {
            this.A = true;
            m3 m3Var = this.f185830d;
            if (m3Var != null) {
                ((d) m3Var).f388826a.f162553h.d();
            }
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            if (this.f185847x) {
                if (getChildViewTotalWidth() > getWidth()) {
                    int i16 = this.f185834h;
                    if (i16 < 0) {
                        this.f185840q.forceFinished(true);
                        Scroller scroller = this.f185840q;
                        int i17 = this.f185834h;
                        scroller.startScroll(i17, 0, 0 - i17, 0);
                        requestLayout();
                    } else if (i16 > this.f185836m) {
                        this.f185840q.forceFinished(true);
                        Scroller scroller2 = this.f185840q;
                        int i18 = this.f185834h;
                        scroller2.startScroll(i18, 0, this.f185836m - i18, 0);
                        requestLayout();
                    }
                } else if (this.f185834h != this.f185849z * (-1)) {
                    this.f185840q.forceFinished(true);
                    Scroller scroller3 = this.f185840q;
                    int i19 = this.f185834h;
                    scroller3.startScroll(i19, 0, 0 - i19, 0);
                    requestLayout();
                }
            }
            this.A = false;
            m3 m3Var2 = this.f185830d;
            if (m3Var2 != null) {
                ((d) m3Var2).f388826a.f162553h.c(2000L, 2000L);
            }
        }
        return zOnTouchEvent;
    }

    public int getCurrentPosition() {
        return this.f185834h;
    }

    public boolean getIsTouching() {
        return this.A;
    }

    @Override // android.widget.AdapterView
    public View getSelectedView() {
        return null;
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        Queue queue;
        int i26;
        super.onLayout(z16, i16, i17, i18, i19);
        if (this.f185844u == null) {
            return;
        }
        this.f185839p = true;
        if (this.f185838o) {
            int i27 = this.f185834h;
            b();
            removeAllViewsInLayout();
            this.f185835i = i27;
            if (this.f185846w) {
                int iMax = Math.max(0, (getWidth() - getChildViewTotalWidth()) / 2);
                this.f185849z = iMax;
                this.f185833g = iMax;
            }
            this.f185838o = false;
        }
        if (this.f185840q.computeScrollOffset()) {
            this.f185835i = this.f185840q.getCurrX();
        }
        if (!this.f185847x) {
            if (this.f185835i < 0) {
                this.f185835i = 0;
                this.f185840q.forceFinished(true);
            }
            int i28 = this.f185835i;
            int i29 = this.f185836m;
            if (i28 > i29) {
                this.f185835i = i29;
                this.f185840q.forceFinished(true);
            }
        } else if (getChildViewTotalWidth() > getWidth()) {
            if (this.f185835i < getWidth() * (-1)) {
                this.f185835i = (getWidth() * (-1)) + 1;
                this.f185840q.forceFinished(true);
            }
            if (this.f185835i > this.f185836m + getWidth()) {
                this.f185835i = (this.f185836m + getWidth()) - 1;
                this.f185840q.forceFinished(true);
            }
        } else {
            if (this.f185835i < (getWidth() * (-1)) + this.f185849z) {
                this.f185835i = (getWidth() * (-1)) + this.f185849z + 1;
                this.f185840q.forceFinished(true);
            }
            if (this.f185835i > getWidth() - this.f185849z) {
                this.f185835i = (getWidth() - this.f185849z) - 1;
                this.f185840q.forceFinished(true);
            }
        }
        int i36 = this.f185834h - this.f185835i;
        View childAt = getChildAt(0);
        while (true) {
            queue = this.f185837n;
            if (childAt == null || childAt.getRight() + i36 > 0) {
                break;
            }
            this.f185833g += childAt.getMeasuredWidth();
            ((LinkedList) queue).offer(childAt);
            removeViewInLayout(childAt);
            this.f185831e++;
            childAt = getChildAt(0);
            this.f185839p = true;
        }
        View childAt2 = getChildAt(getChildCount() - 1);
        while (childAt2 != null && childAt2.getLeft() + i36 >= getWidth()) {
            ((LinkedList) queue).offer(childAt2);
            removeViewInLayout(childAt2);
            this.f185832f--;
            childAt2 = getChildAt(getChildCount() - 1);
            this.f185839p = true;
        }
        View childAt3 = getChildAt(getChildCount() - 1);
        int right = childAt3 != null ? childAt3.getRight() : 0;
        while (right + i36 < getWidth() && this.f185832f < this.f185844u.getCount()) {
            View view = this.f185844u.getView(this.f185832f, (View) ((LinkedList) queue).poll(), this);
            a(view, -1);
            right += view.getMeasuredWidth();
            if (this.f185832f == this.f185844u.getCount() - 1) {
                this.f185836m = (this.f185834h + right) - getWidth();
            }
            this.f185832f++;
        }
        View childAt4 = getChildAt(0);
        int left = childAt4 != null ? childAt4.getLeft() : 0;
        while (left + i36 > 0 && (i26 = this.f185831e) >= 0) {
            View view2 = this.f185844u.getView(i26, (View) ((LinkedList) queue).poll(), this);
            a(view2, 0);
            left -= view2.getMeasuredWidth();
            this.f185831e--;
            this.f185833g -= view2.getMeasuredWidth();
        }
        if (getChildCount() > 0 && this.f185839p) {
            int i37 = this.f185833g + i36;
            this.f185833g = i37;
            int i38 = 0;
            while (i38 < getChildCount()) {
                View childAt5 = getChildAt(i38);
                int measuredWidth = childAt5.getMeasuredWidth() + i37;
                childAt5.layout(i37, 0, measuredWidth, childAt5.getMeasuredHeight());
                i38++;
                i37 = measuredWidth;
            }
        }
        this.f185834h = this.f185835i;
        if (!this.f185840q.isFinished()) {
            post(this.f185845v);
            return;
        }
        m3 m3Var = this.f185830d;
        if (m3Var == null || !this.B) {
            return;
        }
        d dVar = (d) m3Var;
        dVar.f388826a.f162552g.post(new c(dVar));
        this.B = false;
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        View childAt;
        ListAdapter listAdapter = this.f185844u;
        if (listAdapter == null || listAdapter.getCount() <= 0 || (childAt = getChildAt(0)) == null) {
            super.onMeasure(i16, i17);
        } else {
            super.onMeasure(i16, View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), Integer.MIN_VALUE));
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void setCenterInParent(boolean z16) {
        this.f185846w = z16;
    }

    public void setHorListLitener(m3 m3Var) {
        this.f185830d = m3Var;
    }

    public void setItemWidth(int i16) {
        this.f185848y = i16;
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.f185843t = onItemClickListener;
    }

    @Override // android.widget.AdapterView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f185842s = onItemSelectedListener;
    }

    public void setOverScrollEnabled(boolean z16) {
        this.f185847x = z16;
    }

    @Override // android.widget.AdapterView
    public void setSelection(int i16) {
    }

    @Override // android.widget.AdapterView
    public ListAdapter getAdapter() {
        return this.f185844u;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        if (this.f185844u == null) {
            listAdapter.registerDataSetObserver(this.C);
        }
        this.f185844u = listAdapter;
        b();
        removeAllViewsInLayout();
        requestLayout();
    }

    public MMHorList(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185836m = 536870912;
        this.f185837n = new LinkedList();
        this.f185838o = false;
        this.f185839p = false;
        this.f185845v = new j3(this);
        this.f185846w = false;
        this.f185847x = false;
        this.f185848y = 0;
        this.f185849z = 0;
        this.A = false;
        this.B = false;
        this.C = new k3(this);
        this.D = new l3(this);
        b();
    }
}
