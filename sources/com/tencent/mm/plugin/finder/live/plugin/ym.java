package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.ViewGroup;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public final class ym extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kn f109158d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f109159e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f109160f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ld2.g1 f109161g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ym(kn knVar, kotlin.jvm.internal.h0 h0Var, ViewGroup viewGroup, ld2.g1 g1Var) {
        super(0);
        this.f109158d = knVar;
        this.f109159e = h0Var;
        this.f109160f = viewGroup;
        this.f109161g = g1Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        AtomicBoolean atomicBoolean;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "replaceBullet ui thread: target BulletShowingInfo=" + this.f109158d.A.get(this.f109159e.f292782d) + ", origin BulletShowingInfo=" + this.f109158d.A.get(this.f109160f) + ", giftShowInfo=" + this.f109161g, null);
        ValueAnimator valueAnimator = (ValueAnimator) ((ConcurrentHashMap) this.f109158d.B).get(this.f109159e.f292782d);
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = (ValueAnimator) ((ConcurrentHashMap) this.f109158d.C).get(this.f109159e.f292782d);
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            valueAnimator2.cancel();
        }
        this.f109158d.I.removeCallbacksAndMessages(this.f109159e.f292782d);
        boolean z16 = false;
        this.f109158d.f107197J = false;
        if (!kotlin.jvm.internal.o.b(this.f109159e.f292782d, this.f109160f)) {
            dm dmVar = (dm) this.f109158d.A.get(this.f109160f);
            if (dmVar != null && (atomicBoolean = dmVar.f106402d) != null && atomicBoolean.get()) {
                z16 = true;
            }
            if (!z16) {
                ValueAnimator valueAnimator3 = (ValueAnimator) ((ConcurrentHashMap) this.f109158d.B).get(this.f109160f);
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    valueAnimator3.cancel();
                }
                ValueAnimator valueAnimator4 = (ValueAnimator) ((ConcurrentHashMap) this.f109158d.C).get(this.f109160f);
                if (valueAnimator4 != null && !valueAnimator4.isRunning()) {
                    valueAnimator4.start();
                }
            }
        }
        kn knVar = this.f109158d;
        kn.S1(knVar, (dm) knVar.A.get(this.f109159e.f292782d), this.f109161g, false, 4, null);
        ValueAnimator valueAnimator5 = (ValueAnimator) ((ConcurrentHashMap) this.f109158d.B).get(this.f109159e.f292782d);
        if (valueAnimator5 != null) {
            valueAnimator5.start();
        }
        dm dmVar2 = (dm) this.f109158d.A.get(this.f109159e.f292782d);
        if (dmVar2 != null) {
            dmVar2.f106416r = nt0.kc.c();
        }
        this.f109158d.v1(null);
        return oh5.f0.f319900a;
    }
}
