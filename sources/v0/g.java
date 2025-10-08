package v0;

import j1.d5;
import j1.p4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f377443d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f377444e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f377445f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d5 f377446g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d5 f377447h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Object obj, d dVar, d5 d5Var, d5 d5Var2, Continuation continuation) {
        super(2, continuation);
        this.f377444e = obj;
        this.f377445f = dVar;
        this.f377446g = d5Var;
        this.f377447h = d5Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f377444e, this.f377445f, this.f377446g, this.f377447h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f377443d;
        d dVar = this.f377445f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!kotlin.jvm.internal.o.b(this.f377444e, ((p4) dVar.f377405e).getValue())) {
                d dVar2 = this.f377445f;
                Object obj2 = this.f377444e;
                o1 o1Var = i.f377474a;
                o oVar = (o) this.f377446g.getValue();
                this.f377443d = 1;
                if (d.b(dVar2, obj2, oVar, null, null, this, 12, null) == aVar) {
                    return aVar;
                }
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        o1 o1Var2 = i.f377474a;
        di5.l lVar = (di5.l) this.f377447h.getValue();
        if (lVar != null) {
            lVar.invoke(dVar.c());
        }
        return oh5.f0.f319900a;
    }
}
