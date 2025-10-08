package com.tencent.mm.xcompat.viewpager2.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import com.tencent.mm.xcompat.recyclerview.widget.RecyclerView;

/* loaded from: classes14.dex */
public class v extends RecyclerView {

    /* renamed from: b2, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f201407b2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ViewPager2 viewPager2, Context context) {
        super(context, null);
        this.f201407b2 = viewPager2;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.f201407b2.f201373z.getClass();
        return super.getAccessibilityClassName();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        ViewPager2 viewPager2 = this.f201407b2;
        accessibilityEvent.setFromIndex(viewPager2.f201357g);
        accessibilityEvent.setToIndex(viewPager2.f201357g);
        accessibilityEvent.setSource(((s) viewPager2.f201373z).f201405d);
        accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f201407b2.f201371x && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f201407b2.f201371x && super.onTouchEvent(motionEvent);
    }
}
