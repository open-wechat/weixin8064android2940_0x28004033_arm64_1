package my2;

import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes2.dex */
public final class k implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f307740a;

    public k(kotlinx.coroutines.q qVar) {
        this.f307740a = qVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        kotlinx.coroutines.q qVar = this.f307740a;
        if (i16 == 0 && fVar.f66521b == 0 && fVar.f66523d != null) {
            fVar.f66525f.dead();
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(fVar.f66523d));
        } else {
            String str = fVar.f66525f.f66557f.f66622c;
            kotlin.jvm.internal.o.f(str, "getUri(...)");
            int i17 = fVar.f66520a;
            int i18 = fVar.f66521b;
            String str2 = fVar.f66522c;
            com.tencent.mm.protobuf.f resp = fVar.f66523d;
            kotlin.jvm.internal.o.f(resp, "resp");
            ch0.j jVar = new ch0.j(str, i17, i18, str2, resp);
            Result.Companion companion2 = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(jVar)));
            fVar.f66525f.dead();
        }
        return oh5.f0.f319900a;
    }
}
