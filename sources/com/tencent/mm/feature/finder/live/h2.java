package com.tencent.mm.feature.finder.live;

import wq4.a21;

/* loaded from: classes9.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s00.u0 f62877d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f62878e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(s00.u0 u0Var, long j16) {
        super(0);
        this.f62877d = u0Var;
        this.f62878e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        s00.u0 u0Var = this.f62877d;
        if (u0Var != null) {
            u0Var.onLiveStatusCallback(this.f62878e, 1, new a21());
        }
        return oh5.f0.f319900a;
    }
}
