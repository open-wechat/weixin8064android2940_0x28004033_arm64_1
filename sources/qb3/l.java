package qb3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f335221d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f335222e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ us4.i f335223f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f335224g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f335225h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ n f335226i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ h2 f335227m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(f fVar, us4.i iVar, c cVar, d dVar, n nVar, h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f335222e = fVar;
        this.f335223f = iVar;
        this.f335224g = cVar;
        this.f335225h = dVar;
        this.f335226i = nVar;
        this.f335227m = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f335222e, this.f335223f, this.f335224g, this.f335225h, this.f335226i, this.f335227m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f335221d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.j jVarA = this.f335222e.a(this.f335223f, this.f335224g);
            k kVar = new k(this.f335225h, this.f335226i, this.f335224g, this.f335227m, this.f335223f);
            this.f335221d = 1;
            if (jVarA.a(kVar, this) == aVar) {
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
