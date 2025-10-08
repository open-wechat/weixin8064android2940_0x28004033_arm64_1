package xq0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.mj_publisher.finder.shoot_composing.RecordButton;

/* loaded from: classes6.dex */
public final class y2 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordButton f426849d;

    public y2(RecordButton recordButton) {
        this.f426849d = recordButton;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAnimationEnd(android.animation.Animator r9) {
        /*
            r8 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "playReverseAni record ani >> ani end "
            r9.<init>(r0)
            com.tencent.mm.mj_publisher.finder.shoot_composing.RecordButton r0 = r8.f426849d
            boolean r1 = r0.f65426q
            r9.append(r1)
            java.lang.String r1 = ", "
            r9.append(r1)
            boolean r1 = r0.C
            r9.append(r1)
            java.lang.String r9 = r9.toString()
            java.lang.String r1 = "MicroMsg.RecordButton"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r9, r2)
            boolean r9 = r0.C
            r3 = 0
            if (r9 != 0) goto L30
            r0.f65426q = r3
            return
        L30:
            boolean r9 = r0.f65426q
            if (r9 == 0) goto L40
            xq0.a0 r9 = r0.f65421i
            if (r9 == 0) goto L3d
            xq0.e3 r9 = (xq0.e3) r9
            r9.a()
        L3d:
            r0.f65426q = r3
            goto Lb6
        L40:
            boolean r9 = r0.D
            r4 = 1
            if (r9 == 0) goto L4f
            java.lang.String r9 = "tap to auto record"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r9, r2)
            com.tencent.mm.mj_publisher.finder.shoot_composing.RecordButton.a(r0, r4)
            goto Lb6
        L4f:
            java.lang.String r9 = "tap to take picture"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r9, r2)
            xq0.ba r9 = r0.f65422m
            if (r9 == 0) goto Lb6
            xq0.d3 r9 = (xq0.d3) r9
            xq0.g3 r9 = r9.f426294a
            long r0 = r9.f426379p
            r5 = -1
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            java.lang.String r5 = "MicroMsg.ImproveRecordButtonPlugin"
            if (r2 == 0) goto L85
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r6 = android.os.SystemClock.elapsedRealtime()
            long r6 = r6 - r0
            int r0 = r9.f426378o
            long r0 = (long) r0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 <= 0) goto L76
            goto L85
        L76:
            java.lang.String r9 = com.tencent.mm.sdk.platformtools.c4.b(r4)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.lang.String r0 = "onSimpleTap too often! %s"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r0, r9)
            goto La7
        L85:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.c4.b(r4)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "onSimpleTap %s"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r0)
            com.tencent.mm.mj_publisher.finder.shoot_composing.RecordButton r0 = r9.f426373g
            r0.setTouchEnable(r3)
            xq0.z r0 = r9.f426371e
            com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout r0 = (com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout) r0
            r0.Z0()
            long r0 = android.os.SystemClock.elapsedRealtime()
            r9.f426379p = r0
        La7:
            lp1.f r9 = lp1.g.f299044a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            jp1.u r1 = jp1.u.f281697e
            java.lang.String r2 = "SnsPublishProcess"
            java.lang.String r3 = "endSessionShot"
            r9.j(r2, r3, r0, r1)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xq0.y2.onAnimationEnd(android.animation.Animator):void");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordButton", "playReverseAni record ani >> ani start", null);
        int i16 = RecordButton.G;
        this.f426849d.e();
    }
}
