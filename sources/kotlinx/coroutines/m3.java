package kotlinx.coroutines;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m3 extends v2 {

    /* renamed from: h, reason: collision with root package name */
    public final Continuation f293205h;

    public m3(Continuation continuation) {
        this.f293205h = continuation;
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        u((Throwable) obj);
        return oh5.f0.f319900a;
    }

    @Override // kotlinx.coroutines.f0
    public void u(Throwable th6) {
        Result.Companion companion = Result.INSTANCE;
        this.f293205h.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
    }
}
