package f74;

import gf5.jx;
import gf5.kb0;
import java.util.List;
import urgen.ur_0025.UR_C8FE;

/* loaded from: classes9.dex */
public final class j8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kb0 f226778d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jx f226779e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x74.e f226780f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k8 f226781g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(kb0 kb0Var, jx jxVar, x74.e eVar, k8 k8Var) {
        super(0);
        this.f226778d = kb0Var;
        this.f226779e = jxVar;
        this.f226780f = eVar;
        this.f226781g = k8Var;
    }

    @Override // di5.a
    public Object invoke() {
        o74.r rVar = o74.r.f317237d;
        b94.e2 e2VarJ0 = rVar.j0();
        List listC = ph5.b0.c(this.f226778d);
        jx jxVar = this.f226779e;
        x74.e eVar = this.f226780f;
        b94.p2 p2Var = (b94.p2) rVar.g0(listC, jxVar, null, eVar);
        int i16 = eVar.f421296b;
        this.f226781g.getClass();
        b94.k2 k2Var = (b94.k2) e2VarJ0;
        UR_C8FE.UR_F7F6(k2Var.getCppPointer(), p2Var);
        UR_C8FE.UR_A407(k2Var.getCppPointer(), i16);
        return oh5.f0.f319900a;
    }
}
