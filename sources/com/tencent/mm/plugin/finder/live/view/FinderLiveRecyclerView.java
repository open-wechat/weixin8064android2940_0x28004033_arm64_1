package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\t\u0010\nB#\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\t\u0010\rJ\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveRecyclerView;", "Lcom/tencent/mm/plugin/finder/event/recyclerview/FinderRecyclerView;", "Lg4/l0;", "Landroid/graphics/Rect;", "getCommentRectOnScreen", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveRecyclerView extends FinderRecyclerView implements g4.l0 {

    /* renamed from: p2 */
    public final String f109716p2;

    /* renamed from: q2 */
    public View f109717q2;

    /* renamed from: r2 */
    public Rect f109718r2;

    /* renamed from: s2 */
    public boolean f109719s2;

    /* renamed from: t2 */
    public boolean f109720t2;

    /* renamed from: u2 */
    public boolean f109721u2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f109716p2 = "Finder.FinderLiveRecyclerView";
    }

    private final Rect getCommentRectOnScreen() {
        return ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Mc();
    }

    @Override // com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView, com.tencent.mm.view.recyclerview.WxRecyclerView, androidx.recyclerview.widget.RecyclerView
    public void Z0(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f109716p2, "scrollToPosition " + i16, null);
        super.Z0(i16);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerView, androidx.recyclerview.widget.RecyclerView
    public void a1(int i16, int i17, Interpolator interpolator) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f109716p2, "smoothScrollBy", null);
        super.a1(i16, i17, interpolator);
    }

    @Override // com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView, com.tencent.mm.view.recyclerview.WxRecyclerView, androidx.recyclerview.widget.RecyclerView
    public void b1(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f109716p2, "smoothScrollToPosition", null);
        super.b1(i16);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean dispatchNestedPreScroll(int i16, int i17, int[] iArr, int[] iArr2) {
        View view = this.f109717q2;
        if (view != null) {
            kotlin.jvm.internal.o.d(view);
            if (view.getId() == R.id.ev9) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x008f  */
    @Override // com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.f109720t2 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View target, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(target, "target");
        com.tencent.mm.sdk.platformtools.m2.j(this.f109716p2, "onNestedScroll", null);
        if (target != this.f109717q2 || this.f109719s2 || i17 == 0) {
            return;
        }
        this.f109719s2 = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View child, View target, int i16) {
        kotlin.jvm.internal.o.g(child, "child");
        kotlin.jvm.internal.o.g(target, "target");
        com.tencent.mm.sdk.platformtools.m2.j(this.f109716p2, "onNestedScrollAccepted", null);
        if ((i16 & 2) != 0) {
            this.f109717q2 = target;
            this.f109719s2 = false;
        }
        super.onNestedScrollAccepted(child, target, i16);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View child, View target, int i16) {
        kotlin.jvm.internal.o.g(child, "child");
        kotlin.jvm.internal.o.g(target, "target");
        return (i16 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View child) {
        kotlin.jvm.internal.o.g(child, "child");
        com.tencent.mm.sdk.platformtools.m2.j(this.f109716p2, "onStopNestedScroll", null);
        this.f109717q2 = null;
        this.f109719s2 = false;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public void scrollBy(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f109716p2, "scrollBy", null);
        super.scrollBy(i16, i17);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public void scrollTo(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f109716p2, "scrollTo", null);
        super.scrollTo(i16, i17);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f109716p2, "smoothScrollBy", null);
        a1(i16, i17, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f109716p2 = "Finder.FinderLiveRecyclerView";
    }
}
