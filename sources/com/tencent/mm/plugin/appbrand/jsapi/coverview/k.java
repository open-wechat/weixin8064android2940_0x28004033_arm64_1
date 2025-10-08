package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class k extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ c41.n f75974d;

    /* renamed from: e */
    public final /* synthetic */ n f75975e;

    public k(n nVar, final com.tencent.mm.plugin.appbrand.jsapi.t tVar, final AnimatorSet animatorSet, c41.n nVar2) {
        this.f75975e = nVar;
        this.f75974d = nVar2;
        tVar.p(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.jsapi.coverview.k$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f75976d.b(tVar, animatorSet, this);
            }
        });
    }

    public /* synthetic */ void b(com.tencent.mm.plugin.appbrand.jsapi.t tVar, final AnimatorSet animatorSet, final AnimatorListenerAdapter animatorListenerAdapter) {
        if (tVar.getLifecycleOwner() != null) {
            tVar.getLifecycleOwner().getLifecycle().a(new androidx.lifecycle.x(this) { // from class: com.tencent.mm.plugin.appbrand.jsapi.coverview.JsApiAnimateCoverView$1$1
                @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
                public void onDestroyed() {
                    animatorSet.removeListener(animatorListenerAdapter);
                }
            });
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) throws JSONException {
        this.f75974d.a(this.f75975e.o("ok"));
    }
}
