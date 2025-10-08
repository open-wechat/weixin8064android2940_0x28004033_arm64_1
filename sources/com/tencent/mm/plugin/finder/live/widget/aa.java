package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class aa extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ fa f111230d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(fa faVar) {
        super(2);
        this.f111230d = faVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        fa faVar = this.f111230d;
        if (iIntValue == 63) {
            qb2.ae aeVar = qb2.ae.f334170a;
            aeVar.l(aeVar.d(), 2, iIntValue2);
            fa.a(faVar);
            sh0.f.a(faVar.b(), iIntValue2, false, false, 4, null);
        } else {
            qb2.ae aeVar2 = qb2.ae.f334170a;
            aeVar2.k(aeVar2.d(), iIntValue, iIntValue2);
            faVar.b().f(iIntValue, iIntValue2);
        }
        return oh5.f0.f319900a;
    }
}
