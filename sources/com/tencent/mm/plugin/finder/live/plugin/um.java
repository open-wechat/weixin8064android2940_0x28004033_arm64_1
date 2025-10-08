package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public final class um implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f108580d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kn f108581e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f108582f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f108583g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f108584h;

    public um(kn knVar, ViewGroup viewGroup, ValueAnimator valueAnimator, boolean z16) {
        this.f108581e = knVar;
        this.f108582f = viewGroup;
        this.f108583g = valueAnimator;
        this.f108584h = z16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f108580d = true;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "BulletInAnimator onAnimationCancel: isCancel=" + this.f108580d + ", bulletShowInfo:" + this.f108581e.A.get(this.f108582f), null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        cb2.m mVar;
        AtomicBoolean atomicBoolean;
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "BulletInAnimator onAnimationEnd: isCancel=" + this.f108580d + ", bulletShowInfo: " + this.f108581e.A.get(this.f108582f), null);
        boolean z16 = false;
        if (this.f108580d) {
            this.f108580d = false;
            return;
        }
        dm dmVar = (dm) this.f108581e.A.get(this.f108582f);
        if (dmVar != null) {
            dmVar.f106403e = true;
        }
        dm dmVar2 = (dm) this.f108581e.A.get(this.f108582f);
        if (dmVar2 != null && (atomicBoolean = dmVar2.f106404f) != null && true == atomicBoolean.get()) {
            z16 = true;
        }
        if (!z16) {
            ValueAnimator valueAnimator = (ValueAnimator) ((ConcurrentHashMap) this.f108581e.C).get(this.f108582f);
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        }
        ValueAnimator valueAnimator2 = this.f108583g;
        if (valueAnimator2 != null) {
            kn knVar = this.f108581e;
            long duration = valueAnimator2.getDuration();
            int i16 = kn.N;
            if (duration != i16 + 500) {
                valueAnimator2.setDuration(i16 + 500);
                valueAnimator2.setEvaluator(new he2.m(500, i16, new sm(knVar)));
            }
        }
        if (!this.f108581e.G.containsKey(this.f108582f) || (mVar = (cb2.m) this.f108581e.G.get(this.f108582f)) == null) {
            return;
        }
        mVar.d();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        cb2.m mVar;
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("BulletInAnimator onAnimationStart: ");
        kn knVar = this.f108581e;
        Map map = knVar.A;
        ViewGroup viewGroup = this.f108582f;
        sb6.append(map.get(viewGroup));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", sb6.toString(), null);
        ah0.v.V(new tm(this.f108584h, viewGroup));
        if (!knVar.G.containsKey(viewGroup) || (mVar = (cb2.m) knVar.G.get(viewGroup)) == null) {
            return;
        }
        mVar.a();
    }
}
