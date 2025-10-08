package xj2;

import qb2.nc;
import wq4.fu1;
import wq4.j15;
import zd2.d5;
import zd2.y6;

/* loaded from: classes3.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ j2 f424128d;

    /* renamed from: e */
    public final /* synthetic */ y6 f424129e;

    /* renamed from: f */
    public final /* synthetic */ tb2.e f424130f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(j2 j2Var, y6 y6Var, tb2.e eVar) {
        super(3);
        this.f424128d = j2Var;
        this.f424129e = y6Var;
        this.f424130f = eVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        j15 j15Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String errMsg = (String) obj2;
        fu1 resp = (fu1) obj3;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        kotlin.jvm.internal.o.g(resp, "resp");
        this.f424128d.f424155i = false;
        if (zBooleanValue) {
            long j16 = this.f424129e.f444356d;
            y6 y6Var = ((d5) this.f424130f.a(d5.class)).f443725g;
            if (j16 == (y6Var != null ? y6Var.f444356d : 0L)) {
                y6 y6Var2 = ((d5) this.f424130f.a(d5.class)).f443725g;
                if (y6Var2 != null && (j15Var = y6Var2.f444357e) != null) {
                    j15Var.set(5, 0);
                }
                ((d5) this.f424130f.a(d5.class)).A3(null);
                com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
                if (k0Var != null) {
                    k0Var.statusChange(aj0.b.f3751e2, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
