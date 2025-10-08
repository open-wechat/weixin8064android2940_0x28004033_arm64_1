package hu0;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f265008d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f265009e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f265010f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Continuation continuation, v vVar, String str, Continuation continuation2) {
        super(2, continuation2);
        this.f265008d = continuation;
        this.f265009e = vVar;
        this.f265010f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f265008d, this.f265009e, this.f265010f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k kVar = (k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        kVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Result.Companion companion = Result.INSTANCE;
        this.f265008d.resumeWith(Result.m311constructorimpl(Boolean.valueOf(this.f265009e.N3().containsKey(this.f265010f))));
        return oh5.f0.f319900a;
    }
}
