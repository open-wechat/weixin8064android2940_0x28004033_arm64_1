package po0;

import kotlin.Result;

/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f329134d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(kotlinx.coroutines.q qVar) {
        super(0);
        this.f329134d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) this.f329134d).resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        return oh5.f0.f319900a;
    }
}
