package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class y50 extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d */
    public final /* synthetic */ a60 f109088d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y50(a60 a60Var) {
        super(5);
        this.f109088d = a60Var;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        String errMsg = (String) obj4;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        com.tencent.mm.sdk.platformtools.m2.j(this.f109088d.f105929q, "close live result:" + zBooleanValue, null);
        return oh5.f0.f319900a;
    }
}
