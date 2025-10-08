package jk1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import oh5.f0;
import wq4.n90;

/* loaded from: classes3.dex */
public final class b implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f280493a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f280494b;

    public b(d dVar, Continuation continuation) {
        this.f280493a = dVar;
        this.f280494b = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        n90 n90Var = (n90) fVar.f66523d;
        this.f280493a.getClass();
        m2.j("BizPCRecentReadCgiServe", "runDeleteCgi: " + i16 + ", " + i17, null);
        Continuation continuation = this.f280494b;
        if (i16 == 0 && i17 == 0) {
            continuation.resumeWith(Result.m311constructorimpl(n90Var));
        } else {
            continuation.resumeWith(Result.m311constructorimpl(null));
        }
        return f0.f319900a;
    }
}
