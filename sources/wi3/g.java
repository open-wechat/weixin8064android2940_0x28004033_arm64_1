package wi3;

import kotlin.Result;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.r;
import oh5.f0;

/* loaded from: classes.dex */
public final class g extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.q f392237d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(kotlinx.coroutines.q qVar) {
        super(0);
        this.f392237d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        r rVar = (r) this.f392237d;
        boolean zM = rVar.m();
        f0 f0Var = f0.f319900a;
        if (zM) {
            Result.Companion companion = Result.INSTANCE;
            rVar.resumeWith(Result.m311constructorimpl(f0Var));
        }
        return f0Var;
    }
}
