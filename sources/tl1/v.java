package tl1;

import kotlin.Result;
import oh5.f0;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ di5.a f365423d;

    /* renamed from: e */
    public final /* synthetic */ kotlinx.coroutines.q f365424e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(di5.a aVar, kotlinx.coroutines.q qVar) {
        super(0);
        this.f365423d = aVar;
        this.f365424e = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f365423d.invoke();
        Result.Companion companion = Result.INSTANCE;
        f0 f0Var = f0.f319900a;
        ((kotlinx.coroutines.r) this.f365424e).resumeWith(Result.m311constructorimpl(f0Var));
        return f0Var;
    }
}
