package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class o3 extends v2 {

    /* renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.selects.h f293211h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.p f293212i;

    public o3(kotlinx.coroutines.selects.h hVar, di5.p pVar) {
        this.f293211h = hVar;
        this.f293212i = pVar;
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        u((Throwable) obj);
        return oh5.f0.f319900a;
    }

    @Override // kotlinx.coroutines.f0
    public void u(Throwable th6) {
        kotlinx.coroutines.selects.f fVar = (kotlinx.coroutines.selects.f) this.f293211h;
        if (fVar.B()) {
            b3 b3VarW = w();
            di5.p pVar = this.f293212i;
            Object objJ = b3VarW.J();
            if (objJ instanceof d0) {
                fVar.A(((d0) objJ).f292820a);
                return;
            }
            Object objA = c3.a(objJ);
            fVar.getClass();
            try {
                Continuation continuationB = uh5.f.b(uh5.f.a(pVar, objA, fVar));
                Result.Companion companion = Result.INSTANCE;
                kotlinx.coroutines.internal.i.a(continuationB, Result.m311constructorimpl(oh5.f0.f319900a), null);
            } catch (Throwable th7) {
                Result.Companion companion2 = Result.INSTANCE;
                fVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(th7)));
                throw th7;
            }
        }
    }
}
