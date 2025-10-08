package qb2;

import wq4.ev0;

/* loaded from: classes3.dex */
public final class j5 extends kotlin.jvm.internal.q implements di5.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb2.e f334507d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dd f334508e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n5 f334509f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.t f334510g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(tb2.e eVar, dd ddVar, n5 n5Var, di5.t tVar) {
        super(7);
        this.f334507d = eVar;
        this.f334508e = ddVar;
        this.f334509f = n5Var;
        this.f334510g = tVar;
    }

    @Override // di5.u
    public Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        String verifyUrl = (String) obj3;
        int iIntValue = ((Number) obj4).intValue();
        int iIntValue2 = ((Number) obj5).intValue();
        String errMsg = (String) obj6;
        ev0 resp = (ev0) obj7;
        kotlin.jvm.internal.o.g(verifyUrl, "verifyUrl");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        kotlin.jvm.internal.o.g(resp, "resp");
        ah0.v.V(new i5(zBooleanValue, iIntValue2, zBooleanValue2, verifyUrl, this.f334507d, this.f334508e, this.f334509f, resp, this.f334510g, iIntValue, errMsg));
        return oh5.f0.f319900a;
    }
}
