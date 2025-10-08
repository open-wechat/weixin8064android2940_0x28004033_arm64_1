package ub4;

import android.os.Bundle;

/* loaded from: classes7.dex */
public final class k extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f371941d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r rVar) {
        super(2);
        this.f371941d = rVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        r rVar = this.f371941d;
        ((kj3.d) rVar.f371971u.get(iIntValue)).f290619g.clear();
        rVar.f371964n.setVisibility(zBooleanValue ? 0 : 4);
        rVar.f371972v = zBooleanValue;
        ui3.y yVar = ui3.y.f373224l2;
        Bundle bundle = new Bundle();
        bundle.putInt("PARAM_1_INT", iIntValue);
        rVar.f289929d.l(yVar, bundle);
        return oh5.f0.f319900a;
    }
}
