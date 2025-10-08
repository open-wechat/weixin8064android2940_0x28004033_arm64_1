package hp0;

import com.tencent.maas.base.MJID;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oq0.g f263821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gp0.n f263822e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(oq0.g gVar, gp0.n nVar, Continuation continuation) {
        super(2, continuation);
        this.f263821d = gVar;
        this.f263822e = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f263821d, this.f263822e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a aVar = (a) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        aVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        gp0.n nVar = this.f263822e;
        MJID mjid = nVar.f255126a;
        oq0.g gVar = this.f263821d;
        gVar.f(mjid);
        gVar.b(nVar.f255126a);
        return f0.f319900a;
    }
}
