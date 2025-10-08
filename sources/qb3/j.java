package qb3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f335210d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f335211e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ us4.i f335212f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f335213g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f335214h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h2 f335215i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar, us4.i iVar, c cVar, d dVar, h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f335211e = nVar;
        this.f335212f = iVar;
        this.f335213g = cVar;
        this.f335214h = dVar;
        this.f335215i = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f335211e, this.f335212f, this.f335213g, this.f335214h, this.f335215i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f335210d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n nVar = this.f335211e;
            us4.i iVar = this.f335212f;
            c cVar = this.f335213g;
            d dVar = this.f335214h;
            h2 h2Var = this.f335215i;
            this.f335210d = 1;
            if (n.d(nVar, iVar, cVar, dVar, h2Var, this) == aVar) {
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
