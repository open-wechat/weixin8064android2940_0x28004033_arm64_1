package f74;

import gf5.jx;
import gf5.vc0;
import urgen.ur_0025.UR_5769;
import vj.i9;

/* loaded from: classes9.dex */
public final class u5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jx f227014d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vc0 f227015e;

    public u5(jx jxVar, vc0 vc0Var) {
        this.f227014d = jxVar;
        this.f227015e = vc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b94.l3 l3VarIa = ((k8) ((i9) bv4.n0.c(i9.class))).Ia();
        if (l3VarIa != null) {
            vc0 scene = this.f227015e;
            t5 t5Var = new t5(scene);
            b94.n3 n3Var = (b94.n3) l3VarIa;
            kotlin.jvm.internal.o.g(scene, "scene");
            jx jxVar = this.f227014d;
            byte[] byteArray = jxVar != null ? jxVar.toByteArray() : null;
            int i16 = scene.f245476d;
            b94.v0 v0Var = new b94.v0();
            v0Var.f13517d = t5Var;
            UR_5769.UR_F8E4(n3Var.getCppPointer(), byteArray, i16, 0, v0Var);
        }
    }
}
