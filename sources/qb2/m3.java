package qb2;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f334629a;

    public m3(Continuation continuation) {
        this.f334629a = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar == null) {
            return null;
        }
        if (md2.j4.f304079a.E()) {
            StringBuilder sb6 = new StringBuilder("BatchGetObjectAsyncInfo resp:");
            com.tencent.mm.protobuf.f resp = fVar.f66523d;
            kotlin.jvm.internal.o.f(resp, "resp");
            sb6.append(ah0.b0.b(resp));
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", sb6.toString(), null);
        }
        int i16 = fVar.f66520a;
        Continuation continuation = this.f334629a;
        if (i16 != 0 || fVar.f66521b != 0) {
            continuation.resumeWith(Result.m311constructorimpl(null));
            return fVar;
        }
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m311constructorimpl(fVar.f66523d));
        return fVar;
    }
}
