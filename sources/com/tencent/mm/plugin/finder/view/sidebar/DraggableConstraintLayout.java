package com.tencent.mm.plugin.finder.view.sidebar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import no2.a;
import no2.b;
import no2.l;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\tB\u0019\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0015\u0010\u0016B!\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0015\u0010\u0018J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/sidebar/DraggableConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "need", "Loh5/f0;", "setNeedIntercept", "", "angle", "setAngle", "Lno2/a;", "D", "Lno2/a;", "getDragListener", "()Lno2/a;", "setDragListener", "(Lno2/a;)V", "dragListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class DraggableConstraintLayout extends ConstraintLayout {
    public static int L = 45;
    public int A;
    public int B;
    public int C;

    /* renamed from: D, reason: from kotlin metadata */
    public a dragListener;
    public VelocityTracker E;
    public boolean F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f125011J;
    public boolean K;

    /* renamed from: v, reason: collision with root package name */
    public final int f125012v;

    /* renamed from: w, reason: collision with root package name */
    public final int f125013w;

    /* renamed from: x, reason: collision with root package name */
    public final int f125014x;

    /* renamed from: y, reason: collision with root package name */
    public final int f125015y;

    /* renamed from: z, reason: collision with root package name */
    public double f125016z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableConstraintLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f125012v = 8;
        this.f125013w = 8000;
        this.f125014x = 25;
        this.f125015y = 400;
        this.f125016z = Math.tan((L / 180.0f) * 3.141592653589793d);
        this.A = 0;
        this.C = Integer.MAX_VALUE;
        this.G = -1;
        this.K = true;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f125012v = viewConfiguration != null ? viewConfiguration.getScaledTouchSlop() : 8;
        this.f125013w = viewConfiguration != null ? viewConfiguration.getScaledMaximumFlingVelocity() : 8000;
        this.f125014x = is4.a.b(getContext(), 25);
        this.f125015y = is4.a.b(getContext(), 400);
    }

    public final void A(int i16, boolean z16, int i17, int i18, MotionEvent motionEvent) {
        int iAbs = Math.abs(i16);
        int i19 = this.f125012v;
        if (iAbs > i19 && z16) {
            int i26 = i17 - this.H;
            int i27 = i18 - this.I;
            double dAbs = Math.abs(i26 * this.f125016z);
            double d16 = (-1) * dAbs;
            E("checkAngle angleRate:" + this.f125016z + ", x,y:(" + i17 + ", " + i18 + "), lastX,Y:(" + this.H + ", " + this.I + "), x1,y1:(" + i26 + ", " + i27 + "), minY:" + d16 + ", maxY:" + dAbs);
            double d17 = (double) i27;
            if (d17 >= d16 && d17 <= dAbs) {
                this.H = i17;
                this.I = i18;
                this.F = true;
                a aVar = this.dragListener;
                if (aVar != null) {
                    l lVar = ((b) aVar).f313000a;
                    lVar.f313026n = 0.0f;
                    lVar.f313019g.b(lVar.f313021i == 1);
                }
                if (this.E == null) {
                    this.E = VelocityTracker.obtain();
                }
                VelocityTracker velocityTracker = this.E;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
        }
        if (Math.abs(i16) > i19) {
            this.H = i17;
            this.I = i18;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C() {
        /*
            r14 = this;
            no2.a r0 = r14.dragListener
            r1 = 0
            if (r0 == 0) goto L96
            int r2 = r14.f125011J
            int r3 = java.lang.Math.abs(r2)
            int r4 = r14.B
            r5 = 1
            r6 = 0
            if (r3 <= r4) goto L12
            goto L4f
        L12:
            android.view.VelocityTracker r3 = r14.E
            if (r3 == 0) goto L1e
            int r4 = r14.f125013w
            float r4 = (float) r4
            r7 = 1000(0x3e8, float:1.401E-42)
            r3.computeCurrentVelocity(r7, r4)
        L1e:
            android.view.VelocityTracker r3 = r14.E
            if (r3 == 0) goto L29
            int r4 = r14.G
            float r3 = r3.getXVelocity(r4)
            goto L2a
        L29:
            r3 = r6
        L2a:
            int r4 = r14.A
            if (r4 != r5) goto L33
            int r4 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r4 >= 0) goto L39
            goto L37
        L33:
            int r4 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r4 <= 0) goto L39
        L37:
            r4 = r5
            goto L3a
        L39:
            r4 = r1
        L3a:
            int r2 = java.lang.Math.abs(r2)
            int r7 = r14.f125014x
            if (r2 <= r7) goto L51
            if (r4 == 0) goto L51
            float r2 = java.lang.Math.abs(r3)
            int r3 = r14.f125015y
            float r3 = (float) r3
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L51
        L4f:
            r2 = r1
            goto L52
        L51:
            r2 = r5
        L52:
            no2.b r0 = (no2.b) r0
            no2.l r7 = r0.f313000a
            int r0 = r7.f313021i
            r3 = 2
            if (r0 != r5) goto L5d
            if (r2 == 0) goto L61
        L5d:
            if (r0 != r3) goto L63
            if (r2 == 0) goto L63
        L61:
            r0 = r5
            goto L64
        L63:
            r0 = r1
        L64:
            float r9 = r7.f313026n
            int r4 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            no2.d r8 = r7.f313019g
            if (r4 <= 0) goto L8a
            r4 = 1065353216(0x3f800000, float:1.0)
            int r10 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r10 >= 0) goto L8a
            com.tencent.mm.plugin.finder.view.sidebar.DraggableConstraintLayout r3 = r7.f313017e
            r3.A = r1
            if (r2 == 0) goto L7a
            r10 = r6
            goto L7b
        L7a:
            r10 = r4
        L7b:
            no2.i r13 = new no2.i
            r13.<init>(r7, r0)
            r8.getClass()
            r11 = 300(0x12c, double:1.48E-321)
            r8 = r3
            r7.d(r8, r9, r10, r11, r13)
            goto L96
        L8a:
            r7.c(r0)
            int r0 = r7.f313021i
            if (r0 != r3) goto L92
            goto L93
        L92:
            r5 = r1
        L93:
            r8.a(r5)
        L96:
            r14.F = r1
            r0 = -1
            r14.G = r0
            r14.f125011J = r1
            r14.H = r1
            r14.I = r1
            android.view.VelocityTracker r0 = r14.E
            if (r0 == 0) goto La8
            r0.recycle()
        La8:
            r0 = 0
            r14.E = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.sidebar.DraggableConstraintLayout.C():void");
    }

    public final void E(String str) {
        m2.j("lxl layout", str, null);
    }

    public final void F(boolean z16, int i16, int i17) {
        this.A = z16 ? 1 : 2;
        this.C = i17;
        this.B = i16;
        E("enableDrag, dragMode:" + this.A + ", maxTotalDistance:" + i17 + ", springBackDistance:" + i16);
    }

    public final a getDragListener() {
        return this.dragListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a9  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.sidebar.DraggableConstraintLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0109  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.sidebar.DraggableConstraintLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z16) {
        if (this.F) {
            return;
        }
        E("requestDisallowInterceptTouchEvent " + z16);
        super.requestDisallowInterceptTouchEvent(z16);
    }

    public final void setAngle(int i16) {
        this.f125016z = Math.tan(((i16 % 180) / 180.0f) * 3.141592653589793d);
    }

    public final void setDragListener(a aVar) {
        this.dragListener = aVar;
    }

    public final void setNeedIntercept(boolean z16) {
        this.K = z16;
        E("setNeedIntercept, " + this.K);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableConstraintLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f125012v = 8;
        this.f125013w = 8000;
        this.f125014x = 25;
        this.f125015y = 400;
        this.f125016z = Math.tan((L / 180.0f) * 3.141592653589793d);
        this.A = 0;
        this.C = Integer.MAX_VALUE;
        this.G = -1;
        this.K = true;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f125012v = viewConfiguration != null ? viewConfiguration.getScaledTouchSlop() : 8;
        this.f125013w = viewConfiguration != null ? viewConfiguration.getScaledMaximumFlingVelocity() : 8000;
        this.f125014x = is4.a.b(getContext(), 25);
        this.f125015y = is4.a.b(getContext(), 400);
    }
}
