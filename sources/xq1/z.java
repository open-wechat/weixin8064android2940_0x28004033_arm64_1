package xq1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import zk5.y0;

/* loaded from: classes12.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426960d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f426961e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.datareport.cgi.p f426962f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(b0 b0Var, com.tencent.mm.plugin.datareport.cgi.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f426961e = b0Var;
        this.f426962f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f426961e, this.f426962f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426960d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y0 y0Var = this.f426961e.f426894k;
            this.f426960d = 1;
            if (((zk5.o) y0Var).p(this.f426962f, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
