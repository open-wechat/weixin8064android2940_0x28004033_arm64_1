package sf2;

import kotlin.Result;

/* loaded from: classes.dex */
public final class l5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f355455d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(kotlinx.coroutines.q qVar) {
        super(1);
        this.f355455d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) this.f355455d).resumeWith(Result.m311constructorimpl(new oh5.l(0, "")));
        return oh5.f0.f319900a;
    }
}
