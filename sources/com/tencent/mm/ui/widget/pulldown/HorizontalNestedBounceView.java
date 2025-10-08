package com.tencent.mm.ui.widget.pulldown;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import g4.j0;
import g4.m0;
import g4.o1;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;
import p55.b0;
import p55.f;
import p55.h;
import p55.i;
import p55.k;
import p55.l;
import p55.x;
import ph5.v;
import s55.a;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0003:\u0001NB\u001b\u0012\u0006\u0010I\u001a\u00020H\u0012\n\b\u0002\u0010K\u001a\u0004\u0018\u00010J\u00a2\u0006\u0004\bL\u0010MJ\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010\n\u001a\u00020\tH\u0016R\"\u0010\u0011\u001a\u00020\u00058\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\t8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010'\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0017\u00104\u001a\u00020\u00048\u0006\u00a2\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R$\u0010<\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010@\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b=\u0010\u0013\u001a\u0004\b>\u0010\u0015\"\u0004\b?\u0010\u0017R\"\u0010B\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bA\u0010\f\u001a\u0004\bB\u0010\u000e\"\u0004\bC\u0010\u0010R\"\u0010D\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bD\u0010\f\u001a\u0004\bD\u0010\u000e\"\u0004\bE\u0010\u0010R\"\u0010F\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bF\u0010\f\u001a\u0004\bF\u0010\u000e\"\u0004\bG\u0010\u0010\u00a8\u0006O"}, d2 = {"Lcom/tencent/mm/ui/widget/pulldown/HorizontalNestedBounceView;", "Landroid/widget/FrameLayout;", "Lg4/j0;", "", "Lp55/l;", "", "enable", "Loh5/f0;", "setBounce", "", "getNestedScrollAxes", "d", "Z", "getMIsEnabled", "()Z", "setMIsEnabled", "(Z)V", "mIsEnabled", "n", "I", "getMPullDownEnableFlag", "()I", "setMPullDownEnableFlag", "(I)V", "mPullDownEnableFlag", "Lp55/k;", "o", "Lp55/k;", "getCustomNestedChild", "()Lp55/k;", "setCustomNestedChild", "(Lp55/k;)V", "customNestedChild", "Ljava/util/LinkedList;", "Lp55/i;", "p", "Ljava/util/LinkedList;", "getMBounceOffsetChangedListeners", "()Ljava/util/LinkedList;", "mBounceOffsetChangedListeners", "Lp55/h;", "q", "Lp55/h;", "getMOverscrollListener", "()Lp55/h;", "setMOverscrollListener", "(Lp55/h;)V", "mOverscrollListener", "r", "Lp55/l;", "getScrollMode", "()Lp55/l;", "scrollMode", "Landroid/widget/ScrollView;", "s", "Landroid/widget/ScrollView;", "getMCompatScrollViewChild", "()Landroid/widget/ScrollView;", "setMCompatScrollViewChild", "(Landroid/widget/ScrollView;)V", "mCompatScrollViewChild", "u", "getLastType", "setLastType", "lastType", BaseSwitches.V, "isFlinging", "setFlinging", "isAtStartWhenIntercept", "setAtStartWhenIntercept", "isAtEndWhenIntercept", "setAtEndWhenIntercept", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "p55/f", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class HorizontalNestedBounceView extends FrameLayout implements j0, l {

    /* renamed from: d, reason: from kotlin metadata */
    public boolean mIsEnabled;

    /* renamed from: e */
    public final Interpolator f198999e;

    /* renamed from: f */
    public ValueAnimator f199000f;

    /* renamed from: g */
    public OverScroller f199001g;

    /* renamed from: h */
    public int f199002h;

    /* renamed from: i */
    public int f199003i;

    /* renamed from: m */
    public View f199004m;

    /* renamed from: n, reason: from kotlin metadata */
    public int mPullDownEnableFlag;

    /* renamed from: o, reason: from kotlin metadata */
    public k customNestedChild;

    /* renamed from: p, reason: from kotlin metadata */
    public final LinkedList mBounceOffsetChangedListeners;

    /* renamed from: q, reason: from kotlin metadata */
    public h mOverscrollListener;

    /* renamed from: r, reason: from kotlin metadata */
    public final l scrollMode;

    /* renamed from: s, reason: from kotlin metadata */
    public ScrollView mCompatScrollViewChild;

    /* renamed from: t */
    public final m0 f199011t;

    /* renamed from: u, reason: from kotlin metadata */
    public int lastType;

    /* renamed from: v */
    public boolean isFlinging;

    /* renamed from: w */
    public f f199014w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalNestedBounceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.mIsEnabled = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f352113o);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.mIsEnabled = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f198999e = new DecelerateInterpolator(x.f324501a);
        this.mPullDownEnableFlag = 3;
        this.mBounceOffsetChangedListeners = new LinkedList();
        this.mOverscrollListener = new h();
        this.scrollMode = x.f324509i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        this.f199011t = new m0(this);
    }

    private static /* synthetic */ void getMDirectionToEnd$annotations() {
    }

    @Override // g4.j0
    public boolean C(View child, View target, int i16, int i17) {
        o.g(child, "child");
        o.g(target, "target");
        if (x.f324510j) {
            b0.b(child);
            b0.a(child);
        }
        if (!this.mIsEnabled) {
            return false;
        }
        this.lastType = i17;
        this.isFlinging = false;
        return (i16 & 1) != 0;
    }

    @Override // p55.l
    public void a(View view, int i16) {
        if (x.f324510j && view != null) {
            view.hashCode();
        }
        ((rb.a) this.scrollMode).a(view, i16);
        Iterator it = this.mBounceOffsetChangedListeners.iterator();
        while (it.hasNext()) {
            ((i) it.next()).e(i16);
        }
    }

    @Override // p55.l
    public int b(View view) {
        return ((rb.a) this.scrollMode).b(view);
    }

    @Override // p55.l
    public int c(View view) {
        return ((rb.a) this.scrollMode).c(view);
    }

    @Override // p55.l
    public int d(View view) {
        return ((rb.a) this.scrollMode).d(view);
    }

    @Override // g4.j0
    public void e(View child, View target, int i16, int i17) {
        OverScroller overScroller;
        o.g(child, "child");
        o.g(target, "target");
        this.f199011t.a(child, target, i16, i17);
        if (x.f324510j) {
            target.toString();
            target.isNestedScrollingEnabled();
        }
        this.f199004m = target;
        if (i17 == 0) {
            k(child);
        }
        if (i17 == 0 && (overScroller = this.f199001g) != null) {
            overScroller.forceFinished(true);
        }
        if ((i16 & 2) != 0) {
            this.f199002h = 2;
            this.f199003i = 1;
        } else {
            this.f199002h = 8;
            this.f199003i = 4;
        }
    }

    public void f(View target, int i16, int i17, int[] iArr) {
        o.g(target, "target");
        if (x.f324510j) {
            Objects.toString(iArr != null ? v.e(iArr) : null);
        }
        this.isFlinging = false;
        h hVar = this.mOverscrollListener;
        if (i16 != 0) {
            requestDisallowInterceptTouchEvent(true);
        }
        if (i16 >= 0) {
            if (i16 <= 0 || !hVar.a(this, target, this.f199003i)) {
                return;
            }
            if (i17 == 0) {
                h(target, i16, b(target), 0);
                return;
            }
            OverScroller overScroller = this.f199001g;
            if (overScroller != null && overScroller.computeScrollOffset() && Math.abs(overScroller.getCurrVelocity()) >= Math.abs(hVar.c(this, target, this.f199003i)) && d(target) > hVar.b(this, target, this.f199003i)) {
                h(target, i16, hVar.b(this, target, this.f199003i), d(target));
                return;
            }
            o1.o(target, 1);
            if (overScroller != null) {
                overScroller.forceFinished(true);
                return;
            }
            return;
        }
        if (hVar.a(this, target, this.f199002h)) {
            if (i17 == 0) {
                h(target, i16, 0, c(target));
                return;
            }
            OverScroller overScroller2 = this.f199001g;
            if (overScroller2 != null) {
                overScroller2.computeScrollOffset();
            }
            if (overScroller2 != null) {
                overScroller2.getCurrVelocity();
            }
            int iB = hVar.b(this, target, this.f199002h);
            int iD = d(target);
            int iAbs = Math.abs(hVar.c(this, target, this.f199002h));
            if (overScroller2 != null && overScroller2.computeScrollOffset() && Math.abs(overScroller2.getCurrVelocity()) >= iAbs && iD < iB) {
                h(target, i16, iD, hVar.b(this, target, this.f199002h));
                return;
            }
            o1.o(target, 1);
            if (overScroller2 != null) {
                overScroller2.forceFinished(true);
            }
        }
    }

    @Override // g4.j0
    public void g(View target, int i16) {
        o.g(target, "target");
        if (x.f324510j) {
            target.hashCode();
            d(target);
        }
        this.f199011t.b(target, i16);
        OverScroller overScroller = this.f199001g;
        if (i16 != 0) {
            if (d(target) != 0) {
                i(target);
                return;
            }
            return;
        }
        if (x.f324510j) {
            if (overScroller != null) {
                overScroller.computeScrollOffset();
            }
            if (overScroller != null) {
                overScroller.getCurrVelocity();
            }
            if (overScroller != null) {
                overScroller.getCurrX();
            }
            if (overScroller != null) {
                overScroller.getStartX();
            }
        }
        if (d(target) != 0) {
            if (overScroller == null) {
                i(target);
                return;
            } else if (!overScroller.computeScrollOffset()) {
                i(target);
                return;
            } else {
                if (this.isFlinging) {
                    i(target);
                    return;
                }
                return;
            }
        }
        if (this.isFlinging && overScroller != null && overScroller.computeScrollOffset()) {
            if (this.f199014w == null) {
                this.f199014w = new f(this, overScroller, target);
            }
            f fVar = this.f199014w;
            if (fVar != null) {
                fVar.f324476f = fVar.f324474d.getCurrX();
                fVar.f324477g.postOnAnimation(fVar);
            }
        }
    }

    public final k getCustomNestedChild() {
        return this.customNestedChild;
    }

    public final int getLastType() {
        return this.lastType;
    }

    public final LinkedList<i> getMBounceOffsetChangedListeners() {
        return this.mBounceOffsetChangedListeners;
    }

    public final ScrollView getMCompatScrollViewChild() {
        return this.mCompatScrollViewChild;
    }

    public final boolean getMIsEnabled() {
        return this.mIsEnabled;
    }

    public final h getMOverscrollListener() {
        return this.mOverscrollListener;
    }

    public final int getMPullDownEnableFlag() {
        return this.mPullDownEnableFlag;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        m0 m0Var = this.f199011t;
        return m0Var.f235916b | m0Var.f235915a;
    }

    public final l getScrollMode() {
        return this.scrollMode;
    }

    public final int h(View child, int i16, int i17, int i18) {
        int iB;
        int iD = d(child);
        o.g(child, "child");
        this.mOverscrollListener.getClass();
        int i19 = x.f324504d;
        float fAbs = i19 + ((x.f324505e - i19) * ((Math.abs(d(child)) * 1.0f) / child.getWidth()));
        int i26 = iD - ((int) ((i16 / ((fAbs > 0.0f ? 1 : (fAbs == 0.0f ? 0 : -1)) == 0 ? 1.0f : fAbs)) + 0.5f));
        int iD2 = d(child);
        if (!(i17 <= iD2 && iD2 <= i18) || iD2 == (iB = a4.a.b(i26, i17, i18))) {
            return 0;
        }
        a(child, iB);
        return iD2 - iB;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(android.view.View r6) {
        /*
            r5 = this;
            java.lang.String r0 = "child"
            kotlin.jvm.internal.o.g(r6, r0)
            boolean r0 = p55.x.f324510j
            if (r0 == 0) goto Lc
            r6.hashCode()
        Lc:
            int r0 = r5.d(r6)
            if (r0 != 0) goto L13
            return
        L13:
            p55.h r1 = r5.mOverscrollListener
            r1.getClass()
            android.animation.ValueAnimator r1 = r5.f199000f
            r2 = 0
            if (r1 != 0) goto L25
            int[] r1 = new int[r2]
            android.animation.ValueAnimator r1 = android.animation.ValueAnimator.ofInt(r1)
            r5.f199000f = r1
        L25:
            android.animation.ValueAnimator r1 = r5.f199000f
            if (r1 == 0) goto L31
            boolean r1 = r1.isStarted()
            r3 = 1
            if (r1 != r3) goto L31
            goto L32
        L31:
            r3 = r2
        L32:
            if (r3 == 0) goto L35
            return
        L35:
            android.animation.ValueAnimator r1 = r5.f199000f
            if (r1 == 0) goto L3c
            r1.removeAllUpdateListeners()
        L3c:
            android.animation.ValueAnimator r1 = r5.f199000f
            if (r1 == 0) goto L48
            p55.g r3 = new p55.g
            r3.<init>(r5, r6)
            r1.addUpdateListener(r3)
        L48:
            int r1 = java.lang.Math.abs(r0)
            float r1 = (float) r1
            r3 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 * r3
            int r6 = r5.c(r6)
            float r6 = (float) r6
            float r1 = r1 / r6
            int r6 = p55.x.f324502b
            float r6 = (float) r6
            float r1 = r1 * r6
            android.animation.ValueAnimator r6 = r5.f199000f
            if (r6 != 0) goto L5f
            goto L6a
        L5f:
            int r1 = (int) r1
            int r3 = p55.x.f324503c
            int r1 = java.lang.Math.max(r1, r3)
            long r3 = (long) r1
            r6.setDuration(r3)
        L6a:
            android.animation.ValueAnimator r6 = r5.f199000f
            if (r6 != 0) goto L6f
            goto L74
        L6f:
            android.view.animation.Interpolator r1 = r5.f198999e
            r6.setInterpolator(r1)
        L74:
            android.animation.ValueAnimator r6 = r5.f199000f
            if (r6 == 0) goto L7f
            int[] r0 = new int[]{r0, r2}
            r6.setIntValues(r0)
        L7f:
            android.animation.ValueAnimator r6 = r5.f199000f
            if (r6 == 0) goto L86
            r6.start()
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.pulldown.HorizontalNestedBounceView.i(android.view.View):void");
    }

    @Override // g4.j0
    public void j(View target, int i16, int i17, int i18, int i19, int i26) {
        o.g(target, "target");
        f(target, i18, i26, null);
    }

    public void k(View child) {
        ValueAnimator valueAnimator;
        o.g(child, "child");
        ValueAnimator valueAnimator2 = this.f199000f;
        if (valueAnimator2 != null) {
            boolean z16 = false;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                z16 = true;
            }
            if (z16 && (valueAnimator = this.f199000f) != null) {
                valueAnimator.cancel();
            }
        }
        this.mOverscrollListener.getClass();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View target, float f16, float f17, boolean z16) {
        o.g(target, "target");
        return super.onNestedFling(target, f16, f17, z16);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View target, float f16, float f17) {
        o.g(target, "target");
        if (this.f199001g == null) {
            this.f199001g = new OverScroller(getContext());
        }
        OverScroller overScroller = this.f199001g;
        if (overScroller != null) {
            overScroller.fling(0, 0, (int) f16, 0, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        }
        this.isFlinging = true;
        return super.onNestedPreFling(target, f16, f17);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View target, int i16, int i17, int[] consumed) {
        o.g(target, "target");
        o.g(consumed, "consumed");
        s(target, i16, i17, consumed, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View target, int i16, int i17, int i18, int i19) {
        o.g(target, "target");
        j(target, i16, i17, i18, i19, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View child, View target, int i16) {
        o.g(child, "child");
        o.g(target, "target");
        e(child, target, i16, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View child, View target, int i16) {
        o.g(child, "child");
        o.g(target, "target");
        return C(child, target, i16, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View target) {
        o.g(target, "target");
        g(target, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z16) {
        super.requestDisallowInterceptTouchEvent(z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0036  */
    @Override // g4.j0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(android.view.View r4, int r5, int r6, int[] r7, int r8) {
        /*
            r3 = this;
            java.lang.String r6 = "target"
            kotlin.jvm.internal.o.g(r4, r6)
            java.lang.String r6 = "consumed"
            kotlin.jvm.internal.o.g(r7, r6)
            r3.k(r4)
            r6 = 0
            r8 = r7[r6]
            p55.h r8 = r3.mOverscrollListener
            if (r5 == 0) goto L53
            if (r5 >= 0) goto L25
            int r0 = r3.f199002h
            boolean r8 = r8.a(r3, r3, r0)
            if (r8 != 0) goto L1f
            goto L53
        L1f:
            int r8 = r3.d(r4)
            r0 = r6
            goto L34
        L25:
            int r0 = r3.f199003i
            boolean r8 = r8.a(r3, r3, r0)
            if (r8 != 0) goto L2e
            goto L53
        L2e:
            int r8 = r3.d(r4)
            r0 = r8
            r8 = r6
        L34:
            if (r8 >= r0) goto L53
            int r1 = r3.d(r4)
            int r1 = r1 - r5
            int r5 = r3.d(r4)
            if (r8 > r5) goto L45
            if (r5 > r0) goto L45
            r2 = 1
            goto L46
        L45:
            r2 = r6
        L46:
            if (r2 == 0) goto L53
            int r8 = a4.a.b(r1, r8, r0)
            if (r5 == r8) goto L53
            r3.a(r4, r8)
            int r5 = r5 - r8
            goto L54
        L53:
            r5 = r6
        L54:
            r7[r6] = r5
            boolean r4 = p55.x.f324510j
            if (r4 == 0) goto L61
            java.util.List r4 = ph5.v.e(r7)
            r4.toString()
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.pulldown.HorizontalNestedBounceView.s(android.view.View, int, int, int[], int):void");
    }

    public final void setAtEndWhenIntercept(boolean z16) {
    }

    public final void setAtStartWhenIntercept(boolean z16) {
    }

    public final void setBounce(boolean z16) {
        this.mIsEnabled = z16;
    }

    public final void setCustomNestedChild(k kVar) {
        this.customNestedChild = kVar;
    }

    public final void setFlinging(boolean z16) {
        this.isFlinging = z16;
    }

    public final void setLastType(int i16) {
        this.lastType = i16;
    }

    public final void setMCompatScrollViewChild(ScrollView scrollView) {
        this.mCompatScrollViewChild = scrollView;
    }

    public final void setMIsEnabled(boolean z16) {
        this.mIsEnabled = z16;
    }

    public final void setMOverscrollListener(h hVar) {
        o.g(hVar, "<set-?>");
        this.mOverscrollListener = hVar;
    }

    public final void setMPullDownEnableFlag(int i16) {
        this.mPullDownEnableFlag = i16;
    }
}
