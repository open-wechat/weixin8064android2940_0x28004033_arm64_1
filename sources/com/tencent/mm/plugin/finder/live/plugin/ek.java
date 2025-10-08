package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class ek extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f106535d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek(rk rkVar) {
        super(0);
        this.f106535d = rkVar;
    }

    @Override // di5.a
    public Object invoke() {
        rk rkVar = this.f106535d;
        com.tencent.mm.sdk.platformtools.m2.j(rkVar.f108129r, "restoreTargetContactToAnchor", null);
        si siVar = rkVar.Q;
        if (siVar != null) {
            siVar.f108280a = "";
        }
        if (siVar != null) {
            b32.s1 s1VarV1 = rkVar.v1();
            siVar.f108281b = s1VarV1 != null ? s1VarV1.G0() : rk.C1;
        }
        if (siVar != null) {
            b32.s1 s1VarV12 = rkVar.v1();
            siVar.f108282c = s1VarV12 != null ? s1VarV12.getAvatarUrl() : null;
        }
        rk.s1(rkVar);
        rkVar.M.h();
        return oh5.f0.f319900a;
    }
}
