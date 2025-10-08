package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes3.dex */
public final class gc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f109976d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc(k0 k0Var) {
        super(1);
        this.f109976d = k0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f109976d.handleRecvLuckyMoneyErr(((Number) obj).intValue());
        return oh5.f0.f319900a;
    }
}
