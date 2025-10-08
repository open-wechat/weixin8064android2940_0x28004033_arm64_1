package com.tencent.mm.plugin.finder.ui.slideprofile;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.u;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o32.g;
import oh5.n;
import xl2.a;
import xl2.d;
import xl2.e;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\b\u001c\u0010\u001dB#\b\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001e\u001a\u00020\b\u00a2\u0006\u0004\b\u001c\u0010\u001fJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u0007\u001a\u00020\u0006R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016\u00a8\u0006 "}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/slideprofile/FinderPagerView;", "Landroid/view/ViewGroup;", "Lxl2/d;", "onPageScrollListener", "Loh5/f0;", "setOnPageScrollListener", "Landroid/view/View;", "getTimelineView", "", "g", "I", "getPosition", "()I", "setPosition", "(I)V", "position", "", "h", "Z", "getEnableHorizontallyScroll", "()Z", "setEnableHorizontallyScroll", "(Z)V", "enableHorizontallyScroll", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderPagerView extends ViewGroup {

    /* renamed from: d, reason: collision with root package name */
    public final Context f122085d;

    /* renamed from: e, reason: collision with root package name */
    public GestureDetector f122086e;

    /* renamed from: f, reason: collision with root package name */
    public Scroller f122087f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int position;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean enableHorizontallyScroll;

    /* renamed from: i, reason: collision with root package name */
    public int f122090i;

    /* renamed from: m, reason: collision with root package name */
    public int f122091m;

    /* renamed from: n, reason: collision with root package name */
    public int f122092n;

    /* renamed from: o, reason: collision with root package name */
    public float f122093o;

    /* renamed from: p, reason: collision with root package name */
    public d f122094p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderPagerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f122085d = context;
        this.f122086e = new GestureDetector(new e(this));
        this.f122087f = new Scroller(context, new DecelerateInterpolator());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(int i16, ViewGroup viewGroup, float f16, float f17) {
        int childCount = viewGroup.getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = viewGroup.getChildAt(i17);
            Rect rect = new Rect();
            if ((childAt instanceof u) && ((u) childAt).canScrollHorizontally(i16, viewGroup, f16, f17) && childAt.getGlobalVisibleRect(rect)) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && a(i16, (ViewGroup) childAt, f16, f17)) {
                return true;
            }
        }
        return false;
    }

    public final void b() {
        Scroller scroller = this.f122087f;
        if (scroller != null) {
            int i16 = this.f122090i;
            scroller.startScroll(i16, 0, -i16, 0, 600);
        }
        invalidate();
        d dVar = this.f122094p;
        if (dVar != null) {
            if (dVar != null) {
                ((a) dVar).a(0.0f, 1, false);
            }
            d dVar2 = this.f122094p;
            if (dVar2 != null) {
                ((a) dVar2).b(0);
            }
        }
        this.position = 0;
    }

    @Override // android.view.View
    public void computeScroll() {
        Scroller scroller = this.f122087f;
        if (scroller == null || !scroller.computeScrollOffset()) {
            return;
        }
        scrollTo(scroller.getCurrX(), 0);
        postInvalidate();
        d dVar = this.f122094p;
        if (dVar == null || dVar == null) {
            return;
        }
        ((a) dVar).a((float) ((scroller.getCurrX() * 1.0d) / (getWidth() * 1)), this.position, true);
    }

    public final boolean getEnableHorizontallyScroll() {
        return this.enableHorizontallyScroll;
    }

    public final int getPosition() {
        return this.position;
    }

    public final View getTimelineView() {
        View childAt = getChildAt(0);
        o.f(childAt, "getChildAt(...)");
        return childAt;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((g) ((n) a20.I9).getValue()).p()).booleanValue() && this.enableHorizontallyScroll) {
            if (ev5.getAction() == 0) {
                this.f122093o = ev5.getX();
            } else if (a((int) (this.f122093o - ev5.getX(0)), this, ev5.getX(), ev5.getY())) {
                return false;
            }
            int action = ev5.getAction();
            if (action == 0) {
                this.f122091m = (int) ev5.getX();
                this.f122092n = (int) ev5.getY();
                GestureDetector gestureDetector = this.f122086e;
                if (gestureDetector != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ev5);
                    Collections.reverse(arrayList);
                    ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/slideprofile/FinderPagerView", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
                    ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/finder/ui/slideprofile/FinderPagerView", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
                }
            } else if (action == 2) {
                int x16 = (int) ev5.getX();
                int y16 = (int) ev5.getY();
                double d16 = x16 - this.f122091m;
                if (Math.abs(d16) > Math.abs(y16 - this.f122092n) && Math.abs(d16) > 10.0d) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int childCount = getChildCount();
        int i26 = 0;
        while (i26 < childCount) {
            View childAt = getChildAt(i26);
            int width = getWidth() * i26;
            i26++;
            childAt.layout(width, i17, getWidth() * i26, i19);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        int childCount = getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            getChildAt(i18).measure(i16, i17);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00fe  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.slideprofile.FinderPagerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setEnableHorizontallyScroll(boolean z16) {
        this.enableHorizontallyScroll = z16;
    }

    public final void setOnPageScrollListener(d dVar) {
        this.f122094p = dVar;
    }

    public final void setPosition(int i16) {
        this.position = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderPagerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f122085d = context;
        this.f122086e = new GestureDetector(new e(this));
        this.f122087f = new Scroller(context, new DecelerateInterpolator());
    }
}
