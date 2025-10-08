package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class x5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y5 f113619d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f113620e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(y5 y5Var, d0 d0Var) {
        super(1);
        this.f113619d = y5Var;
        this.f113620e = d0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        ((Number) obj).intValue();
        d0.J(this.f113619d, this.f113620e, false, 0, 6, null);
        this.f113619d.T();
        return oh5.f0.f319900a;
    }
}
