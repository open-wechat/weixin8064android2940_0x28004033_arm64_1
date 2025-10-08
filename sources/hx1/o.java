package hx1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f265575d;

    /* renamed from: e */
    public final /* synthetic */ b f265576e;

    /* renamed from: f */
    public final /* synthetic */ r f265577f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(b bVar, r rVar, Continuation continuation) {
        super(2, continuation);
        this.f265576e = bVar;
        this.f265577f = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o oVar = new o(this.f265576e, this.f265577f, continuation);
        oVar.f265575d = obj;
        return oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return kotlinx.coroutines.l.d((x0) this.f265575d, null, null, new n(this.f265576e, this.f265577f, null), 3, null);
    }
}
