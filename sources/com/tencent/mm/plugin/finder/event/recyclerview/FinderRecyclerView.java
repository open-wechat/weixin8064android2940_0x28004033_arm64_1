package com.tencent.mm.plugin.finder.event.recyclerview;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.LinearLayoutManager;
import ap.i;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import di5.l;
import i42.b;
import i42.c;
import i42.d;
import i42.e;
import i42.f;
import i42.h;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.n;
import ri2.s;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0006\u00020B\u001b\b\u0016\u0012\u0006\u0010)\u001a\u00020(\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u00a2\u0006\u0004\b,\u0010-B#\b\u0016\u0012\u0006\u0010)\u001a\u00020(\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u0012\u0006\u0010.\u001a\u00020\t\u00a2\u0006\u0004\b,\u0010/J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\b\u0010\n\u001a\u00020\tH\u0016R\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R2\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R2\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"\u00a8\u00061"}, d2 = {"Lcom/tencent/mm/plugin/finder/event/recyclerview/FinderRecyclerView;", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "Li42/c;", "outListener", "Loh5/f0;", "setPageChangeListener", "Li42/b;", "callback", "setOnInterceptionListener", "", "getScrollState", "Li42/h;", "g2", "Li42/h;", "getScrollEventAdapter", "()Li42/h;", "setScrollEventAdapter", "(Li42/h;)V", "scrollEventAdapter", "", "k2", "Z", "getHorizontalSwipeOptimizationEnabled", "()Z", "setHorizontalSwipeOptimizationEnabled", "(Z)V", "horizontalSwipeOptimizationEnabled", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "n2", "Ldi5/l;", "getInterceptTouchEventListener", "()Ldi5/l;", "setInterceptTouchEventListener", "(Ldi5/l;)V", "interceptTouchEventListener", "o2", "getSkipsTouchInterceptionListener", "setSkipsTouchInterceptionListener", "skipsTouchInterceptionListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "i42/d", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class FinderRecyclerView extends WxRecyclerView {

    /* renamed from: c2 */
    public boolean f99539c2;

    /* renamed from: d2 */
    public c f99540d2;

    /* renamed from: e2 */
    public final g f99541e2;

    /* renamed from: f2 */
    public int f99542f2;

    /* renamed from: g2, reason: from kotlin metadata */
    public h scrollEventAdapter;

    /* renamed from: h2 */
    public d f99544h2;

    /* renamed from: i2 */
    public MotionEvent f99545i2;

    /* renamed from: j2 */
    public final int f99546j2;

    /* renamed from: k2, reason: from kotlin metadata */
    public boolean horizontalSwipeOptimizationEnabled;

    /* renamed from: l2 */
    public final float f99548l2;

    /* renamed from: m2 */
    public final c f99549m2;

    /* renamed from: n2, reason: from kotlin metadata */
    public l interceptTouchEventListener;

    /* renamed from: o2, reason: from kotlin metadata */
    public l skipsTouchInterceptionListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f99541e2 = oh5.h.a(e.f266703d);
        this.f99542f2 = -1;
        this.f99544h2 = d.f266699d;
        m mVarC = n0.c(i.class);
        o.f(mVarC, "getService(...)");
        a20 a20Var = a20.f118939a;
        this.horizontalSwipeOptimizationEnabled = ((Boolean) ((o32.g) ((n) a20.f119013ed).getValue()).p()).booleanValue();
        m mVarC2 = n0.c(i.class);
        o.f(mVarC2, "getService(...)");
        this.f99548l2 = ((Number) ((o32.g) ((n) a20.f119043gd).getValue()).p()).floatValue();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f99546j2 = viewConfiguration != null ? viewConfiguration.getScaledTouchSlop() : 16;
        this.f99549m2 = new f(this);
    }

    public static /* synthetic */ void h1(FinderRecyclerView finderRecyclerView, LinearLayoutManager linearLayoutManager, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
        }
        if ((i16 & 2) != 0) {
            str = "";
        }
        finderRecyclerView.g1(linearLayoutManager, str);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerView, androidx.recyclerview.widget.RecyclerView
    public void Z0(int i16) {
        if (f1("scrollToPosition", i16)) {
            return;
        }
        super.Z0(i16);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerView, androidx.recyclerview.widget.RecyclerView
    public void b1(int i16) {
        if (f1("smoothScrollToPosition", i16)) {
            return;
        }
        super.b1(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0040  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            if (r5 == 0) goto Lf
            di5.l r0 = r4.interceptTouchEventListener
            if (r0 == 0) goto Lf
            java.lang.Object r0 = r0.invoke(r5)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            kotlin.jvm.internal.o.b(r0, r1)
        Lf:
            boolean r0 = r4.i1()
            if (r0 == 0) goto L47
            if (r5 == 0) goto L24
            int r0 = r5.getAction()
            if (r0 != 0) goto L24
            android.view.MotionEvent r0 = android.view.MotionEvent.obtain(r5)
            r4.f99545i2 = r0
            goto L47
        L24:
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L31
            int r2 = r5.getAction()
            r3 = 3
            if (r2 != r3) goto L31
            r2 = r0
            goto L32
        L31:
            r2 = r1
        L32:
            if (r2 != 0) goto L40
            if (r5 == 0) goto L3d
            int r2 = r5.getAction()
            if (r2 != r0) goto L3d
            goto L3e
        L3d:
            r0 = r1
        L3e:
            if (r0 == 0) goto L47
        L40:
            i42.d r0 = i42.d.f266699d
            r4.f99544h2 = r0
            r0 = 0
            r4.f99545i2 = r0
        L47:
            boolean r5 = super.dispatchTouchEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean f1(String str, int i16) {
        StackTraceElement[] stackTrace;
        if (((Boolean) this.f99541e2.getValue()).booleanValue() && (stackTrace = Thread.currentThread().getStackTrace()) != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                String methodName = stackTraceElement.getMethodName();
                o.f(methodName, "getMethodName(...)");
                if (wk5.n0.y(methodName, "dispatchStatusBarTop", false)) {
                    m2.j("FinderRecyclerView", str + ": disable scroll top, position=" + i16 + ", brand=" + Build.BRAND + ", stack=" + stackTraceElement, null);
                    return true;
                }
            }
        }
        return false;
    }

    public final void g1(LinearLayoutManager linearLayoutManager, String scene) {
        o.g(scene, "scene");
        if (linearLayoutManager == null) {
            m2.e("FinderRecyclerView", "init: params null", null);
            return;
        }
        if (this.scrollEventAdapter != null) {
            m2.s("FinderRecyclerView", "init: scrollEventAdapter has init", null);
            return;
        }
        setLayoutManager(linearLayoutManager);
        setScrollEventAdapter(new h(this));
        getScrollEventAdapter().f266709e = this.f99549m2;
        f(getScrollEventAdapter());
        if (Build.VERSION.SDK_INT >= 26) {
            f(new s(getContext().getClass().getSimpleName() + '#' + scene));
        }
        this.f99539c2 = true;
    }

    public final boolean getHorizontalSwipeOptimizationEnabled() {
        return this.horizontalSwipeOptimizationEnabled;
    }

    public final l getInterceptTouchEventListener() {
        return this.interceptTouchEventListener;
    }

    public final h getScrollEventAdapter() {
        h hVar = this.scrollEventAdapter;
        if (hVar != null) {
            return hVar;
        }
        o.o("scrollEventAdapter");
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public int getScrollState() {
        return this.f99539c2 ? getScrollEventAdapter().f266712h : super.getScrollState();
    }

    public final l getSkipsTouchInterceptionListener() {
        return this.skipsTouchInterceptionListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean i1() {
        /*
            r4 = this;
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r4.getLayoutManager()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L10
            boolean r0 = r0.getF116385r()
            if (r0 != r1) goto L10
            r0 = r1
            goto L11
        L10:
            r0 = r2
        L11:
            if (r0 == 0) goto L26
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r4.getLayoutManager()
            if (r0 == 0) goto L21
            boolean r0 = r0.getF92972n()
            if (r0 != 0) goto L21
            r0 = r1
            goto L22
        L21:
            r0 = r2
        L22:
            if (r0 == 0) goto L26
            r0 = r1
            goto L27
        L26:
            r0 = r2
        L27:
            boolean r3 = r4.horizontalSwipeOptimizationEnabled
            if (r3 == 0) goto L2e
            if (r0 == 0) goto L2e
            goto L2f
        L2e:
            r1 = r2
        L2f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView.i1():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x00ab  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            android.view.MotionEvent r0 = r9.f99545i2
            r1 = 0
            if (r0 == 0) goto Le
            float r0 = r0.getX()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            goto Lf
        Le:
            r0 = r1
        Lf:
            android.view.MotionEvent r2 = r9.f99545i2
            if (r2 == 0) goto L1b
            float r1 = r2.getY()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
        L1b:
            boolean r2 = r9.i1()
            r3 = 1
            r4 = 0
            if (r2 == 0) goto Lb2
            r2 = 2
            if (r10 == 0) goto L2e
            int r5 = r10.getAction()
            if (r5 != r2) goto L2e
            r5 = r3
            goto L2f
        L2e:
            r5 = r4
        L2f:
            if (r5 == 0) goto Lb2
            i42.d r5 = r9.f99544h2
            i42.d r6 = i42.d.f266699d
            if (r5 != r6) goto Lab
            if (r0 == 0) goto Lab
            if (r1 == 0) goto Lab
            float r5 = r10.getX()
            float r6 = r0.floatValue()
            float r5 = r5 - r6
            double r5 = (double) r5
            double r7 = (double) r2
            double r5 = java.lang.Math.pow(r5, r7)
            float r2 = (float) r5
            float r5 = r10.getY()
            float r6 = r1.floatValue()
            float r5 = r5 - r6
            double r5 = (double) r5
            double r5 = java.lang.Math.pow(r5, r7)
            float r5 = (float) r5
            float r2 = r2 + r5
            double r5 = (double) r2
            double r5 = java.lang.Math.sqrt(r5)
            float r2 = (float) r5
            int r5 = r9.f99546j2
            float r5 = (float) r5
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 <= 0) goto Lab
            float r2 = r10.getY()
            float r5 = r1.floatValue()
            float r2 = r2 - r5
            r5 = 0
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L78
            r2 = r3
            goto L79
        L78:
            r2 = r4
        L79:
            if (r2 != 0) goto Lab
            float r2 = r10.getX()
            float r0 = r0.floatValue()
            float r2 = r2 - r0
            float r0 = java.lang.Math.abs(r2)
            float r2 = r10.getY()
            float r1 = r1.floatValue()
            float r2 = r2 - r1
            float r1 = java.lang.Math.abs(r2)
            float r0 = r0 / r1
            float r1 = r9.f99548l2
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L9e
            r0 = r3
            goto L9f
        L9e:
            r0 = r4
        L9f:
            if (r0 == 0) goto La6
            i42.d r10 = i42.d.f266700e
            r9.f99544h2 = r10
            return r4
        La6:
            i42.d r0 = i42.d.f266701f
            r9.f99544h2 = r0
            goto Lb2
        Lab:
            i42.d r0 = r9.f99544h2
            i42.d r1 = i42.d.f266700e
            if (r0 != r1) goto Lb2
            return r4
        Lb2:
            if (r10 == 0) goto Lc3
            di5.l r0 = r9.skipsTouchInterceptionListener
            if (r0 == 0) goto Lc3
            java.lang.Object r0 = r0.invoke(r10)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.o.b(r0, r1)
            goto Lc4
        Lc3:
            r0 = r4
        Lc4:
            if (r0 != 0) goto Lcd
            boolean r10 = super.onInterceptTouchEvent(r10)
            if (r10 == 0) goto Lcd
            goto Lce
        Lcd:
            r3 = r4
        Lce:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setHorizontalSwipeOptimizationEnabled(boolean z16) {
        this.horizontalSwipeOptimizationEnabled = z16;
    }

    public final void setInterceptTouchEventListener(l lVar) {
        this.interceptTouchEventListener = lVar;
    }

    public final void setOnInterceptionListener(b bVar) {
        m2.j("FinderRecyclerView", "setOnInterceptionListener", null);
    }

    public final void setPageChangeListener(c cVar) {
        this.f99540d2 = cVar;
    }

    public final void setScrollEventAdapter(h hVar) {
        o.g(hVar, "<set-?>");
        this.scrollEventAdapter = hVar;
    }

    public final void setSkipsTouchInterceptionListener(l lVar) {
        this.skipsTouchInterceptionListener = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f99541e2 = oh5.h.a(e.f266703d);
        this.f99542f2 = -1;
        this.f99544h2 = d.f266699d;
        m mVarC = n0.c(i.class);
        o.f(mVarC, "getService(...)");
        a20 a20Var = a20.f118939a;
        this.horizontalSwipeOptimizationEnabled = ((Boolean) ((o32.g) ((n) a20.f119013ed).getValue()).p()).booleanValue();
        m mVarC2 = n0.c(i.class);
        o.f(mVarC2, "getService(...)");
        this.f99548l2 = ((Number) ((o32.g) ((n) a20.f119043gd).getValue()).p()).floatValue();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f99546j2 = viewConfiguration != null ? viewConfiguration.getScaledTouchSlop() : 16;
        this.f99549m2 = new f(this);
    }
}
