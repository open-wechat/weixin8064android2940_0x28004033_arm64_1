package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class oj extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f107734d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj(rk rkVar) {
        super(2);
        this.f107734d = rkVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        rk rkVar = this.f107734d;
        if (zBooleanValue) {
            rk.H1(rkVar, null, null, null, 7, null);
            rkVar.f108135u.getRv().post(new nj(rkVar));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(rkVar.f108129r, "[giftPkgBuySuccess] doGetGiftList faild, errcode = " + iIntValue + ", return", null);
        }
        return oh5.f0.f319900a;
    }
}
