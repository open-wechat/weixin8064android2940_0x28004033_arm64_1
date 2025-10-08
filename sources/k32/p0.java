package k32;

import pp2.xa;
import wq4.ns0;
import wq4.ta2;

/* loaded from: classes2.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xa f286039d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(xa xaVar) {
        super(1);
        this.f286039d = xaVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ta2 modUserInfo = (ta2) obj;
        kotlin.jvm.internal.o.g(modUserInfo, "modUserInfo");
        xa xaVar = this.f286039d;
        if (xaVar != null) {
            ns0 ns0Var = new ns0();
            ns0Var.set(0, 1);
            ns0Var.set(1, -1);
            xaVar.i5(modUserInfo, ns0Var);
        }
        return oh5.f0.f319900a;
    }
}
