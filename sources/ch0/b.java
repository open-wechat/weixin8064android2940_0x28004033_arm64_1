package ch0;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;
import oh5.f0;

/* loaded from: classes2.dex */
public final class b implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f23773a;

    public b(q qVar) {
        this.f23773a = qVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        q qVar = this.f23773a;
        if (i16 == 0 && fVar.f66521b == 0 && fVar.f66523d != null) {
            fVar.f66525f.dead();
            Result.Companion companion = Result.INSTANCE;
            ((r) qVar).resumeWith(Result.m311constructorimpl(fVar.f66523d));
        } else {
            String str = fVar.f66525f.f66557f.f66622c;
            o.f(str, "getUri(...)");
            int i17 = fVar.f66520a;
            int i18 = fVar.f66521b;
            String str2 = fVar.f66522c;
            com.tencent.mm.protobuf.f resp = fVar.f66523d;
            o.f(resp, "resp");
            j jVar = new j(str, i17, i18, str2, resp);
            Result.Companion companion2 = Result.INSTANCE;
            ((r) qVar).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(jVar)));
            fVar.f66525f.dead();
        }
        return f0.f319900a;
    }
}
