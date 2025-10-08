package ka2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import tw4.u7;

/* loaded from: classes.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f287990d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f287991e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(w wVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f287990d = wVar;
        this.f287991e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f287990d, this.f287991e, continuation);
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
        u7.g(this.f287990d.f3734d.getContext(), this.f287991e);
        return f0.f319900a;
    }
}
