package ub4;

import wq4.vp;

/* loaded from: classes7.dex */
public final class m extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f371949d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar) {
        super(2);
        this.f371949d = rVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        vp result = (vp) obj2;
        kotlin.jvm.internal.o.g(result, "result");
        r rVar = this.f371949d;
        rVar.f371975y++;
        rVar.f371959f.setShow(false);
        ui3.y yVar = ui3.y.f373233p1;
        ui3.z zVar = rVar.f289929d;
        ui3.z.p(zVar, yVar, null, 2, null);
        ui3.z.p(zVar, ui3.y.D1, null, 2, null);
        rVar.I(iIntValue, result);
        return oh5.f0.f319900a;
    }
}
