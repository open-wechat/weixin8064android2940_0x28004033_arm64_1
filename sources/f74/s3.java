package f74;

import gf5.gx;
import gf5.jx;
import kotlin.Result;
import vj.v9;

/* loaded from: classes2.dex */
public final class s3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f226964a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f226965b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f226966c;

    public s3(kotlin.jvm.internal.c0 c0Var, kotlinx.coroutines.q qVar, String str) {
        this.f226964a = c0Var;
        this.f226965b = qVar;
        this.f226966c = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.c0 c0Var = this.f226964a;
        if (!c0Var.f292771d) {
            c0Var.f292771d = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingCoroutineCGIService", "getCategoryItem callback errType: " + fVar.f66520a + ", errCode: " + fVar.f66521b, null);
            int i16 = fVar.f66520a;
            kotlinx.coroutines.q qVar = this.f226965b;
            if (i16 == 0 && fVar.f66521b == 0) {
                try {
                    gx from = new gx().parseFrom(((v9) fVar.f66523d).f383318d);
                    String str = this.f226966c;
                    if (from.f240462d.size() <= 0) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingCoroutineCGIService", "getCategoryItem failed itemsCount == 0", null);
                        ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(null));
                    } else {
                        jx jxVar = (jx) from.f240462d.get(0);
                        if (kotlin.jvm.internal.o.b(jxVar.c(), str)) {
                            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(jxVar));
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingCoroutineCGIService", "getCategoryItem categoryId not equal", null);
                            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(null));
                        }
                    }
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TingCoroutineCGIService", th6, "getCategoryItem callback exception", new Object[0]);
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
