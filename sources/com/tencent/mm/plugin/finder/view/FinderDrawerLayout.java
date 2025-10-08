package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010H\u001a\u00020G\u0012\b\u0010J\u001a\u0004\u0018\u00010I\u00a2\u0006\u0004\bK\u0010LB#\b\u0016\u0012\u0006\u0010H\u001a\u00020G\u0012\b\u0010J\u001a\u0004\u0018\u00010I\u0012\u0006\u0010M\u001a\u00020\n\u00a2\u0006\u0004\bK\u0010NJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\nR*\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R0\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR.\u0010&\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\"\u0010-\u001a\u00020\"8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010/\u001a\u00020\"8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010(\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,R\u0014\u00103\u001a\u00020\u00038BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00105\u001a\u00020\u00038BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b4\u00102R\u0014\u00107\u001a\u00020\u00038BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b6\u00102R\u0014\u00109\u001a\u00020\u00038BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b8\u00102R\u0014\u0010<\u001a\u00020\n8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010>\u001a\u00020\n8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b=\u0010;R\u0014\u0010@\u001a\u00020\u00038BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b?\u00102R\u0014\u0010B\u001a\u00020\u00038BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\bA\u00102R\u0014\u0010D\u001a\u00020\u00038BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\bC\u00102R\"\u0010E\u001a\u00020\"8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bE\u0010(\u001a\u0004\bE\u0010*\"\u0004\bF\u0010,\u00a8\u0006O"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderDrawerLayout;", "Landroid/widget/FrameLayout;", "Landroid/view/GestureDetector$OnGestureListener;", "", "translationY", "Loh5/f0;", "setContentTranslationY", "Landroid/view/View;", "view", "setContentView", "", SharePatchInfo.OAT_DIR, "settle", "Lkotlin/Function0;", "d", "Ldi5/a;", "getOpenCallback", "()Ldi5/a;", "setOpenCallback", "(Ldi5/a;)V", "openCallback", "e", "getCloseCallback", "setCloseCallback", "closeCallback", "Lkotlin/Function1;", "f", "Ldi5/l;", "getTranslationCallback", "()Ldi5/l;", "setTranslationCallback", "(Ldi5/l;)V", "translationCallback", "Landroid/view/MotionEvent;", "", "g", "getCanSwipeCallback", "setCanSwipeCallback", "canSwipeCallback", BaseSwitches.V, "Z", "getContentIntercept", "()Z", "setContentIntercept", "(Z)V", "contentIntercept", "w", "isNeedResettle", "setNeedResettle", "getBorderLeft", "()F", "borderLeft", "getBorderRight", "borderRight", "getBorderTop", "borderTop", "getBorderBottom", "borderBottom", "getEdgeLow", "()I", "edgeLow", "getEdgeHigh", "edgeHigh", "getBorderLow", "borderLow", "getBorderHigh", "borderHigh", "getTrans", "trans", "isOpen", "setOpen", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class FinderDrawerLayout extends FrameLayout implements GestureDetector.OnGestureListener {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public di5.a openCallback;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public di5.a closeCallback;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public di5.l translationCallback;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public di5.l canSwipeCallback;

    /* renamed from: h, reason: collision with root package name */
    public View f123202h;

    /* renamed from: i, reason: collision with root package name */
    public float f123203i;

    /* renamed from: m, reason: collision with root package name */
    public float f123204m;

    /* renamed from: n, reason: collision with root package name */
    public float f123205n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f123206o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f123207p;

    /* renamed from: q, reason: collision with root package name */
    public final int f123208q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f123209r;

    /* renamed from: s, reason: collision with root package name */
    public final GestureDetector f123210s;

    /* renamed from: t, reason: collision with root package name */
    public final Set f123211t;

    /* renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArrayList f123212u;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public boolean contentIntercept;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public boolean isNeedResettle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderDrawerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.canSwipeCallback = r7.f124908d;
        this.f123208q = 1;
        this.f123209r = true;
        this.f123210s = new GestureDetector(getContext(), this);
        this.f123211t = new LinkedHashSet();
        this.f123212u = new CopyOnWriteArrayList();
    }

    private final float getBorderBottom() {
        return this.f123208q == 2 ? this.f123205n : this.f123205n + this.f123203i;
    }

    private final float getBorderHigh() {
        return this.f123209r ? getBorderRight() : getBorderBottom();
    }

    private final float getBorderLeft() {
        return this.f123208q == 1 ? this.f123204m - this.f123203i : this.f123204m;
    }

    private final float getBorderLow() {
        return this.f123209r ? getBorderLeft() : getBorderTop();
    }

    private final float getBorderRight() {
        return this.f123208q == 1 ? this.f123204m : this.f123204m + this.f123203i;
    }

    private final float getBorderTop() {
        return this.f123208q == 2 ? this.f123205n - this.f123203i : this.f123205n;
    }

    private final int getEdgeHigh() {
        return this.f123209r ? 1 : 2;
    }

    private final int getEdgeLow() {
        return this.f123209r ? -1 : -2;
    }

    private final float getTrans() {
        if (this.f123209r) {
            View view = this.f123202h;
            if (view != null) {
                return view.getTranslationX();
            }
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        View view2 = this.f123202h;
        if (view2 != null) {
            return view2.getTranslationY();
        }
        kotlin.jvm.internal.o.o("contentView");
        throw null;
    }

    private final void setContentTranslationY(float f16) {
        View view = this.f123202h;
        if (view == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        view.setTranslationY(f16);
        View view2 = this.f123202h;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        float translationY = (1.0f * view2.getTranslationY()) / this.f123205n;
        Iterator it = this.f123212u.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).a(translationY);
        }
        di5.l lVar = this.translationCallback;
        if (lVar != null) {
            lVar.invoke(Float.valueOf(translationY));
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerLayout", "setContentTranslationY percent:" + translationY + " originY:" + this.f123205n + " translationY:" + f16, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent e16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(e16, "e");
        if ((this.isNeedResettle && e16.getAction() == 1) || e16.getAction() == 3) {
            settle(0);
            this.isNeedResettle = false;
        }
        return super.dispatchTouchEvent(e16);
    }

    public final di5.l getCanSwipeCallback() {
        return this.canSwipeCallback;
    }

    public final di5.a getCloseCallback() {
        return this.closeCallback;
    }

    public final boolean getContentIntercept() {
        return this.contentIntercept;
    }

    public final di5.a getOpenCallback() {
        return this.openCallback;
    }

    public final di5.l getTranslationCallback() {
        return this.translationCallback;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CopyOnWriteArrayList copyOnWriteArrayList = this.f123212u;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).b();
        }
        copyOnWriteArrayList.clear();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(e26, "e2");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerLayout", "onFling vx = " + f16 + ", vy = " + f17, null);
        boolean z16 = this.f123209r;
        if (z16 && Math.abs(f16) > 400.0f) {
            settle(f16 > 0.0f ? 1 : -1);
        } else if (!z16 && Math.abs(f17) > 400.0f) {
            settle(f17 > 0.0f ? 2 : -2);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        if (e16.getAction() == 0 && this.f123206o) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerLayout", "onInterceptTouchEvent isSettling = false", null);
            this.isNeedResettle = this.f123206o;
            this.f123206o = false;
            View view = this.f123202h;
            if (view == null) {
                kotlin.jvm.internal.o.o("contentView");
                throw null;
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            Iterator it = this.f123211t.iterator();
            while (it.hasNext()) {
                ((View) it.next()).animate().cancel();
            }
        }
        if (((Boolean) this.canSwipeCallback.invoke(e16)).booleanValue()) {
            GestureDetector gestureDetector = this.f123210s;
            ArrayList arrayList = new ArrayList();
            arrayList.add(e16);
            Collections.reverse(arrayList);
            ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderDrawerLayout", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0));
            ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/plugin/finder/view/FinderDrawerLayout", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            if (zOnTouchEvent) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerLayout", "onInterceptTouchEvent canInterceptCallback return true", null);
                return true;
            }
        }
        return super.onInterceptTouchEvent(e16);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderDrawerLayout", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderDrawerLayout", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int measuredHeight;
        super.onMeasure(i16, i17);
        View view = this.f123202h;
        if (view == null || this.f123207p) {
            return;
        }
        if (this.f123209r) {
            if (view == null) {
                kotlin.jvm.internal.o.o("contentView");
                throw null;
            }
            measuredHeight = view.getMeasuredWidth();
        } else {
            if (view == null) {
                kotlin.jvm.internal.o.o("contentView");
                throw null;
            }
            measuredHeight = view.getMeasuredHeight();
        }
        float f16 = measuredHeight;
        this.f123203i = f16;
        if (f16 == 0.0f) {
            return;
        }
        View view2 = this.f123202h;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        view2.setTranslationX(0.0f);
        View view3 = this.f123202h;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        view3.setTranslationY(0.0f);
        int i18 = this.f123208q;
        if (i18 == -2) {
            View view4 = this.f123202h;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("contentView");
                throw null;
            }
            view4.setTranslationY(view4.getTranslationY() - this.f123203i);
        } else if (i18 == -1) {
            View view5 = this.f123202h;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("contentView");
                throw null;
            }
            view5.setTranslationX(view5.getTranslationX() - this.f123203i);
        } else if (i18 == 1) {
            View view6 = this.f123202h;
            if (view6 == null) {
                kotlin.jvm.internal.o.o("contentView");
                throw null;
            }
            view6.setTranslationX(view6.getTranslationX() + this.f123203i);
        } else if (i18 == 2) {
            View view7 = this.f123202h;
            if (view7 == null) {
                kotlin.jvm.internal.o.o("contentView");
                throw null;
            }
            view7.setTranslationY(view7.getTranslationY() + this.f123203i);
        }
        View view8 = this.f123202h;
        if (view8 == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        this.f123204m = view8.getTranslationX();
        View view9 = this.f123202h;
        if (view9 == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        this.f123205n = view9.getTranslationY();
        this.f123207p = true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerLayout", "onScroll dx = " + f16 + " dy = " + f17, null);
        boolean z16 = this.f123209r;
        float f18 = z16 ? f16 : f17;
        boolean z17 = Math.abs(f16) > Math.abs(f17);
        if (z16 == z17) {
            float trans = getTrans() - Math.min(getBorderHigh(), Math.max(getBorderLow(), getTrans() - f18));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerLayout", "onScroll isHorizontal = " + z17 + " exactlyMoved = " + trans, null);
            if (Float.compare(Math.abs(trans), 0.01f) > 0) {
                Set<View> set = this.f123211t;
                if (z16) {
                    View view = this.f123202h;
                    if (view == null) {
                        kotlin.jvm.internal.o.o("contentView");
                        throw null;
                    }
                    view.setTranslationX(view.getTranslationX() - trans);
                    for (View view2 : set) {
                        view2.setTranslationX(view2.getTranslationX() - trans);
                    }
                } else {
                    View view3 = this.f123202h;
                    if (view3 == null) {
                        kotlin.jvm.internal.o.o("contentView");
                        throw null;
                    }
                    setContentTranslationY(view3.getTranslationY() - trans);
                    for (View view4 : set) {
                        view4.setTranslationY(view4.getTranslationY() - trans);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderDrawerLayout", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/view/FinderDrawerLayout", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent e16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(e16, "e");
        GestureDetector gestureDetector = this.f123210s;
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderDrawerLayout", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0));
        ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/plugin/finder/view/FinderDrawerLayout", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        if (e16.getAction() == 1 || e16.getAction() == 3) {
            settle(0);
        }
        return zOnTouchEvent;
    }

    public final void setCanSwipeCallback(di5.l lVar) {
        kotlin.jvm.internal.o.g(lVar, "<set-?>");
        this.canSwipeCallback = lVar;
    }

    public final void setCloseCallback(di5.a aVar) {
        this.closeCallback = aVar;
    }

    public final void setContentIntercept(boolean z16) {
        this.contentIntercept = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setContentView(android.view.View r4) {
        /*
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.o.g(r4, r0)
            android.view.ViewParent r0 = r4.getParent()
            boolean r0 = kotlin.jvm.internal.o.b(r0, r3)
            r1 = 0
            if (r0 != 0) goto L1b
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            java.lang.String r0 = "Finder.DrawerLayout"
            java.lang.String r2 = "setContentView contentView should be child of this"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r1)
        L1b:
            android.view.View r0 = r3.f123202h
            r2 = 0
            if (r0 == 0) goto L31
            if (r0 == 0) goto L2b
            boolean r0 = kotlin.jvm.internal.o.b(r0, r4)
            if (r0 != 0) goto L29
            goto L31
        L29:
            r0 = r2
            goto L32
        L2b:
            java.lang.String r4 = "contentView"
            kotlin.jvm.internal.o.o(r4)
            throw r1
        L31:
            r0 = 1
        L32:
            r3.f123202h = r4
            if (r0 == 0) goto L38
            r3.f123207p = r2
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderDrawerLayout.setContentView(android.view.View):void");
    }

    public final void setNeedResettle(boolean z16) {
        this.isNeedResettle = z16;
    }

    public final void setOpen(boolean z16) {
    }

    public final void setOpenCallback(di5.a aVar) {
        this.openCallback = aVar;
    }

    public final void setTranslationCallback(di5.l lVar) {
        this.translationCallback = lVar;
    }

    public final void settle(int i16) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerLayout", "settle isSettling = " + this.f123206o, null);
        if (!this.f123207p || this.f123206o) {
            return;
        }
        this.f123206o = true;
        float trans = 1 - ((getTrans() - getBorderLow()) / (getBorderHigh() - getBorderLow()));
        if (i16 == 0) {
            i16 = Float.compare(trans, 0.7f) > 0 ? getEdgeLow() : getEdgeHigh();
        }
        float borderLow = i16 == getEdgeLow() ? getBorderLow() : getBorderHigh();
        float trans2 = borderLow - getTrans();
        Interpolator interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(getContext(), R.anim.f34669cg);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerLayout", "settle percent = " + trans, null);
        View view = this.f123202h;
        if (view == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        boolean z16 = this.f123209r;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX = z16 ? view.animate().translationX(borderLow) : view.animate().translationY(borderLow);
        kotlin.jvm.internal.o.d(viewPropertyAnimatorTranslationX);
        Interpolator interpolator = interpolatorLoadInterpolator;
        viewPropertyAnimatorTranslationX.setDuration(200L).setInterpolator(interpolator).setListener(new s7(this, i16)).setUpdateListener(new t7(this)).start();
        for (View view2 : this.f123211t) {
            ViewPropertyAnimator viewPropertyAnimatorTranslationXBy = z16 ? view2.animate().translationXBy(trans2) : view2.animate().translationYBy(trans2);
            kotlin.jvm.internal.o.d(viewPropertyAnimatorTranslationXBy);
            viewPropertyAnimatorTranslationXBy.setDuration(200L).setInterpolator(interpolator).start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderDrawerLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.canSwipeCallback = r7.f124908d;
        this.f123208q = 1;
        this.f123209r = true;
        this.f123210s = new GestureDetector(getContext(), this);
        this.f123211t = new LinkedHashSet();
        this.f123212u = new CopyOnWriteArrayList();
    }
}
