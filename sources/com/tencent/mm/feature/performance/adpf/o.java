package com.tencent.mm.feature.performance.adpf;

/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f63509d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(int i16) {
        super(1);
        this.f63509d = i16;
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AdpfFeatureService", "cpuLoad high_critical toggled: " + it + ", cpuLoad=" + this.f63509d + '%', null);
        return oh5.f0.f319900a;
    }
}
