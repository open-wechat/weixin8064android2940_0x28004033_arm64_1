package com.tencent.mm.ui.base;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import g4.o1;
import g4.u;
import g4.x0;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;
import r4.b;
import tw4.b5;
import tw4.j5;
import tw4.k5;
import tw4.w4;
import tw4.x4;
import tw4.y4;
import tw4.z4;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0003\u0011\u000b!B'\b\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u00a2\u0006\u0004\b\u001f\u0010 J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\tR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/ui/base/MMOverScrollView;", "Landroid/widget/FrameLayout;", "", "enableGesture", "Loh5/f0;", "setEnableGesture", "Ltw4/k5;", "callBack", "setAtTopCallBack", "Ltw4/j5;", "setAtBottomCallBack", "Ltw4/y4;", "u", "Ltw4/y4;", "getViewProvider", "()Ltw4/y4;", "viewProvider", "Ltw4/x4;", BaseSwitches.V, "Ltw4/x4;", "getScrollConsumer", "()Ltw4/x4;", "setScrollConsumer", "(Ltw4/x4;)V", "scrollConsumer", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "tw4/z4", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class MMOverScrollView extends FrameLayout {

    /* renamed from: d */
    public j5 f185899d;

    /* renamed from: e */
    public k5 f185900e;

    /* renamed from: f */
    public boolean f185901f;

    /* renamed from: g */
    public final OverScroller f185902g;

    /* renamed from: h */
    public final u f185903h;

    /* renamed from: i */
    public boolean f185904i;

    /* renamed from: m */
    public boolean f185905m;

    /* renamed from: n */
    public boolean f185906n;

    /* renamed from: o */
    public boolean f185907o;

    /* renamed from: p */
    public boolean f185908p;

    /* renamed from: q */
    public boolean f185909q;

    /* renamed from: r */
    public boolean f185910r;

    /* renamed from: s */
    public boolean f185911s;

    /* renamed from: t */
    public boolean f185912t;

    /* renamed from: u, reason: from kotlin metadata */
    public final y4 viewProvider;

    /* renamed from: v */
    public x4 scrollConsumer;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MMOverScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final boolean b(View view, MotionEvent motionEvent, PointF pointF) {
        float x16 = pointF.x - motionEvent.getX();
        float y16 = pointF.y - motionEvent.getY();
        motionEvent.offsetLocation(x16, y16);
        boolean zDispatchTouchEvent = view.dispatchTouchEvent(motionEvent);
        motionEvent.offsetLocation(-x16, -y16);
        return motionEvent.getAction() == 1 && zDispatchTouchEvent;
    }

    public final View c(ViewGroup viewGroup, PointF pointF) {
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            float left = (childAt.getLeft() - viewGroup.getScrollX()) + childAt.getTranslationX();
            float right = (childAt.getRight() - viewGroup.getScrollY()) + childAt.getTranslationX();
            float top = (childAt.getTop() - viewGroup.getScrollY()) + childAt.getTranslationY();
            float bottom = (childAt.getBottom() - viewGroup.getScrollY()) + childAt.getTranslationY();
            float f16 = pointF.x;
            if (left <= f16 && f16 <= right) {
                float f17 = pointF.y;
                if (top <= f17 && f17 <= bottom) {
                    pointF.offset(-left, -top);
                    return childAt;
                }
            }
            if (childAt instanceof ViewGroup) {
                ViewGroup viewGroup2 = (ViewGroup) childAt;
                if (viewGroup2.getClipChildren()) {
                    continue;
                } else {
                    pointF.offset(-left, -top);
                    View viewC = c(viewGroup2, pointF);
                    if (viewC != null) {
                        return viewC;
                    }
                    pointF.offset(left, top);
                }
            }
        }
        return null;
    }

    @Override // android.view.View
    public void computeScroll() {
        OverScroller overScroller = this.f185902g;
        if (overScroller.computeScrollOffset()) {
            int currY = overScroller.getCurrY();
            if (this.f185908p && currY == 1) {
                currY = 0;
            }
            scrollTo(0, currY);
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(this);
            return;
        }
        this.f185908p = false;
        if (!this.f185909q || this.f185904i) {
            return;
        }
        this.f185909q = false;
        this.f185910r = false;
        x4 x4Var = this.scrollConsumer;
        if (x4Var != null) {
            x4Var.b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00a8  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.o.g(r8, r0)
            boolean r0 = r7.f185901f
            r1 = 0
            if (r0 != 0) goto L11
            r7.f185904i = r1
            boolean r8 = super.dispatchTouchEvent(r8)
            return r8
        L11:
            android.graphics.PointF r0 = new android.graphics.PointF
            float r2 = r8.getX()
            float r3 = r8.getY()
            r0.<init>(r2, r3)
            float r2 = r8.getY()
            int r3 = r7.getScrollY()
            int r3 = -r3
            float r3 = (float) r3
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 >= 0) goto L31
            android.view.View r2 = r7.c(r7, r0)
            goto L32
        L31:
            r2 = 0
        L32:
            tw4.k5 r3 = r7.f185900e
            if (r3 == 0) goto L3b
            boolean r3 = r3.E0()
            goto L3c
        L3b:
            r3 = r1
        L3c:
            r7.f185911s = r3
            tw4.j5 r3 = r7.f185899d
            if (r3 == 0) goto L47
            boolean r3 = r3.x5()
            goto L48
        L47:
            r3 = r1
        L48:
            r7.f185912t = r3
            int r3 = r8.getAction()
            r4 = 3
            r5 = 1
            if (r3 == 0) goto L5a
            if (r3 == r5) goto L57
            if (r3 == r4) goto L57
            goto L74
        L57:
            r7.f185904i = r1
            goto L74
        L5a:
            r7.f185904i = r5
            r7.f185905m = r1
            r7.f185906n = r1
            r7.f185907o = r1
            r7.f185910r = r1
            r7.f185908p = r1
            r7.f185909q = r1
            android.widget.OverScroller r3 = r7.f185902g
            r3.forceFinished(r5)
            tw4.x4 r3 = r7.scrollConsumer
            if (r3 == 0) goto L74
            r3.a()
        L74:
            tw4.a5 r3 = new tw4.a5
            r3.<init>(r7, r8, r2, r0)
            if (r2 == 0) goto L8a
            boolean r6 = r7.f185906n
            if (r6 != 0) goto L8a
            boolean r6 = r7.f185905m
            if (r6 != 0) goto L8a
            boolean r0 = r7.b(r2, r8, r0)
            if (r0 == 0) goto L8a
            return r5
        L8a:
            g4.u r0 = r7.f185903h
            boolean r0 = r0.a(r8)
            r7.f185905m = r0
            int r0 = r8.getAction()
            if (r0 == r5) goto La8
            r2 = 2
            if (r0 == r2) goto L9e
            if (r0 == r4) goto La8
            goto Lba
        L9e:
            boolean r0 = r7.f185905m
            if (r0 == 0) goto Lba
            r7.f185906n = r5
            r3.invoke()
            goto Lba
        La8:
            tw4.x4 r0 = r7.scrollConsumer
            if (r0 == 0) goto Lb3
            boolean r2 = r7.f185910r
            boolean r4 = r7.f185906n
            r0.d(r2, r4)
        Lb3:
            boolean r0 = r7.f185905m
            if (r0 == 0) goto Lba
            r3.invoke()
        Lba:
            boolean r0 = r7.f185905m
            if (r0 != 0) goto Lc8
            boolean r0 = r7.f185906n
            if (r0 != 0) goto Lc8
            boolean r8 = super.dispatchTouchEvent(r8)
            if (r8 == 0) goto Lc9
        Lc8:
            r1 = r5
        Lc9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.base.MMOverScrollView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final x4 getScrollConsumer() {
        return this.scrollConsumer;
    }

    public final y4 getViewProvider() {
        return this.viewProvider;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    public void scrollTo(int i16, int i17) {
        int scrollY = i17 - getScrollY();
        super.scrollTo(i16, i17);
        x4 x4Var = this.scrollConsumer;
        if (x4Var != null) {
            x4Var.c(scrollY);
        }
    }

    public final void setAtBottomCallBack(j5 callBack) {
        o.g(callBack, "callBack");
        this.f185899d = callBack;
    }

    public final void setAtTopCallBack(k5 callBack) {
        o.g(callBack, "callBack");
        this.f185900e = callBack;
    }

    public final void setEnableGesture(boolean z16) {
        this.f185901f = z16;
    }

    public final void setScrollConsumer(x4 x4Var) {
        this.scrollConsumer = x4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMOverScrollView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f185901f = true;
        this.f185902g = new OverScroller(context, new b());
        b5 b5Var = new b5(this);
        this.viewProvider = b5Var;
        this.scrollConsumer = new z4(b5Var);
        this.f185903h = new u(context, new w4(this));
        setClipChildren(false);
        setClipToPadding(false);
    }
}
