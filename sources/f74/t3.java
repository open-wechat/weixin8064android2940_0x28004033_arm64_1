package f74;

import gf5.fz;
import gf5.iz;
import gf5.jz;
import gf5.kb0;
import kotlin.Result;
import vj.v9;

/* loaded from: classes2.dex */
public final class t3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f226978a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f226979b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f226980c;

    public t3(kotlin.jvm.internal.c0 c0Var, kotlinx.coroutines.q qVar, String str) {
        this.f226978a = c0Var;
        this.f226979b = qVar;
        this.f226980c = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.c0 c0Var = this.f226978a;
        if (!c0Var.f292771d) {
            c0Var.f292771d = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingCoroutineCGIService", "fetchTingItem callback errType: " + fVar.f66520a + ", errCode: " + fVar.f66521b, null);
            int i16 = fVar.f66520a;
            kotlinx.coroutines.q qVar = this.f226979b;
            if (i16 == 0 && fVar.f66521b == 0) {
                try {
                    jz from = new jz().parseFrom(((v9) fVar.f66523d).f383318d);
                    String str = this.f226980c;
                    if (from.f241465d.size() > 0) {
                        iz izVar = (iz) from.f241465d.get(0);
                        fz fzVar = izVar.f241137g[2] ? izVar.f241135e : new fz();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingCoroutineCGIService", "fetchTingItem callback type: " + fzVar.f240146e + ", name: " + fzVar.getTitle(), null);
                        kb0 kb0Var = new kb0();
                        kb0Var.j(fzVar);
                        kb0Var.g(str + '_' + kb0Var.d().getListenId());
                        ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(kb0Var));
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingCoroutineCGIService", "fetchTingItem failed itemsCount == 0", null);
                        ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(null));
                    }
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TingCoroutineCGIService", th6, "fetchTingItem callback exception", new Object[0]);
                    ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(null));
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingCoroutineCGIService", "getCategoryItem failed", null);
                ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(null));
            }
        }
        return oh5.f0.f319900a;
    }
}
