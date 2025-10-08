package com.tencent.mm.feature.performance.adpf;

/* loaded from: classes.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f63458d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(int i16, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f63458d = i16;
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AdpfFeatureService", "thermal high_critical toggled: " + it + ", status=" + this.f63458d, null);
        return oh5.f0.f319900a;
    }
}
