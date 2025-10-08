package com.tencent.mm.plugin.textstatus.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public class StatusCardVerticalRecyclerView extends WxRecyclerView {

    /* renamed from: c2, reason: collision with root package name */
    public int f164403c2;

    /* renamed from: d2, reason: collision with root package name */
    public int f164404d2;

    /* renamed from: e2, reason: collision with root package name */
    public int f164405e2;

    /* renamed from: f2, reason: collision with root package name */
    public final ViewConfiguration f164406f2;

    /* renamed from: g2, reason: collision with root package name */
    public int f164407g2;

    /* renamed from: h2, reason: collision with root package name */
    public boolean f164408h2;

    public StatusCardVerticalRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void K0(int i16) {
        if (i16 == 1 || i16 == 2) {
            this.f164408h2 = true;
        } else {
            this.f164408h2 = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (this.f164408h2) {
            motionEvent.getAction();
            return true;
        }
        boolean z16 = false;
        if (action != 2) {
            int scrollState = getScrollState();
            this.f164407g2 = motionEvent.getPointerId(0);
            this.f164403c2 = (int) (motionEvent.getX() + 0.0f);
            this.f164404d2 = (int) (motionEvent.getY() + 0.0f);
            boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            if (scrollState != 2 && scrollState != 1) {
                z16 = zOnInterceptTouchEvent;
            }
            motionEvent.getAction();
            return z16;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(this.f164407g2);
        if (iFindPointerIndex < 0 || getLayoutManager() == null) {
            return false;
        }
        int x16 = (int) (motionEvent.getX(iFindPointerIndex) + 0.0f);
        int y16 = ((int) (motionEvent.getY(iFindPointerIndex) + 0.0f)) - this.f164404d2;
        boolean f116385r = getLayoutManager().getF116385r();
        double dAtan2 = Math.atan2(r0 - this.f164404d2, x16 - this.f164403c2) * 57.29577951308232d;
        if (dAtan2 < 0.0d) {
            dAtan2 += 360.0d;
        }
        return (f116385r && Math.abs(y16) > this.f164405e2 && (((dAtan2 > 75.0d ? 1 : (dAtan2 == 75.0d ? 0 : -1)) >= 0 && (dAtan2 > 105.0d ? 1 : (dAtan2 == 105.0d ? 0 : -1)) <= 0) || ((dAtan2 > 255.0d ? 1 : (dAtan2 == 255.0d ? 0 : -1)) >= 0 && (dAtan2 > 285.0d ? 1 : (dAtan2 == 285.0d ? 0 : -1)) <= 0))) && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setScrollingTouchSlop(int i16) {
        super.setScrollingTouchSlop(i16);
        ViewConfiguration viewConfiguration = this.f164406f2;
        if (i16 == 0) {
            this.f164405e2 = viewConfiguration.getScaledTouchSlop();
        } else {
            if (i16 != 1) {
                return;
            }
            this.f164405e2 = viewConfiguration.getScaledPagingTouchSlop();
        }
    }

    public StatusCardVerticalRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f164407g2 = -1;
        this.f164408h2 = false;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f164406f2 = viewConfiguration;
        this.f164405e2 = viewConfiguration.getScaledTouchSlop();
    }
}
