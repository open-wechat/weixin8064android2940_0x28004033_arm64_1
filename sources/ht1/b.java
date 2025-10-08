package ht1;

import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;
import oh5.f0;

/* loaded from: classes4.dex */
public final class b implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ q f264761a;

    public b(q qVar) {
        this.f264761a = qVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar2.f66520a;
        q qVar = this.f264761a;
        if (i16 == 0 && fVar2.f66521b == 0 && (fVar = fVar2.f66523d) != null) {
            ((r) qVar).resumeWith(Result.m311constructorimpl(fVar));
        } else {
            Result.Companion companion = Result.INSTANCE;
            ((r) qVar).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new a(fVar2.f66520a, fVar2.f66521b, fVar2.f66522c))));
        }
        return f0.f319900a;
    }
}
