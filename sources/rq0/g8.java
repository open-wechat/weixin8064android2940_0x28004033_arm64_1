package rq0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.moviecomposing.SynthSpecWrapper;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes6.dex */
public final class g8 implements com.tencent.maas.moviecomposing.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SynthSpecWrapper f347971a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f347972b;

    public g8(SynthSpecWrapper synthSpecWrapper, kotlinx.coroutines.q qVar) {
        this.f347971a = synthSpecWrapper;
        this.f347972b = qVar;
    }

    @Override // com.tencent.maas.moviecomposing.s
    public final void onComplete(MJError mJError) {
        kotlinx.coroutines.q qVar = this.f347972b;
        SynthSpecWrapper synthSpecWrapper = this.f347971a;
        if (mJError == null) {
            synthSpecWrapper.a();
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        } else {
            synthSpecWrapper.a();
            Result.Companion companion2 = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new zn0.a(mJError))));
        }
    }
}
