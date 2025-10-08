package com.tencent.mm.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.widget.GridView;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.base.CustomViewPager;
import com.tencent.mm.ui.base.MMFlipper;
import com.tencent.mm.view.popview.AbstractPopView;
import s65.c5;
import s65.d5;

/* loaded from: classes10.dex */
public class SmileySubGrid extends GridView {

    /* renamed from: d, reason: collision with root package name */
    public int f200137d;

    /* renamed from: e, reason: collision with root package name */
    public int f200138e;

    /* renamed from: f, reason: collision with root package name */
    public int f200139f;

    /* renamed from: g, reason: collision with root package name */
    public int f200140g;

    /* renamed from: h, reason: collision with root package name */
    public float f200141h;

    /* renamed from: i, reason: collision with root package name */
    public final Rect f200142i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f200143m;

    /* renamed from: n, reason: collision with root package name */
    public final WindowManager f200144n;

    /* renamed from: o, reason: collision with root package name */
    public AbstractPopView f200145o;

    /* renamed from: p, reason: collision with root package name */
    public c5 f200146p;

    /* renamed from: q, reason: collision with root package name */
    public final q3 f200147q;

    /* renamed from: r, reason: collision with root package name */
    public d5 f200148r;

    /* renamed from: s, reason: collision with root package name */
    public View f200149s;

    /* renamed from: t, reason: collision with root package name */
    public final int f200150t;

    /* renamed from: u, reason: collision with root package name */
    public volatile int f200151u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f200152v;

    /* renamed from: w, reason: collision with root package name */
    public final Object f200153w;

    public SmileySubGrid(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f200137d = 6;
        this.f200140g = -1;
        this.f200142i = new Rect();
        this.f200147q = new q3();
        this.f200151u = -1;
        this.f200152v = true;
        this.f200153w = new Object();
        this.f200150t = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f200144n = (WindowManager) context.getSystemService("window");
        getLongTouchTime();
        ViewConfiguration.getPressedStateDuration();
    }

    public void d(View view) {
        int left = view.getLeft();
        int top = view.getTop();
        int right = view.getRight();
        int bottom = view.getBottom();
        Rect rect = this.f200142i;
        rect.set(left, top, right, bottom);
        rect.set(rect.left - getPaddingLeft(), rect.top - getPaddingTop(), rect.right + getPaddingRight(), rect.bottom + getPaddingBottom());
        boolean z16 = this.f200143m;
        if (view.isEnabled() != z16) {
            this.f200143m = !z16;
            refreshDrawableState();
        }
    }

    public void f() {
        AbstractPopView abstractPopView = this.f200145o;
        if (abstractPopView != null) {
            this.f200144n.removeView(abstractPopView);
            this.f200145o = null;
        }
        this.f200151u = -1;
    }

    public int getLongTouchTime() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0079  */
    @Override // android.widget.AbsListView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.view.SmileySubGrid.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setFromDetail(boolean z16) {
    }

    public void setIsShowPopWin(boolean z16) {
        this.f200152v = z16;
    }

    public void setScrollEnable(boolean z16) {
        View view = this.f200149s;
        if (view != null) {
            if (view instanceof MMFlipper) {
                ((MMFlipper) view).setScrollEnable(z16);
            } else if (view instanceof CustomViewPager) {
                ((CustomViewPager) view).setCanSlide(z16);
            }
        }
    }

    public void setViewParent(View view) {
        this.f200149s = view;
    }
}
