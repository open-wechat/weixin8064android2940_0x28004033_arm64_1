package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B!\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\b\u000f\u0010\u0013R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderFeedBubbleTipsLayout;", "Lcom/tencent/mm/plugin/finder/view/SimpleTouchableLayout;", "Lkotlin/Function0;", "Loh5/f0;", "z", "Ldi5/a;", "getTouchCallback", "()Ldi5/a;", "setTouchCallback", "(Ldi5/a;)V", "touchCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderFeedBubbleTipsLayout extends SimpleTouchableLayout {

    /* renamed from: x */
    public final int[] f123287x;

    /* renamed from: y */
    public final int[] f123288y;

    /* renamed from: z, reason: from kotlin metadata */
    public di5.a touchCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFeedBubbleTipsLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f123287x = new int[2];
        this.f123288y = new int[2];
    }

    public final View b(int i16) {
        View viewFindViewById = findViewById(i16);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        return null;
    }

    public final void c(View view, View view2, boolean z16) {
        if (view != null) {
            if (!(view.getVisibility() == 0)) {
                view = null;
            }
            if (view == null || view2 == null) {
                return;
            }
            int[] iArr = this.f123287x;
            view2.getLocationInWindow(iArr);
            int[] iArr2 = this.f123288y;
            getLocationInWindow(iArr2);
            int i16 = iArr[1] - iArr2[1];
            int measuredWidth = iArr[0] + (view2.getMeasuredWidth() / 2);
            int measuredWidth2 = measuredWidth - (view.getMeasuredWidth() / 2);
            int measuredWidth3 = measuredWidth + (view.getMeasuredWidth() / 2);
            if (i16 > 0) {
                if (z16) {
                    view.layout(measuredWidth2, i16 - view.getHeight(), measuredWidth3, i16);
                } else {
                    view.layout(view.getLeft(), i16 - view.getHeight(), view.getRight(), i16);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.SimpleTouchableLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        di5.a aVar = this.touchCallback;
        if (aVar != null) {
            aVar.invoke();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final di5.a getTouchCallback() {
        return this.touchCallback;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0028  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderFeedBubbleTipsLayout.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View child) {
        kotlin.jvm.internal.o.g(child, "child");
        super.onViewRemoved(child);
        if (Looper.getMainLooper().getThread().getId() != Thread.currentThread().getId()) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FeedBubbleTipsLayout", "[onViewRemoved] in other thread. child=" + child + ' ' + si.f.c() + ' ', null);
            return;
        }
        if (isInLayout()) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FeedBubbleTipsLayout", "[onViewRemoved] isInLayout child=" + child + ' ' + si.f.c() + ' ', null);
        }
    }

    public final void setTouchCallback(di5.a aVar) {
        this.touchCallback = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFeedBubbleTipsLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f123287x = new int[2];
        this.f123288y = new int[2];
    }
}
