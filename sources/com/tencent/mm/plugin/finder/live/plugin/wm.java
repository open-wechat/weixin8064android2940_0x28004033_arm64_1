package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class wm implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f108904d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kn f108905e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f108906f;

    public wm(kn knVar, ViewGroup viewGroup) {
        this.f108905e = knVar;
        this.f108906f = viewGroup;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f108904d = true;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "BulletOutAnimator onAnimationCancel: isCancel=" + this.f108904d + ", bulletShowInfo:" + this.f108905e.A.get(this.f108906f), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005b  */
    @Override // android.animation.Animator.AnimatorListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAnimationEnd(android.animation.Animator r4) {
        /*
            r3 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.o.g(r4, r0)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "BulletOutAnimator onAnimationEnd: isCancel="
            r4.<init>(r0)
            boolean r0 = r3.f108904d
            r4.append(r0)
            java.lang.String r0 = ", bulletShowInfo: "
            r4.append(r0)
            com.tencent.mm.plugin.finder.live.plugin.kn r0 = r3.f108905e
            java.util.Map r0 = r0.A
            android.view.ViewGroup r1 = r3.f108906f
            java.lang.Object r0 = r0.get(r1)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            r0 = 0
            java.lang.String r1 = "Finder.FinderLiveGiftQueuePlugin"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r0)
            boolean r4 = r3.f108904d
            r0 = 0
            if (r4 == 0) goto L35
            r3.f108904d = r0
            return
        L35:
            com.tencent.mm.plugin.finder.live.plugin.vm r4 = new com.tencent.mm.plugin.finder.live.plugin.vm
            android.view.ViewGroup r1 = r3.f108906f
            com.tencent.mm.plugin.finder.live.plugin.kn r2 = r3.f108905e
            r4.<init>(r1, r2)
            ah0.v.V(r4)
            com.tencent.mm.plugin.finder.live.plugin.kn r4 = r3.f108905e
            java.util.Map r4 = r4.A
            android.view.ViewGroup r1 = r3.f108906f
            java.lang.Object r4 = r4.get(r1)
            com.tencent.mm.plugin.finder.live.plugin.dm r4 = (com.tencent.mm.plugin.finder.live.plugin.dm) r4
            if (r4 == 0) goto L5b
            java.util.concurrent.atomic.AtomicBoolean r4 = r4.f106404f
            if (r4 == 0) goto L5b
            boolean r4 = r4.get()
            r1 = 1
            if (r1 != r4) goto L5b
            goto L5c
        L5b:
            r1 = r0
        L5c:
            if (r1 == 0) goto L62
            com.tencent.mm.plugin.finder.live.plugin.kn r4 = r3.f108905e
            r4.f107197J = r0
        L62:
            com.tencent.mm.plugin.finder.live.plugin.kn r4 = r3.f108905e
            java.util.Map r4 = r4.A
            android.view.ViewGroup r0 = r3.f108906f
            java.lang.Object r4 = r4.get(r0)
            com.tencent.mm.plugin.finder.live.plugin.dm r4 = (com.tencent.mm.plugin.finder.live.plugin.dm) r4
            if (r4 == 0) goto L73
            r4.a()
        L73:
            com.tencent.mm.plugin.finder.live.plugin.kn r4 = r3.f108905e
            r4.H1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.wm.onAnimationEnd(android.animation.Animator):void");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "BulletOutAnimator onAnimationStart: " + this.f108905e.A.get(this.f108906f), null);
    }
}
