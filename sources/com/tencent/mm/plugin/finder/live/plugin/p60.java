package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class p60 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y60 f107791d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p60(y60 y60Var) {
        super(0);
        this.f107791d = y60Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f107791d.f109092q.getInterceptTouch());
    }
}
