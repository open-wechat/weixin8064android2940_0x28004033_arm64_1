package y62;

import android.animation.Animator;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes9.dex */
public final class vp implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f432014d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f432015e;

    public vp(er erVar, di5.a aVar) {
        this.f432014d = erVar;
        this.f432015e = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        ConstraintLayout constraintLayout = this.f432014d.E;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        di5.a aVar = this.f432015e;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a6  */
    @Override // android.animation.Animator.AnimatorListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAnimationEnd(android.animation.Animator r17) {
        /*
            r16 = this;
            r1 = r16
            java.lang.String r0 = "p0"
            r2 = r17
            kotlin.jvm.internal.o.g(r2, r0)
            y62.er r0 = r1.f432014d
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.E
            if (r0 != 0) goto L11
            goto L16
        L11:
            r2 = 8
            r0.setVisibility(r2)
        L16:
            y62.er r0 = r1.f432014d
            zd2.g6 r0 = r0.D
            if (r0 == 0) goto L25
            kotlinx.coroutines.e1 r0 = r0.f443808d
            if (r0 == 0) goto L25
            r2 = 0
            r3 = 1
            kotlinx.coroutines.o2.a(r0, r2, r3, r2)
        L25:
            y62.er r0 = r1.f432014d
            java.lang.Object r2 = r0.f430565u
            monitor-enter(r2)
            java.util.ArrayList r3 = r0.f430569y     // Catch: java.lang.Throwable -> Lb8
            int r3 = r3.size()     // Catch: java.lang.Throwable -> Lb8
            if (r3 <= 0) goto Laf
            java.util.ArrayList r3 = r0.f430569y     // Catch: java.lang.Throwable -> Lb8
            int r3 = r3.size()     // Catch: java.lang.Throwable -> Lb8
            if (r3 < 0) goto Laf
            r4 = 0
            r5 = r4
        L3c:
            int r6 = r0.f430564t     // Catch: java.lang.Throwable -> Lb8
            int r6 = r6 + r5
            boolean r7 = r0.e4(r6)     // Catch: java.lang.Throwable -> Lb8
            if (r7 == 0) goto La6
            r0.f430564t = r6     // Catch: java.lang.Throwable -> Lb8
            java.util.ArrayList r7 = r0.f430569y     // Catch: java.lang.Throwable -> Lb8
            int r8 = r7.size()     // Catch: java.lang.Throwable -> Lb8
            int r8 = r6 % r8
            java.lang.Object r7 = r7.get(r8)     // Catch: java.lang.Throwable -> Lb8
            c75.c r7 = (c75.c) r7     // Catch: java.lang.Throwable -> Lb8
            r0.f430562r = r7     // Catch: java.lang.Throwable -> Lb8
            com.tencent.mm.view.RecyclerHorizontalViewPager r7 = r0.f430558n     // Catch: java.lang.Throwable -> Lb8
            if (r7 == 0) goto La6
            java.util.ArrayList r15 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb8
            r15.<init>()     // Catch: java.lang.Throwable -> Lb8
            java.lang.ThreadLocal r8 = je0.c.f279565a     // Catch: java.lang.Throwable -> Lb8
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> Lb8
            r15.add(r6)     // Catch: java.lang.Throwable -> Lb8
            java.util.Collections.reverse(r15)     // Catch: java.lang.Throwable -> Lb8
            java.lang.Object[] r9 = r15.toArray()     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r10 = "com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$hideTipsAnimate$1$1$2"
            java.lang.String r11 = "onAnimationEnd"
            java.lang.String r12 = "(Landroid/animation/Animator;)V"
            java.lang.String r13 = "Undefined"
            java.lang.String r14 = "scrollToPosition"
            java.lang.String r6 = "(I)V"
            r8 = r7
            r17 = r0
            r0 = r15
            r15 = r6
            ie0.a.d(r8, r9, r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> Lb8
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> Lb8
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> Lb8
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> Lb8
            r7.Z0(r0)     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r9 = "com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$hideTipsAnimate$1$1$2"
            java.lang.String r10 = "onAnimationEnd"
            java.lang.String r11 = "(Landroid/animation/Animator;)V"
            java.lang.String r12 = "Undefined"
            java.lang.String r13 = "scrollToPosition"
            java.lang.String r14 = "(I)V"
            r8 = r7
            ie0.a.f(r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> Lb8
            goto La8
        La6:
            r17 = r0
        La8:
            if (r5 == r3) goto Laf
            int r5 = r5 + 1
            r0 = r17
            goto L3c
        Laf:
            monitor-exit(r2)
            di5.a r0 = r1.f432015e
            if (r0 == 0) goto Lb7
            r0.invoke()
        Lb7:
            return
        Lb8:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.vp.onAnimationEnd(android.animation.Animator):void");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }
}
