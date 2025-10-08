package qb2;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.ao1;

/* loaded from: classes3.dex */
public final class u3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f334977a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ tb2.e f334978b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Continuation f334979c;

    public u3(String str, tb2.e eVar, Continuation continuation) {
        this.f334977a = str;
        this.f334978b = eVar;
        this.f334979c = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        Continuation continuation = this.f334979c;
        if (i16 == 0 && fVar.f66521b == 0) {
            uk2.i3 i3Var = uk2.i3.f373753a;
            com.tencent.mm.protobuf.f resp = fVar.f66523d;
            kotlin.jvm.internal.o.f(resp, "resp");
            if (i3Var.x(this.f334977a, this.f334978b, (ao1) resp)) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.TRUE, fVar.f66523d)));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                continuation.resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.FALSE, fVar.f66523d)));
            }
        } else {
            Result.Companion companion3 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.FALSE, fVar.f66523d)));
        }
        return oh5.f0.f319900a;
    }
}
