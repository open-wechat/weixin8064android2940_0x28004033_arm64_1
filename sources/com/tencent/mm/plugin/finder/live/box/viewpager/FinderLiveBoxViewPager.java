package com.tencent.mm.plugin.finder.live.box.viewpager;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.sidebar.DraggableConstraintLayout;
import di5.l;
import f62.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 .2\u00020\u0001:\u0001/B\u0011\b\u0016\u0012\u0006\u0010(\u001a\u00020'\u00a2\u0006\u0004\b)\u0010*B\u001b\b\u0016\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u00a2\u0006\u0004\b)\u0010-J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0014J\u0012\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\u000f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016R\u0016\u0010\u0011\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0018\u0010\u0017R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR2\u0010!\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&\u00a8\u00060"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/box/viewpager/FinderLiveBoxViewPager;", "Landroidx/viewpager/widget/ViewPager;", "", "height", "Loh5/f0;", "setMaxHeight", "", "b", "setCanScroll", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "onInterceptTouchEvent", "onTouchEvent", "maxHeight", "I", "canScroll", "Z", "", "mDownY", "F", "mDownX", "Lkotlin/Function0;", "onSingleTouListener", "Ldi5/a;", "getOnSingleTouListener", "()Ldi5/a;", "setOnSingleTouListener", "(Ldi5/a;)V", "Lkotlin/Function1;", "eventTransferOnCantScroll", "Ldi5/l;", "getEventTransferOnCantScroll", "()Ldi5/l;", "setEventTransferOnCantScroll", "(Ldi5/l;)V", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Companion", "f62/a", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveBoxViewPager extends ViewPager {
    public static final a Companion = new a(null);
    public static final String TAG = "FinderLiveBoxViewPager";
    private boolean canScroll;
    private l eventTransferOnCantScroll;
    private float mDownX;
    private float mDownY;
    private int maxHeight;
    private di5.a onSingleTouListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveBoxViewPager(Context context) {
        super(context);
        o.g(context, "context");
        this.canScroll = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev5) {
        DraggableConstraintLayout draggableConstraintLayout;
        l lVar;
        Integer numValueOf = ev5 != null ? Integer.valueOf(ev5.getAction()) : null;
        boolean z16 = false;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            DraggableConstraintLayout draggableConstraintLayout2 = (DraggableConstraintLayout) getRootView().findViewById(R.id.mw9);
            if (draggableConstraintLayout2 != null) {
                draggableConstraintLayout2.setNeedIntercept(false);
            }
        } else {
            if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 3)) {
                z16 = true;
            }
            if (z16 && (draggableConstraintLayout = (DraggableConstraintLayout) getRootView().findViewById(R.id.mw9)) != null) {
                draggableConstraintLayout.setNeedIntercept(true);
            }
        }
        if (!this.canScroll && (lVar = this.eventTransferOnCantScroll) != null) {
            lVar.invoke(ev5);
        }
        return super.dispatchTouchEvent(ev5);
    }

    public final l getEventTransferOnCantScroll() {
        return this.eventTransferOnCantScroll;
    }

    public final di5.a getOnSingleTouListener() {
        return this.onSingleTouListener;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev5) {
        return this.canScroll && super.onInterceptTouchEvent(ev5);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onMeasure(int i16, int i17) throws Resources.NotFoundException {
        int i18 = this.maxHeight;
        if (i18 > 0) {
            super.onMeasure(i16, View.MeasureSpec.makeMeasureSpec(i18, Integer.MIN_VALUE));
            return;
        }
        int childCount = getChildCount();
        int i19 = 0;
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt = getChildAt(i26);
            measureChild(childAt, i16, i17);
            int measuredHeight = childAt.getMeasuredHeight();
            if (measuredHeight > i19) {
                i19 = measuredHeight;
            }
        }
        super.onMeasure(i16, View.MeasureSpec.makeMeasureSpec(i19, 1073741824));
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent ev5) {
        boolean z16;
        di5.a aVar;
        Integer numValueOf = ev5 != null ? Integer.valueOf(ev5.getAction()) : null;
        if (numValueOf == null || numValueOf.intValue() != 0) {
            if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 3)) {
                float fAbs = Math.abs(ev5.getRawY() - this.mDownY);
                float fAbs2 = Math.abs(ev5.getRawX() - this.mDownX);
                if (((float) Math.sqrt((fAbs * fAbs) + (fAbs2 * fAbs2))) < ViewConfiguration.getTouchSlop()) {
                    z16 = true;
                }
            }
            if (z16 && (aVar = this.onSingleTouListener) != null) {
                aVar.invoke();
            }
            return this.canScroll && super.onTouchEvent(ev5);
        }
        this.mDownX = ev5.getRawX();
        this.mDownY = ev5.getRawY();
        z16 = false;
        if (z16) {
            aVar.invoke();
        }
        if (this.canScroll) {
            return false;
        }
    }

    public final void setCanScroll(boolean z16) {
        this.canScroll = z16;
    }

    public final void setEventTransferOnCantScroll(l lVar) {
        this.eventTransferOnCantScroll = lVar;
    }

    public final void setMaxHeight(int i16) {
        this.maxHeight = i16;
    }

    public final void setOnSingleTouListener(di5.a aVar) {
        this.onSingleTouListener = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveBoxViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.canScroll = true;
    }
}
