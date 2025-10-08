package pa0;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.b64;
import wq4.k54;

/* loaded from: classes9.dex */
public final class s2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z2 f326068a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f326069b;

    public s2(z2 z2Var, Continuation continuation) {
        this.f326068a = z2Var;
        this.f326069b = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "getListenUserConfig callback errType: " + fVar.f66520a + ", errCode: " + fVar.f66521b, null);
        int i16 = fVar.f66520a;
        Continuation continuation = this.f326069b;
        if (i16 == 0 && fVar.f66521b == 0) {
            k54 k54Var = (k54) fVar.f66523d;
            b64 b64Var = k54Var != null ? k54Var.f402909d : null;
            if (b64Var != null) {
                z2 z2Var = this.f326068a;
                z2Var.f326115d = b64Var;
                z2Var.aa();
            }
            continuation.resumeWith(Result.m311constructorimpl(b64Var));
        } else {
            continuation.resumeWith(Result.m311constructorimpl(null));
        }
        return oh5.f0.f319900a;
    }
}
