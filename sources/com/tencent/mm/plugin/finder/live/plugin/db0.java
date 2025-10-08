package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ObjectAnimator;

/* loaded from: classes3.dex */
public final class db0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb0 f106356d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db0(pb0 pb0Var) {
        super(0);
        this.f106356d = pb0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object value = ((oh5.n) this.f106356d.B).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((ObjectAnimator) value).start();
        return oh5.f0.f319900a;
    }
}
