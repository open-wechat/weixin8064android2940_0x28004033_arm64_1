package com.tencent.mm.plugin.finder.live.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import java.util.Objects;
import kotlin.Metadata;
import x52.nl;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\b\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveSwipeToCloseRelativeLayout;", "Lcom/tencent/mm/plugin/finder/live/view/FinderLiveInterceptTouchRelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveSwipeToCloseRelativeLayout extends FinderLiveInterceptTouchRelativeLayout {

    /* renamed from: e, reason: collision with root package name */
    public SwipeBackLayout f109732e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.plugin.i f109733f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveSwipeToCloseRelativeLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        nl nlVar = nl.f420402a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) nl.f420561t6).getValue()).p()).intValue() == 1;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f109733f;
        boolean zE5 = iVar != null ? ((zd2.v0) iVar.P0(zd2.v0.class)).e5() : false;
        if (!z16 || zE5) {
            return zDispatchTouchEvent;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEventObtain != null) {
            motionEventObtain.setLocation(motionEventObtain.getRawX(), motionEventObtain.getRawY());
        }
        SwipeBackLayout swipeBackLayout = this.f109732e;
        if (swipeBackLayout != null ? swipeBackLayout.b(motionEventObtain) : false) {
            requestDisallowInterceptTouchEvent(true);
        }
        return true;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        Window window;
        View decorView;
        super.onFinishInflate();
        Context context = getContext();
        SwipeBackLayout swipeBackLayout = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            swipeBackLayout = (SwipeBackLayout) decorView.findViewById(R.id.nsv);
        }
        this.f109732e = swipeBackLayout;
        Objects.toString(swipeBackLayout);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveSwipeToCloseRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
