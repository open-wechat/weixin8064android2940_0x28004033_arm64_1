package nx;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import gf5.q5;
import gf5.x5;
import ox.n1;
import urgen.ur_E2DE.UR_0D25;

/* loaded from: classes8.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qx.o f314945d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f314946e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(qx.o oVar, l lVar) {
        super(1);
        this.f314945d = oVar;
        this.f314946e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x5 x5Var = (x5) obj;
        qx.o oVar = this.f314945d;
        oVar.f340807b = null;
        l lVar = this.f314946e;
        if (x5Var != null) {
            n1 n1Var = lVar.f314966d;
            String key = oVar.getKey();
            qx.e eVar = (qx.e) n1Var;
            eVar.getClass();
            kotlin.jvm.internal.o.g(key, "key");
            u2 u2Var = eVar.f340790c;
            qx.b bVar = new qx.b(x5Var, System.currentTimeMillis() / 1000);
            u2Var.put(key, bVar);
            m2.j("Ecs.DefaultEcsCardInfoCacheStrategy", "updateJumpInfoCache for key" + key + " when:" + bVar.f340783b, null);
        }
        l.aa(lVar, oVar);
        if (x5Var != null) {
            int i16 = et1.c.f223812d;
            et1.a aVar = (et1.a) UR_0D25.UR_1332();
            if (aVar != null) {
                q5 q5Var = x5Var.f246018q[11] ? x5Var.f246017p : new q5();
                kotlin.jvm.internal.o.f(q5Var, "getCgiPreloadInfo(...)");
                ((et1.c) aVar).g0(q5Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
