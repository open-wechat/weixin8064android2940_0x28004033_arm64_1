package ub4;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class o extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f371953d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar) {
        super(2);
        this.f371953d = rVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ArrayList result = (ArrayList) obj2;
        kotlin.jvm.internal.o.g(result, "result");
        r rVar = this.f371953d;
        rVar.f371960g.setShow(false);
        List list = rVar.f371969s;
        ((ArrayList) list.get(iIntValue)).clear();
        ((ArrayList) list.get(iIntValue)).addAll(result);
        rVar.G(iIntValue);
        ui3.z.p(rVar.f289929d, ui3.y.f373236q1, null, 2, null);
        return oh5.f0.f319900a;
    }
}
