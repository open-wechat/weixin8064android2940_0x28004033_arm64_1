package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\b\u001d\u0010\u001eR2\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0018\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveFixClickIssueRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "Loh5/f0;", "U1", "Ldi5/l;", "getTouchEventListener", "()Ldi5/l;", "setTouchEventListener", "(Ldi5/l;)V", "touchEventListener", "", "value", "V1", "Z", "getConsumedTouchEnvent", "()Z", "setConsumedTouchEnvent", "(Z)V", "consumedTouchEnvent", "W1", "getAnimating", "setAnimating", "animating", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveFixClickIssueRecyclerView extends RecyclerView {

    /* renamed from: U1, reason: from kotlin metadata */
    public di5.l touchEventListener;

    /* renamed from: V1, reason: from kotlin metadata */
    public boolean consumedTouchEnvent;

    /* renamed from: W1, reason: from kotlin metadata */
    public boolean animating;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFixClickIssueRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final boolean getAnimating() {
        return this.animating;
    }

    public final boolean getConsumedTouchEnvent() {
        return this.consumedTouchEnvent;
    }

    public final di5.l getTouchEventListener() {
        return this.touchEventListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        boolean z16 = getScrollState() == 2;
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(event);
        if (event.getActionMasked() == 0 && z16) {
            getParent().requestDisallowInterceptTouchEvent(false);
            if (!canScrollVertically(-1) || !canScrollVertically(1)) {
                e1();
                return false;
            }
        }
        return zOnInterceptTouchEvent;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.animating) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveFixClickIssueRecyclerView", "view is animating,dispatchTouchEvent consumed!!!", null);
            return true;
        }
        di5.l lVar = this.touchEventListener;
        if (lVar != null) {
            lVar.invoke(motionEvent);
        }
        if (this.consumedTouchEnvent) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setAnimating(boolean z16) {
        this.animating = z16;
    }

    public final void setConsumedTouchEnvent(boolean z16) {
        if (z16 != this.consumedTouchEnvent) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFixClickIssueRecyclerView", "set consumedTouchEnvent " + z16, null);
        }
        this.consumedTouchEnvent = z16;
    }

    public final void setTouchEventListener(di5.l lVar) {
        this.touchEventListener = lVar;
    }
}
