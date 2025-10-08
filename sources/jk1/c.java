package jk1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import oh5.f0;
import wq4.n23;

/* loaded from: classes3.dex */
public final class c implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f280495a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f280496b;

    public c(d dVar, Continuation continuation) {
        this.f280495a = dVar;
        this.f280496b = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        n23 n23Var = (n23) fVar.f66523d;
        this.f280495a.getClass();
        m2.j("BizPCRecentReadCgiServe", "runGetDataCgi: " + i16 + ", " + i17, null);
        Continuation continuation = this.f280496b;
        if (i16 == 0 && i17 == 0) {
            continuation.resumeWith(Result.m311constructorimpl(n23Var));
        } else {
            continuation.resumeWith(Result.m311constructorimpl(null));
        }
        return f0.f319900a;
    }
}
