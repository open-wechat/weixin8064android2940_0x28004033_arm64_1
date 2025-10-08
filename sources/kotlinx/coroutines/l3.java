package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes12.dex */
public final class l3 extends v2 {

    /* renamed from: h, reason: collision with root package name */
    public final r f293200h;

    public l3(r rVar) {
        this.f293200h = rVar;
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        u((Throwable) obj);
        return oh5.f0.f319900a;
    }

    @Override // kotlinx.coroutines.f0
    public void u(Throwable th6) {
        Object objJ = w().J();
        boolean z16 = objJ instanceof d0;
        r rVar = this.f293200h;
        if (z16) {
            Result.Companion companion = Result.INSTANCE;
            rVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(((d0) objJ).f292820a)));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            rVar.resumeWith(Result.m311constructorimpl(c3.a(objJ)));
        }
    }
}
