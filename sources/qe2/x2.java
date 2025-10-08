package qe2;

import wq4.tr1;

/* loaded from: classes3.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd2.x f336317d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z2 f336318e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(xd2.x xVar, z2 z2Var) {
        super(0);
        this.f336317d = xVar;
        this.f336318e = z2Var;
    }

    @Override // di5.a
    public Object invoke() {
        tr1 tr1Var;
        tr1 tr1Var2;
        tr1 tr1Var3;
        tr1 tr1Var4;
        xd2.x xVar = this.f336317d;
        String string = (xVar == null || (tr1Var4 = xVar.f422778d) == null) ? null : tr1Var4.getString(0);
        int integer = (xVar == null || (tr1Var3 = xVar.f422778d) == null) ? 0 : tr1Var3.getInteger(7);
        z2 z2Var = this.f336318e;
        xd2.x xVar2 = z2Var.f336339m;
        String string2 = (xVar2 == null || (tr1Var2 = xVar2.f422778d) == null) ? null : tr1Var2.getString(0);
        xd2.x xVar3 = z2Var.f336339m;
        int integer2 = (xVar3 == null || (tr1Var = xVar3.f422778d) == null) ? 0 : tr1Var.getInteger(7);
        if (!(string == null || string.length() == 0) && kotlin.jvm.internal.o.b(string2, string)) {
            xd2.x xVar4 = z2Var.f336339m;
            if (xVar4 != null) {
                xVar4.f422778d = xVar.f422778d;
            }
            if (xVar4 != null) {
                xVar4.f422779e = xVar.f422779e;
            }
            if (integer < integer2) {
                tr1 tr1Var5 = xVar4 != null ? xVar4.f422778d : null;
                if (tr1Var5 != null) {
                    tr1Var5.set(7, Integer.valueOf(integer2));
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLotterySlice", "updateLocalLotteryInfo:" + z2Var.f336339m + ",remoteParticipateCount:" + integer + ",curParticipateCount:" + integer2, null);
        return oh5.f0.f319900a;
    }
}
