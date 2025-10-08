package bw;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f18527d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f18528e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f18529f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(f1 f1Var, String str, List list, Continuation continuation) {
        super(2, continuation);
        this.f18527d = f1Var;
        this.f18528e = str;
        this.f18529f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f18527d, this.f18528e, this.f18529f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s sVar = (s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        sVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ((g) this.f18527d).da(this.f18528e, this.f18529f, true);
        return oh5.f0.f319900a;
    }
}
