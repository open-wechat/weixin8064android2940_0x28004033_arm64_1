package u52;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f370097d;

    /* renamed from: e */
    public final /* synthetic */ o f370098e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(m82.h hVar, Continuation continuation, o oVar) {
        super(2, continuation);
        this.f370097d = hVar;
        this.f370098e = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f370097d, continuation, this.f370098e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f fVar = (f) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        fVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f370097d).f303333b;
        m2.e(this.f370098e.f370119c, "get finderObject failed, " + aVar2.f303331a, null);
        return f0.f319900a;
    }
}
