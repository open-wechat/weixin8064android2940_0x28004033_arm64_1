package com.tencent.mm.plugin.appbrand;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;

/* loaded from: classes8.dex */
public final class zb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ObjectAnimator f86938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.page.h7 f86939e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f86940f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f86941g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ cc f86942h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb(ObjectAnimator objectAnimator, com.tencent.mm.plugin.appbrand.page.h7 h7Var, int i16, int i17, cc ccVar) {
        super(0);
        this.f86938d = objectAnimator;
        this.f86939e = h7Var;
        this.f86940f = i16;
        this.f86941g = i17;
        this.f86942h = ccVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f86938d.cancel();
        rd1.n nVar = this.f86939e.R1;
        kotlin.jvm.internal.o.d(nVar);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(nVar.getSecurityTipsTextView(), "textColor", this.f86940f, this.f86941g);
        objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
        objectAnimatorOfInt.setDuration(300L);
        objectAnimatorOfInt.addListener(new yb(objectAnimatorOfInt, this.f86942h));
        objectAnimatorOfInt.start();
        return oh5.f0.f319900a;
    }
}
