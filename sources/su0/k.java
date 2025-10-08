package su0;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import ox0.j0;
import wq4.pa3;

/* loaded from: classes7.dex */
public class k implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f358999d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f359000e;

    public k(g gVar, String str) {
        this.f359000e = gVar;
        this.f358999d = str;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        if (n1Var.getType() != 881) {
            return 0;
        }
        g gVar = this.f359000e;
        gVar.f358981a = false;
        String str2 = this.f358999d;
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.GetContactService", "tryStartNetscene onSceneEnd openImUser errType: %s  errCode: %s username %s will retry/del ", Integer.valueOf(i16), Integer.valueOf(i17), str2);
            if (i16 == 4) {
                p.da().e0(str2);
            }
            gVar.f358988h.c(10000L, 10000L);
            gVar.k(str2, false);
            return 0;
        }
        if (!((ArrayList) gVar.f358984d).isEmpty() && gVar.f358988h.e()) {
            gVar.f358988h.c(500L, 500L);
        }
        j0.b((pa3) oVar.f66621b.f66604a);
        m2.j("MicroMsg.GetContactService", "getopenimcontact onResult %s %s", Boolean.valueOf(p.da().e0(str2)), str2);
        gVar.k(str2, true);
        return 0;
    }
}
