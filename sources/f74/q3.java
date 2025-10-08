package f74;

import gf5.nc0;
import gf5.oc0;

/* loaded from: classes9.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f226925d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(di5.l lVar) {
        super(1);
        this.f226925d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        nc0 result = (nc0) obj;
        kotlin.jvm.internal.o.g(result, "result");
        r3 r3Var = r3.f226935a;
        boolean[] zArr = result.f242762f;
        byte[] bArrG = (zArr[2] ? result.f242761e : com.tencent.mm.protobuf.g.f181695b).g();
        oc0 oc0Var = zArr[1] ? result.f242760d : new oc0();
        kotlin.jvm.internal.o.f(oc0Var, "getImageInfo(...)");
        this.f226925d.invoke(r3.a(r3Var, bArrG, oc0Var));
        return oh5.f0.f319900a;
    }
}
