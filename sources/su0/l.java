package su0;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.n43;

/* loaded from: classes7.dex */
public class l implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f359001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f359002e;

    public l(g gVar, int i16) {
        this.f359002e = gVar;
        this.f359001d = i16;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        if (n1Var.getType() != 182) {
            return 0;
        }
        g gVar = this.f359002e;
        gVar.f358981a = false;
        int i18 = this.f359001d;
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.GetContactService", "tryStartNetscene onSceneEnd errType:" + i16 + " errCode:" + i17 + " getScene:" + i18 + " will retry", null);
            gVar.f358988h.c(10000L, 10000L);
            return 0;
        }
        if (!((ArrayList) gVar.f358984d).isEmpty() && gVar.f358988h.e()) {
            gVar.f358988h.c(500L, 500L);
        }
        if (oVar != null) {
            o oVar2 = new o(gVar);
            oVar2.f359010c = i18;
            oVar2.f359008a = (n43) oVar.f66621b.f66604a;
            ((ArrayList) gVar.f358985e).add(oVar2);
        }
        if (!((ArrayList) gVar.f358985e).isEmpty() && gVar.f358989i.e()) {
            gVar.f358989i.c(50L, 50L);
        }
        return 0;
    }
}
