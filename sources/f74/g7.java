package f74;

import gf5.qu;
import gf5.uu;
import gf5.vc0;
import gf5.vu;
import java.util.Map;

/* loaded from: classes9.dex */
public final class g7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vc0 f226707d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f226708e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(vc0 vc0Var, Map map) {
        super(1);
        this.f226707d = vc0Var;
        this.f226708e = map;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        vu result = (vu) obj;
        kotlin.jvm.internal.o.g(result, "result");
        String strB = result.b();
        c94.s sVarA = c94.s.f21088f.a(this.f226707d);
        kotlin.jvm.internal.o.d(strB);
        uu uuVar = sVarA.f368716d;
        uuVar.f245124d = strB;
        uuVar.f245128h[1] = true;
        sVarA.o0("only_refresh");
        sVarA.j0(qu.HybridRouterBizTypeTing);
        sVarA.g0(this.f226708e);
        u01.b0 b0VarA = u01.d0.f368711d.a();
        if (b0VarA != null) {
            ((u01.d0) b0VarA).g0(sVarA, f7.f226690d);
        }
        return oh5.f0.f319900a;
    }
}
