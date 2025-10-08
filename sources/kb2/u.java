package kb2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import tw4.u7;

/* loaded from: classes.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f288143d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f288144e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b0 f288145f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(m82.h hVar, Continuation continuation, boolean z16, b0 b0Var) {
        super(2, continuation);
        this.f288143d = hVar;
        this.f288144e = z16;
        this.f288145f = b0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f288143d, continuation, this.f288144e, this.f288145f);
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
        if (this.f288144e) {
            u7.h(this.f288145f.f3734d.getContext(), "\u64cd\u4f5c\u6210\u529f");
        }
        return f0.f319900a;
    }
}
