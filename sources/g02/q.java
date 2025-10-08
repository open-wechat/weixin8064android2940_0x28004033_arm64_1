package g02;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import vz1.f3;

/* loaded from: classes9.dex */
public final class q extends ug0.g implements f3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ug0.o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
    }

    public void I3(String str) {
        if (str != null) {
            ug0.o service = this.f372752d;
            kotlin.jvm.internal.o.g(service, "service");
            if (!ug0.g.class.isAssignableFrom(p.class)) {
                throw new IllegalArgumentException(service.getClass().getName().concat(" must extends FeatureServiceComponent"));
            }
            c1 c1VarA = new j1(service.getViewModel(), new ug0.e(service)).a(p.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((p) ((ug0.g) c1VarA)).Q3(str);
        }
    }

    public void J3(String str) {
        if (str != null) {
            ug0.o service = this.f372752d;
            kotlin.jvm.internal.o.g(service, "service");
            if (!ug0.g.class.isAssignableFrom(p.class)) {
                throw new IllegalArgumentException(service.getClass().getName().concat(" must extends FeatureServiceComponent"));
            }
            c1 c1VarA = new j1(service.getViewModel(), new ug0.e(service)).a(p.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((p) ((ug0.g) c1VarA)).Q3(str);
        }
    }

    public void K3() {
        ug0.f fVar = ug0.g.f372751e;
        ug0.o oVar = this.f372752d;
        ((p) fVar.a(oVar, p.class)).T3();
        ((y) fVar.a(oVar, y.class)).R3();
    }
}
