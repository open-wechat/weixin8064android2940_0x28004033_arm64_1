package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class e3 extends p3 {

    /* renamed from: f, reason: collision with root package name */
    public final Continuation f292829f;

    public e3(th5.l lVar, di5.p pVar) {
        super(lVar, false);
        this.f292829f = uh5.f.a(pVar, this, this);
    }

    @Override // kotlinx.coroutines.b3
    public void Z() {
        try {
            Continuation continuationB = uh5.f.b(this.f292829f);
            Result.Companion companion = Result.INSTANCE;
            kotlinx.coroutines.internal.i.a(continuationB, Result.m311constructorimpl(oh5.f0.f319900a), null);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            resumeWith(Result.m311constructorimpl(ResultKt.createFailure(th6)));
            throw th6;
        }
    }
}
