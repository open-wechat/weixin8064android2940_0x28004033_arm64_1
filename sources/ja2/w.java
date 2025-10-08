package ja2;

import qb2.dd;
import qb2.e4;
import zd2.d4;
import zd2.x0;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f278914d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(h0 h0Var) {
        super(1);
        this.f278914d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        h0 h0Var = this.f278914d;
        dd ddVarV0 = h0Var.f278841f.V0();
        if (ddVarV0 != null) {
            tb2.e eVar = h0Var.f278839d;
            ((e4) ddVarV0).l0(((x0) eVar.a(x0.class)).f444317q.getLong(0), ((x0) eVar.a(x0.class)).f444313m, ((d4) eVar.a(d4.class)).T.f405535d, ((d4) eVar.a(d4.class)).T.f405537f, ((d4) eVar.a(d4.class)).T.f405538g, ((d4) eVar.a(d4.class)).T.f405539h, iIntValue, new d0(iIntValue, h0Var));
        }
        return oh5.f0.f319900a;
    }
}
