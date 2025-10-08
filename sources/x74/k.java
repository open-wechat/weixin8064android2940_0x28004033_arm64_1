package x74;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.gx;
import gf5.jx;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import vj.v9;

/* loaded from: classes2.dex */
public final class k implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f421329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Continuation f421330e;

    public k(c0 c0Var, Continuation continuation) {
        this.f421329d = c0Var;
        this.f421330e = continuation;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, o rr5, n1 n1Var) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        kotlin.jvm.internal.o.g(n1Var, "<anonymous parameter 4>");
        m2.j("MicroMsg.TingMusicUtils", "getCategoryItem callback " + i16 + ", " + i17, null);
        c0 c0Var = this.f421329d;
        if (c0Var.f292771d) {
            return 0;
        }
        c0Var.f292771d = true;
        m2.j("MicroMsg.TingMusicUtils", "getCategoryItem callback errType: " + i16 + ", errCode: " + i17, null);
        Continuation continuation = this.f421330e;
        if (i16 == 0 && i17 == 0) {
            try {
                com.tencent.mm.protobuf.f fVar = rr5.f66621b.f66604a;
                if (!(fVar instanceof v9)) {
                    continuation.resumeWith(Result.m311constructorimpl(null));
                    return 0;
                }
                gx from = new gx().parseFrom(((v9) fVar).f383318d);
                kotlin.jvm.internal.o.f(from.f240462d, "getItems(...)");
                if (!r7.isEmpty()) {
                    jx jxVar = (jx) from.f240462d.get(0);
                    m2.j("MicroMsg.TingMusicUtils", "getCategoryItem callback type: " + jxVar.f241433n + ", name: " + jxVar.f(), null);
                    continuation.resumeWith(Result.m311constructorimpl(jxVar));
                } else {
                    m2.e("MicroMsg.TingMusicUtils", "getCategoryItem failed itemsCount == 0", null);
                    continuation.resumeWith(Result.m311constructorimpl(null));
                }
            } catch (Throwable th6) {
                m2.n("MicroMsg.TingMusicUtils", th6, "getCategoryItem callback exception", new Object[0]);
                continuation.resumeWith(Result.m311constructorimpl(null));
            }
        } else {
            m2.e("MicroMsg.TingMusicUtils", "getCategoryItem failed", null);
            continuation.resumeWith(Result.m311constructorimpl(null));
        }
        return 0;
    }
}
