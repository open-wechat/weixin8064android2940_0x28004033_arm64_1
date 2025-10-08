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
import p55.a0;
import p55.b0;
import p55.i;
import p55.k;
import p55.l;
import p55.x;
import p55.y;
import ph5.v;
import s55.a;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0003:\u0001MB\u001b\u0012\u0006\u0010H\u001a\u00020G\u0012\n\b\u0002\u0010J\u001a\u0004\u0018\u00010I\u00a2\u0006\u0004\bK\u0010LJ\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010\n\u001a\u00020\tH\u0016R\"\u0010\u0011\u001a\u00020\u00058\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\t8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010'\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010-\u001a\u00020(8\u0006\u00a2\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R$\u00105\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00107\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b6\u0010\f\u001a\u0004\b7\u0010\u000e\"\u0004\b8\u0010\u0010R\"\u0010:\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b9\u0010\f\u001a\u0004\b:\u0010\u000e\"\u0004\b;\u0010\u0010R\"\u0010?\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b<\u0010\u0013\u001a\u0004\b=\u0010\u0015\"\u0004\b>\u0010\u0017R\"\u0010A\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b@\u0010\f\u001a\u0004\bA\u0010\u000e\"\u0004\bB\u0010\u0010R\"\u0010F\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bC\u0010\u0013\u001a\u0004\bD\u0010\u0015\"\u0004\bE\u0010\u0017\u00a8\u0006N"}, d2 = {"Lcom/tencent/mm/ui/widget/pulldown/NestedBounceView;", "Landroid/widget/FrameLayout;", "Lg4/j0;", "", "Lp55/l;", "", "enable", "Loh5/f0;", "setBounce", "", "getNestedScrollAxes", "d", "Z", "getMIsEnabled", "()Z", "setMIsEnabled", "(Z)V", "mIsEnabled", "n", "I", "getMPullDownEnableFlag", "()I", "setMPullDownEnableFlag", "(I)V", "mPullDownEnableFlag", "Lp55/k;", "o", "Lp55/k;", "getCustomNestedChild", "()Lp55/k;", "setCustomNestedChild", "(Lp55/k;)V", "customNestedChild", "Ljava/util/LinkedList;", "Lp55/i;", "p", "Ljava/util/LinkedList;", "getMBounceOffsetChangedListeners", "()Ljava/util/LinkedList;", "mBounceOffsetChangedListeners", "Lp55/a0;", "q", "Lp55/a0;", "getMOverscrollListener", "()Lp55/a0;", "mOverscrollListener", "Landroid/widget/ScrollView;", "w", "Landroid/widget/ScrollView;", "getMCompatScrollViewChild", "()Landroid/widget/ScrollView;", "setMCompatScrollViewChild", "(Landroid/widget/ScrollView;)V", "mCompatScrollViewChild", "x", "isAtStartWhenIntercept", "setAtStartWhenIntercept", "y", "isAtEndWhenIntercept", "setAtEndWhenIntercept", "C", "getLastType", "setLastType", "lastType", "D", "isFlinging", "setFlinging", "F", "getLastOffset", "setLastOffset", "lastOffset", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "p55/y", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class NestedBounceView extends FrameLayout implements j0, l {
    public int A;
    public final m0 B;

    /* renamed from: C, reason: from kotlin metadata */
    public int lastType;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean isFlinging;
    public y E;

    /* renamed from: F, reason: from kotlin metadata */
    public int lastOffset;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public boolean mIsEnabled;

    /* renamed from: e, reason: collision with root package name */
    public final Interpolator f199016e;

    /* renamed from: f, reason: collision with root package name */
    public ValueAnimator f199017f;

    /* renamed from: g, reason: collision with root package name */
    public OverScroller f199018g;

    /* renamed from: h, reason: collision with root package name */
    public int f199019h;

    /* renamed from: i, reason: collision with root package name */
    public int f199020i;

    /* renamed from: m, reason: collision with root package name */
    public View f199021m;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public int mPullDownEnableFlag;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public k customNestedChild;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final LinkedList mBounceOffsetChangedListeners;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final a0 mOverscrollListener;

    /* renamed from: r, reason: collision with root package name */
    public final int f199026r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f199027s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f199028t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f199029u;

    /* renamed from: v, reason: collision with root package name */
    public int f199030v;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public ScrollView mCompatScrollViewChild;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public boolean isAtStartWhenIntercept;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public boolean isAtEndWhenIntercept;

    /* renamed from: z, reason: collision with root package name */
    public int f199034z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedBounceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.mIsEnabled = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f352113o);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.mIsEnabled = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f199016e = new DecelerateInterpolator(x.f324501a);
        this.mPullDownEnableFlag = 3;
        this.mBounceOffsetChangedListeners = new LinkedList();
        this.mOverscrollListener = new a0();
        this.f199026r = ViewConfiguration.get(context).getScaledTouchSlop();
        this.B = new m0(this);
    }

    private static /* synthetic */ void getMDirectionToEnd$annotations() {
    }

    private final int m(View child, int i16, int i17, int i18) {
        int iB;
        int iD = d(child);
        o.g(child, "child");
        this.mOverscrollListener.getClass();
        int i19 = x.f324504d;
        float fAbs = i19 + ((x.f324505e - i19) * ((Math.abs(d(child)) * 1.0f) / child.getHeight()));
        int i26 = iD - ((int) ((i16 / ((fAbs > 0.0f ? 1 : (fAbs == 0.0f ? 0 : -1)) == 0 ? 1.0f : fAbs)) + 0.5f));
        int iD2 = d(child);
        if (!(i17 <= iD2 && iD2 <= i18) || iD2 == (iB = a4.a.b(i26, i17, i18))) {
            return 0;
        }
        a(child, iB);
        return iD2 - iB;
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
        return (i16 & 2) != 0;
    }

    public void a(View view, int i16) {
        if (x.f324510j && view != null) {
            view.hashCode();
        }
        (x.f324506f == 1 ? x.f324508h : x.f324507g).a(view, i16);
        i(i16);
    }

    @Override // p55.l
    public int b(View view) {
        return (x.f324506f == 1 ? x.f324508h : x.f324507g).b(view);
    }

    @Override // p55.l
    public int c(View view) {
        return (x.f324506f == 1 ? x.f324508h : x.f324507g).c(view);
    }

    @Override // p55.l
    public int d(View view) {
        return (x.f324506f == 1 ? x.f324508h : x.f324507g).d(view);
    }

    @Override // g4.j0
    public void e(View child, View target, int i16, int i17) {
        OverScroller overScroller;
        o.g(child, "child");
        o.g(target, "target");
        this.B.a(child, target, i16, i17);
        if (x.f324510j) {
            target.toString();
            target.isNestedScrollingEnabled();
        }
        this.f199021m = target;
        if (i17 == 0) {
            o(child);
        }
        if (i17 == 0 && (overScroller = this.f199018g) != null) {
            overScroller.forceFinished(true);
        }
        if ((i16 & 2) != 0) {
            this.f199019h = 2;
            this.f199020i = 1;
        } else {
            this.f199019h = 8;
            this.f199020i = 4;
        }
    }

    public void f(i iVar) {
        if (iVar != null) {
            LinkedList linkedList = this.mBounceOffsetChangedListeners;
            if (linkedList.contains(iVar)) {
                return;
            }
            linkedList.add(iVar);
        }
    }

    public void g(View target, int i16) {
        o.g(target, "target");
        if (x.f324510j) {
            target.hashCode();
            d(target);
        }
        this.B.b(target, i16);
        OverScroller overScroller = this.f199018g;
        if (i16 == 0) {
            if (x.f324510j) {
                if (overScroller != null) {
                    overScroller.computeScrollOffset();
                }
                if (overScroller != null) {
                    overScroller.getCurrVelocity();
                }
                if (overScroller != null) {
                    overScroller.getCurrY();
                }
                if (overScroller != null) {
                    overScroller.getStartY();
                }
            }
            if (d(target) != 0) {
                if (overScroller == null || !overScroller.computeScrollOffset() || this.isFlinging) {
                    n(target);
                }
            } else if (this.isFlinging && overScroller != null && overScroller.computeScrollOffset()) {
                if (this.E == null) {
                    this.E = new y(this, overScroller, target);
                }
                y yVar = this.E;
                if (yVar != null) {
                    yVar.f324513f = yVar.f324511d.getCurrY();
                    yVar.f324514g.postOnAnimation(yVar);
                }
            }
        } else if (d(target) != 0) {
            n(target);
        }
        this.f199021m = null;
    }

    public final k getCustomNestedChild() {
        return this.customNestedChild;
    }

    public final int getLastOffset() {
        return this.lastOffset;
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

    public final a0 getMOverscrollListener() {
        return this.mOverscrollListener;
    }

    public final int getMPullDownEnableFlag() {
        return this.mPullDownEnableFlag;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        m0 m0Var = this.B;
        return m0Var.f235916b | m0Var.f235915a;
    }

    public void h(boolean z16) {
        this.mPullDownEnableFlag = z16 ? this.mPullDownEnableFlag | 1 : this.mPullDownEnableFlag & (-2);
    }

    public final void i(int i16) {
        LinkedList linkedList = this.mBounceOffsetChangedListeners;
        if (i16 != 0 && this.lastOffset == 0) {
            int i17 = i16 > 0 ? 1 : 0;
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((i) it.next()).v(i17);
            }
        }
        this.lastOffset = i16;
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            ((i) it5.next()).e(i16);
        }
    }

    @Override // g4.j0
    public void j(View target, int i16, int i17, int i18, int i19, int i26) {
        o.g(target, "target");
        l(target, i19, i26, null);
    }

    public int k(View target, int i16, int i17, int[] consumed, int i18) {
        int iD;
        int iD2;
        int iB;
        o.g(target, "target");
        o.g(consumed, "consumed");
        if (i17 == 0) {
            return 0;
        }
        a0 a0Var = this.mOverscrollListener;
        if (i17 < 0) {
            a0Var.getClass();
            iD2 = d(target);
            iD = 0;
        } else {
            a0Var.getClass();
            iD = d(target);
            iD2 = 0;
        }
        if (iD2 >= iD) {
            return 0;
        }
        int iD3 = d(target) - i17;
        int iD4 = d(target);
        if (!(iD2 <= iD4 && iD4 <= iD) || iD4 == (iB = a4.a.b(iD3, iD2, iD))) {
            return 0;
        }
        a(target, iB);
        return iD4 - iB;
    }

    public void l(View target, int i16, int i17, int[] iArr) {
        o.g(target, "target");
        if (x.f324510j) {
            Objects.toString(iArr != null ? v.e(iArr) : null);
        }
        this.isFlinging = false;
        if (i16 != 0) {
            requestDisallowInterceptTouchEvent(true);
        }
        a0 a0Var = this.mOverscrollListener;
        if (i16 >= 0) {
            if (i16 > 0) {
                a0Var.getClass();
                if (i17 == 0) {
                    m(target, i16, b(target), 0);
                    return;
                }
                OverScroller overScroller = this.f199018g;
                if (overScroller != null && overScroller.computeScrollOffset() && Math.abs(overScroller.getCurrVelocity()) >= Math.abs(a0Var.b(this, target, this.f199020i)) && d(target) > a0Var.a(this, target, this.f199020i)) {
                    m(target, i16, a0Var.a(this, target, this.f199020i), d(target));
                    return;
                }
                o1.o(target, 1);
                if (overScroller != null) {
                    overScroller.forceFinished(true);
                    return;
                }
                return;
            }
            return;
        }
        a0Var.getClass();
        if (i17 == 0) {
            m(target, i16, 0, c(target));
            return;
        }
        OverScroller overScroller2 = this.f199018g;
        if (overScroller2 != null) {
            overScroller2.computeScrollOffset();
        }
        if (overScroller2 != null) {
            overScroller2.getCurrVelocity();
        }
        int iA = a0Var.a(this, target, this.f199019h);
        int iD = d(target);
        int iAbs = Math.abs(a0Var.b(this, target, this.f199019h));
        if (overScroller2 != null && overScroller2.computeScrollOffset() && Math.abs(overScroller2.getCurrVelocity()) >= iAbs && iD < iA) {
            m(target, i16, iD, a0Var.a(this, target, this.f199019h));
            return;
        }
        o1.o(target, 1);
        if (overScroller2 != null) {
            overScroller2.forceFinished(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(android.view.View r6) {
        /*
            r5 = this;
            java.lang.String r0 = "child"
            kotlin.jvm.internal.o.g(r6, r0)
            int r0 = r5.d(r6)
            android.animation.ValueAnimator r1 = r5.f199017f
            if (r1 == 0) goto L10
            r1.isRunning()
        L10:
            boolean r1 = p55.x.f324510j
            if (r1 == 0) goto L17
            r6.hashCode()
        L17:
            if (r0 != 0) goto L1a
            return
        L1a:
            p55.a0 r1 = r5.mOverscrollListener
            r1.getClass()
            android.animation.ValueAnimator r1 = r5.f199017f
            r2 = 0
            if (r1 != 0) goto L2c
            int[] r1 = new int[r2]
            android.animation.ValueAnimator r1 = android.animation.ValueAnimator.ofInt(r1)
            r5.f199017f = r1
        L2c:
            android.animation.ValueAnimator r1 = r5.f199017f
            if (r1 == 0) goto L38
            boolean r1 = r1.isStarted()
            r3 = 1
            if (r1 != r3) goto L38
            goto L39
        L38:
            r3 = r2
        L39:
            if (r3 == 0) goto L3c
            return
        L3c:
            android.animation.ValueAnimator r1 = r5.f199017f
            if (r1 == 0) goto L43
            r1.removeAllUpdateListeners()
        L43:
            android.animation.ValueAnimator r1 = r5.f199017f
            if (r1 == 0) goto L4f
            p55.z r3 = new p55.z
            r3.<init>(r5, r6)
            r1.addUpdateListener(r3)
        L4f:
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
            android.animation.ValueAnimator r6 = r5.f199017f
            if (r6 != 0) goto L66
            goto L71
        L66:
            int r1 = (int) r1
            int r3 = p55.x.f324503c
            int r1 = java.lang.Math.max(r1, r3)
            long r3 = (long) r1
            r6.setDuration(r3)
        L71:
            android.animation.ValueAnimator r6 = r5.f199017f
            if (r6 != 0) goto L76
            goto L7b
        L76:
            android.view.animation.Interpolator r1 = r5.f199016e
            r6.setInterpolator(r1)
        L7b:
            android.animation.ValueAnimator r6 = r5.f199017f
            if (r6 == 0) goto L86
            int[] r0 = new int[]{r0, r2}
            r6.setIntValues(r0)
        L86:
            android.animation.ValueAnimator r6 = r5.f199017f
            if (r6 == 0) goto L8d
            r6.start()
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.pulldown.NestedBounceView.n(android.view.View):void");
    }

    public void o(View child) {
        ValueAnimator valueAnimator;
        o.g(child, "child");
        ValueAnimator valueAnimator2 = this.f199017f;
        if (valueAnimator2 != null) {
            if (o.b(valueAnimator2 != null ? Boolean.valueOf(valueAnimator2.isRunning()) : null, Boolean.TRUE) && (valueAnimator = this.f199017f) != null) {
                valueAnimator.cancel();
            }
        }
        this.mOverscrollListener.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ca A[PHI: r0 r1
  0x00ca: PHI (r0v13 boolean) = (r0v5 boolean), (r0v21 boolean), (r0v21 boolean) binds: [B:84:0x00c7, B:60:0x008b, B:61:0x008d] A[DONT_GENERATE, DONT_INLINE]
  0x00ca: PHI (r1v10 boolean) = (r1v4 boolean), (r1v15 boolean), (r1v15 boolean) binds: [B:84:0x00c7, B:60:0x008b, B:61:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00cc A[PHI: r0 r1
  0x00cc: PHI (r0v18 boolean) = (r0v5 boolean), (r0v5 boolean), (r0v21 boolean) binds: [B:83:0x00c5, B:84:0x00c7, B:61:0x008d] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r1v13 boolean) = (r1v4 boolean), (r1v4 boolean), (r1v15 boolean) binds: [B:83:0x00c5, B:84:0x00c7, B:61:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.pulldown.NestedBounceView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View target, float f16, float f17, boolean z16) {
        o.g(target, "target");
        return super.onNestedFling(target, f16, f17, z16);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View target, float f16, float f17) {
        o.g(target, "target");
        if (this.f199018g == null) {
            this.f199018g = new OverScroller(getContext());
        }
        try {
            OverScroller overScroller = this.f199018g;
            if (overScroller != null) {
                overScroller.fling(0, 0, 0, (int) f17, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
            }
        } catch (Throwable th6) {
            th6.toString();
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

    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bf  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.pulldown.NestedBounceView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z16) {
        super.requestDisallowInterceptTouchEvent(z16);
    }

    @Override // g4.j0
    public void s(View target, int i16, int i17, int[] consumed, int i18) {
        o.g(target, "target");
        o.g(consumed, "consumed");
        o(target);
        int i19 = consumed[1];
        consumed[1] = k(target, i16, i17, consumed, i18);
        if (x.f324510j) {
            v.e(consumed).toString();
        }
    }

    public final void setAtEndWhenIntercept(boolean z16) {
        this.isAtEndWhenIntercept = z16;
    }

    public final void setAtStartWhenIntercept(boolean z16) {
        this.isAtStartWhenIntercept = z16;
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

    public final void setLastOffset(int i16) {
        this.lastOffset = i16;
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

    public final void setMPullDownEnableFlag(int i16) {
        this.mPullDownEnableFlag = i16;
    }
}
