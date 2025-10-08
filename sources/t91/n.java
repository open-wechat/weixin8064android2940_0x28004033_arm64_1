package t91;

import kotlin.Result;

/* loaded from: classes7.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f362667d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(kotlinx.coroutines.q qVar) {
        super(0);
        this.f362667d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) this.f362667d).resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        return oh5.f0.f319900a;
    }
}
