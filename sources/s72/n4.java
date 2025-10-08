package s72;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class n4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f353169d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(Continuation continuation) {
        super(0);
        this.f353169d = continuation;
    }

    @Override // di5.a
    public Object invoke() {
        Result.Companion companion = Result.INSTANCE;
        this.f353169d.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        return oh5.f0.f319900a;
    }
}
