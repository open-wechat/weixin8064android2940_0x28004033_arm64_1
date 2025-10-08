package dv0;

import wq4.c20;
import wq4.d66;
import wq4.qk4;

/* loaded from: classes11.dex */
public class h2 implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f2 f216329a;

    public h2(f2 f2Var) {
        this.f216329a = f2Var;
    }

    public void a(final d66 d66Var, g gVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "onContinueSync continueSyncScene:%s syncDataId:%s", gVar, d66Var.f397198m);
        yy0.q1 q1Var = this.f216329a.f216303a;
        Runnable runnable = new Runnable() { // from class: dv0.h2$$a
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                h2 h2Var = this.f216330d;
                h2Var.getClass();
                d66 d66Var2 = d66Var;
                int i16 = d66Var2.f397199n;
                f2 f2Var = h2Var.f216329a;
                if (i16 != 0) {
                    if (i16 == 1) {
                        if ((d66Var2.f397200o & 1) > 0) {
                            rg0.j1.d().g(new p0(d66Var2.f397201p, e2.f216291a.a()));
                        }
                        f2Var.d(new x(d66Var2));
                        return;
                    } else {
                        if (i16 == 2) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "onContinueSync SyncDataType_LightPush onFinishCmd index:%s ", Integer.valueOf(d66Var2.f397203r));
                            int i17 = d66Var2.f397203r;
                            rg0.j1.i();
                            com.tencent.mm.booter.x1.b(i17, rg0.j1.b().h());
                            f2Var.d(new x(d66Var2));
                            return;
                        }
                        return;
                    }
                }
                qk4 qk4Var = d66Var2.f397192d;
                if (qk4Var != null) {
                    if ((qk4Var.f408360f & d66Var2.f397195g) != 0) {
                        c20 c20Var = qk4Var.f408359e;
                        if (c20Var != null && c20Var.f396095e.isEmpty() && d66Var2.f397196h) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SyncService", "MMKVProcessor %s onFinishCmd is continue Sync , but no Cmd , I will not continue again.", Integer.valueOf(d66Var2.f397197i));
                        } else {
                            int i18 = d66Var2.f397194f;
                            int i19 = d66Var2.f397195g;
                            f2Var.getClass();
                            f2Var.a(new gv0.c(f2Var, i18, i19, true, com.tencent.mm.booter.w1.e()));
                        }
                    }
                }
                f2Var.d(new x(d66Var2));
            }
        };
        q1Var.getClass();
        q1Var.a(runnable, 50L, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(d66 d66Var, w wVar) {
        if (d66Var.f397199n == 0) {
            if (wVar == 0) {
                x xVar = new x(d66Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "onSceneCallback netscene is null, use:%s", xVar.toString());
                rg0.j1.d().onSceneEnd(0, 0, "", xVar);
            } else {
                com.tencent.mm.modelbase.n1 n1Var = (com.tencent.mm.modelbase.n1) wVar;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "onSceneCallback netscene is %s", Integer.valueOf(n1Var.hashCode()));
                rg0.j1.d().onSceneEnd(0, 0, "", n1Var);
            }
        }
    }
}
