package iq1;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class b extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f271991d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f271992e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(l lVar, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f271991d = lVar;
        this.f271992e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f271991d, this.f271992e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b bVar = (b) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        bVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m mVar = (m) this.f271992e.invoke();
        l lVar = this.f271991d;
        lVar.getClass();
        o.g(mVar, "<set-?>");
        lVar.f272017b = mVar;
        return f0.f319900a;
    }
}
