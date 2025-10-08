package com.tencent.mm.plugin.finder.live.widget;

import wq4.rh2;

/* loaded from: classes3.dex */
public final class h30 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v30 f111954d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h30(v30 v30Var) {
        super(4);
        this.f111954d = v30Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        rh2 resp = (rh2) obj4;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f111954d.f113376r, "doHighLightLikeLive errType:" + iIntValue + " errCode:" + iIntValue2 + " errMsg:" + ((String) obj3), null);
        return oh5.f0.f319900a;
    }
}
