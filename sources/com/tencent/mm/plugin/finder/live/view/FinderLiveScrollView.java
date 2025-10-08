package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.HorizontalScrollView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.sidebar.DraggableConstraintLayout;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveScrollView;", "Landroid/widget/HorizontalScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveScrollView extends HorizontalScrollView {

    /* renamed from: d */
    public int f109722d;

    /* renamed from: e */
    public int f109723e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveScrollView(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DraggableConstraintLayout draggableConstraintLayout;
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f109722d = (int) motionEvent.getX();
            this.f109723e = (int) motionEvent.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
            DraggableConstraintLayout draggableConstraintLayout2 = (DraggableConstraintLayout) getRootView().findViewById(R.id.mw9);
            if (draggableConstraintLayout2 != null) {
                draggableConstraintLayout2.setNeedIntercept(false);
            }
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            int x16 = (int) motionEvent.getX();
            int y16 = (int) motionEvent.getY();
            int iAbs = Math.abs(x16 - this.f109722d);
            int iAbs2 = Math.abs(y16 - this.f109723e);
            double dAtan2 = (180 * Math.atan2(iAbs, iAbs2)) / 3.141592653589793d;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveScrollView", " angel: " + dAtan2 + " disX: " + iAbs + " disY: " + iAbs2, null);
            getParent().requestDisallowInterceptTouchEvent(dAtan2 >= 30.0d);
        } else {
            if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 3)) {
                z = true;
            }
            if (z && (draggableConstraintLayout = (DraggableConstraintLayout) getRootView().findViewById(R.id.mw9)) != null) {
                draggableConstraintLayout.setNeedIntercept(true);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveScrollView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
