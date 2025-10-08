package com.tencent.mm.feature.finder.live;

import wq4.a21;

/* loaded from: classes9.dex */
public final class u3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s00.u0 f63071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f63072e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(s00.u0 u0Var, long j16) {
        super(0);
        this.f63071d = u0Var;
        this.f63072e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        s00.u0 u0Var = this.f63071d;
        if (u0Var != null) {
            u0Var.onLiveStatusCallback(this.f63072e, 1, new a21());
        }
        return oh5.f0.f319900a;
    }
}
