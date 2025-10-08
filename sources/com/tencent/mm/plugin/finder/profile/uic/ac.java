package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class ac extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ fc f116597d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac(fc fcVar) {
        super(0);
        this.f116597d = fcVar;
    }

    @Override // di5.a
    public Object invoke() {
        fc fcVar = this.f116597d;
        com.tencent.mm.sdk.platformtools.m2.j(fcVar.f116763i, "[fetchEndCallback] totalSize=" + fcVar.B3().getSize(), null);
        fcVar.getRlLayout().E(true);
        return oh5.f0.f319900a;
    }
}
