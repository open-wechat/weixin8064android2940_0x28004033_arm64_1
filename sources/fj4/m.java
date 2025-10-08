package fj4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f229849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f229850e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(h0 h0Var, p pVar, Continuation continuation) {
        super(2, continuation);
        this.f229849d = h0Var;
        this.f229850e = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f229849d, this.f229850e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m mVar = (m) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        mVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f229849d.f292782d = this.f229850e.c().f171880a.getUrl();
        return f0.f319900a;
    }
}
