package o52;

import b32.s1;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.o0;
import ht4.u0;

/* loaded from: classes9.dex */
public class f implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f316634d;

    public f(k kVar) {
        this.f316634d = kVar;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        Object obj;
        m2.j("MicroMsg.FTS.FTS5SearchFinderFollowerLogic", "FinderFollow storage change: event=%s | eventData=%s", str, u0Var);
        int i16 = u0Var.f264843b;
        if ((i16 == 2 || i16 == 3 || i16 == 4 || i16 == 5) && (obj = u0Var.f264845d) != null && (obj instanceof String) && "FinderContact".equals(str)) {
            k kVar = this.f316634d;
            fs2.c cVar = kVar.f316645g;
            if (cVar != null) {
                ((com.tencent.mm.plugin.fts.t) kVar.f316643e).a().d(cVar);
            }
            s1 s1VarJ = k.j(kVar, u0Var.f264845d.toString());
            if (s1VarJ != null) {
                if (s1VarJ.field_follow_Flag == s1.G2) {
                    h hVar = new h(kVar, u0Var.f264845d.toString());
                    kVar.f316645g = hVar;
                    ((com.tencent.mm.plugin.fts.t) kVar.f316643e).b(65646, hVar);
                    return;
                }
            }
            g gVar = new g(kVar, u0Var.f264845d.toString());
            kVar.f316645g = gVar;
            ((com.tencent.mm.plugin.fts.t) kVar.f316643e).b(65646, gVar);
        }
    }
}
