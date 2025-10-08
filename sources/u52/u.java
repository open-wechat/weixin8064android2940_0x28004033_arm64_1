package u52;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f370135d;

    /* renamed from: e */
    public final /* synthetic */ c0 f370136e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(m82.h hVar, Continuation continuation, c0 c0Var) {
        super(2, continuation);
        this.f370135d = hVar;
        this.f370136e = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f370135d, continuation, this.f370136e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u uVar = (u) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        uVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f370135d).f303333b;
        m2.e(this.f370136e.f370077f, "get finderObject failed, " + aVar2.f303331a, null);
        return f0.f319900a;
    }
}
