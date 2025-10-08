package y62;

import wq4.pa1;
import wq4.w32;

/* loaded from: classes.dex */
public final class sa extends qb2.y8 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ta f431684b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa(ta taVar, Class cls) {
        super(cls);
        this.f431684b = taVar;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        Object objG;
        w32 result = (w32) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        ta taVar = this.f431684b;
        String str = taVar.f431770m;
        StringBuilder sb6 = new StringBuilder("recevie  result = ");
        sb6.append(ah0.b0.g(result));
        sb6.append(", lastResult = ");
        pa1 pa1Var = taVar.f431773p;
        if (pa1Var == null || (objG = ah0.b0.g(pa1Var)) == null) {
            objG = "null";
        }
        sb6.append(objG);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        ta taVar2 = this.f431684b;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        ld2.u.p(taVar2, kotlinx.coroutines.internal.b0.f293133a, null, new ra(taVar2, result, null), 2, null);
    }
}
