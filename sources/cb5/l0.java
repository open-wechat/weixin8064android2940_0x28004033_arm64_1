package cb5;

import kotlin.Result;

/* loaded from: classes.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f21951d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(kotlinx.coroutines.q qVar) {
        super(0);
        this.f21951d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) this.f21951d).resumeWith(Result.m311constructorimpl(0));
        return oh5.f0.f319900a;
    }
}
