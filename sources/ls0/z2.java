package ls0;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class z2 extends sg0.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f300203d;

    public z2(Continuation continuation) {
        this.f300203d = continuation;
    }

    @Override // sg0.t
    public void b() {
        Result.Companion companion = Result.INSTANCE;
        this.f300203d.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
    }
}
