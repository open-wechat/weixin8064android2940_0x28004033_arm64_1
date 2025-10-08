package pq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class f implements nu4.b, Runnable {

    /* renamed from: e, reason: collision with root package name */
    public static final f f329931e = new f();

    /* renamed from: f, reason: collision with root package name */
    public static final nu4.c f329932f = new nu4.e(rg0.j1.t().a(0, Boolean.class), new nu4.h(rg0.j1.t().a(1, Boolean.class)));

    /* renamed from: d, reason: collision with root package name */
    public de5.c f329933d = null;

    public static void b() {
        HashSet hashSet;
        SnsMethodCalculate.markStartTimeMs("finish", "com.tencent.mm.plugin.sns.CleanSnsDB");
        nu4.a aVar = (nu4.a) f329932f;
        synchronized (aVar.f314776g) {
            hashSet = aVar.f314775f;
            aVar.f314775f = new HashSet();
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            aVar.d((nu4.b) it.next());
        }
        f fVar = f329931e;
        de5.c cVar = fVar.f329933d;
        if (cVar != null) {
            cVar.cancel(false);
            fVar.f329933d = null;
        }
        SnsMethodCalculate.markEndTimeMs("finish", "com.tencent.mm.plugin.sns.CleanSnsDB");
    }

    @Override // nu4.b
    public void a(nu4.c cVar, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onChange", "com.tencent.mm.plugin.sns.CleanSnsDB");
        SnsMethodCalculate.markStartTimeMs("onChange", "com.tencent.mm.plugin.sns.CleanSnsDB");
        if (!((Boolean) obj).booleanValue()) {
            de5.c cVar2 = this.f329933d;
            if (cVar2 != null) {
                cVar2.cancel(false);
                this.f329933d = null;
            }
        } else if (this.f329933d == null) {
            this.f329933d = ((rd5.t0) rd5.t0.f344539d).j(this, 360000L);
        }
        SnsMethodCalculate.markEndTimeMs("onChange", "com.tencent.mm.plugin.sns.CleanSnsDB");
        SnsMethodCalculate.markEndTimeMs("onChange", "com.tencent.mm.plugin.sns.CleanSnsDB");
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.vfs.x1 x1VarM;
        com.tencent.mm.vfs.x1 x1VarM2;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.CleanSnsDB");
        try {
            if (x8.O(qy1.d.g().j("clicfg_clean_delete_oversize_sns_db", "0", false, true), 0) > 0) {
                StringBuilder sb6 = new StringBuilder();
                rg0.j1.i();
                sb6.append(rg0.j1.u().h());
                sb6.append("SnsMicroMsg.db");
                z7 z7VarA = z7.a(sb6.toString());
                String str = z7VarA.f199965f;
                if (str != null) {
                    String strK = e8.k(str, false, false);
                    if (!str.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                long j16 = (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199919c : 0L;
                long jU = x8.U(qy1.d.g().j("clicfg_clean_db_count", Long.toString(50000L), false, true), 50000L);
                long jK3 = com.tencent.mm.plugin.sns.model.l4.ic().k3();
                if (jK3 > jU) {
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var.y(150, 101);
                    com.tencent.mm.plugin.sns.model.l4.Jb().a();
                    StringBuilder sb7 = new StringBuilder();
                    rg0.j1.i();
                    sb7.append(rg0.j1.u().h());
                    sb7.append("SnsMicroMsg.db");
                    z7 z7VarA2 = z7.a(sb7.toString());
                    String str2 = z7VarA2.f199965f;
                    if (str2 != null) {
                        String strK2 = e8.k(str2, false, false);
                        if (!str2.equals(strK2)) {
                            z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                        }
                    }
                    com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
                    long j17 = (z2VarO2.a() && (x1VarM2 = z2VarO2.f199952a.m(z2VarO2.f199953b)) != null) ? x1VarM2.f199919c : 0L;
                    long jK32 = com.tencent.mm.plugin.sns.model.l4.ic().k3();
                    g0Var.B(150L, 102L, jK3 - jK32);
                    g0Var.c(22134, 1, Long.valueOf(j16), Long.valueOf(jK3), Long.valueOf(j17), Long.valueOf(jK32));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanSnsDB", "cleanSnsDb:%b, snsCount:%s, newSnsCount:%s, snsDbSize:%s, newSnsDbSize:%s", Boolean.TRUE, Long.valueOf(jK3), Long.valueOf(jK32), x8.e0(j16), x8.e0(j17));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanSnsDB", "cleanSnsDb:%b, snsCount:%s, snsDbSize:%s", Boolean.FALSE, Long.valueOf(jK3), x8.e0(j16));
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22134, 0, Long.valueOf(j16), Long.valueOf(jK3), 0, 0);
                }
            }
        } catch (RuntimeException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CleanSnsDB", e16, "Cannot clean sns db", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.CleanSnsDB");
    }
}
