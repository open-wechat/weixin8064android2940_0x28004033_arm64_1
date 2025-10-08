package rq0;

import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes6.dex */
public final class h8 implements com.tencent.maas.moviecomposing.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f348003a;

    public h8(kotlinx.coroutines.q qVar) {
        this.f348003a = qVar;
    }

    @Override // com.tencent.maas.moviecomposing.s
    public final void onComplete(MJError mJError) {
        kotlinx.coroutines.q qVar = this.f348003a;
        if (mJError == null) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new zn0.a(mJError))));
        }
    }
}
