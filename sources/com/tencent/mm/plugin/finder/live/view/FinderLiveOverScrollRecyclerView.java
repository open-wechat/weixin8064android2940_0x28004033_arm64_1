package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import kotlin.Metadata;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\b\u0013\u0010\u0014B#\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\b\u0013\u0010\u0017J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveOverScrollRecyclerView;", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "layout", "Loh5/f0;", "setLayoutManager", "Lkotlin/Function0;", "", "h2", "Ldi5/a;", "getCanScrollListener", "()Ldi5/a;", "setCanScrollListener", "(Ldi5/a;)V", "canScrollListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveOverScrollRecyclerView extends WxRecyclerView {

    /* renamed from: c2, reason: collision with root package name */
    public final int f109694c2;

    /* renamed from: d2, reason: collision with root package name */
    public float f109695d2;

    /* renamed from: e2, reason: collision with root package name */
    public int f109696e2;

    /* renamed from: f2, reason: collision with root package name */
    public LinearLayoutManager f109697f2;

    /* renamed from: g2, reason: collision with root package name */
    public boolean f109698g2;

    /* renamed from: h2, reason: collision with root package name and from kotlin metadata */
    public di5.a canScrollListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveOverScrollRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z16 = false;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            z16 = true;
        }
        if (z16) {
            this.f109695d2 = motionEvent.getRawY();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final di5.a getCanScrollListener() {
        return this.canScrollListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z16 = false;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            z16 = true;
        }
        if (z16) {
            this.f109695d2 = motionEvent.getRawY();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ed  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveOverScrollRecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setCanScrollListener(di5.a aVar) {
        this.canScrollListener = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        super.setLayoutManager(layoutManager);
        LinearLayoutManager linearLayoutManager = null;
        LinearLayoutManager linearLayoutManager2 = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager2 != null && linearLayoutManager2.getF116385r()) {
            linearLayoutManager = linearLayoutManager2;
        }
        this.f109697f2 = linearLayoutManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveOverScrollRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f109694c2 = is4.a.b(getContext(), 64);
        this.f109696e2 = ViewConfiguration.getTouchSlop();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveOverScrollRecyclerView", "init, touchSlop=" + this.f109696e2, null);
    }
}
