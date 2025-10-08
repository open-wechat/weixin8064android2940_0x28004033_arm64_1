package e14;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.oj;
import rg0.j1;
import z00.o;

/* loaded from: classes10.dex */
public class l implements ld5.b {

    /* renamed from: a, reason: collision with root package name */
    public o f217727a;

    /* renamed from: b, reason: collision with root package name */
    public final int f217728b;

    public l(o oVar, int i16) {
        this.f217727a = oVar;
        this.f217728b = i16;
    }

    @Override // ld5.b
    public void a(ld5.e eVar) {
        ld5.a aVar = (ld5.a) eVar;
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_SOTER_AUTHORIZE_FAILURE_INT_SYNC;
        int iIntValue = ((Integer) r2VarD.m(y2Var, 0)).intValue();
        m2.j("MicroMsg.SoterManager", "request authorize result: %s, %s, %s", Integer.valueOf(aVar.f237616a), aVar.f237617b, Integer.valueOf(iIntValue));
        if (aVar.a()) {
            j1.u().d().x(y2Var, 0);
            o oVar = this.f217727a;
            if (oVar != null) {
                oVar.a(aVar);
            }
        } else {
            g0.INSTANCE.c(24610, "5", "3", String.valueOf(aVar.f237616a), aVar.f237617b, Integer.valueOf(oj.C() ? 1 : 0), "", Integer.valueOf(js4.d.b() ? 1 : 0), Integer.valueOf(is4.a.q(a3.f181960a) > 1.0f ? 1 : 0));
            int i16 = aVar.f237616a;
            if (i16 == 1007 || i16 == 1027 || i16 == 1018) {
                jd5.b.f(this.f217728b);
                int i17 = iIntValue + 1;
                if (i17 >= 2) {
                    m2.s("MicroMsg.SoterManager", "authorize need remove ask", null);
                    dd5.a.r();
                }
                j1.u().d().x(y2Var, Integer.valueOf(i17));
            }
            o oVar2 = this.f217727a;
            if (oVar2 != null) {
                oVar2.c(0, aVar);
            }
        }
        g0.INSTANCE.c(17805, Integer.valueOf(aVar.f237616a), aVar.f237617b);
    }
}
