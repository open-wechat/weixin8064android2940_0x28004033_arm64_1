package ct4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f205954d;

    /* renamed from: e, reason: collision with root package name */
    public int f205955e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f205956f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z f205957g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ft4.d f205958h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(f0 f0Var, z zVar, ft4.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f205956f = f0Var;
        this.f205957g = zVar;
        this.f205958h = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f205956f, this.f205957g, this.f205958h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f205955e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ft4.d dVar = this.f205958h;
            kotlin.jvm.internal.o.e(dVar, "null cannot be cast to non-null type InAction of com.tencent.mm.sdk.pipeline.ProcessorPipelineComponent.onCreate.<no name provided>.invoke$lambda$0");
            f0 f0Var2 = this.f205956f;
            this.f205954d = f0Var2;
            this.f205955e = 1;
            Object objI = f0Var2.i(this.f205957g, (ft4.b) dVar, this);
            if (objI == aVar) {
                return aVar;
            }
            f0Var = f0Var2;
            obj = objI;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f0Var = (f0) this.f205954d;
            ResultKt.throwOnFailure(obj);
        }
        f0Var.a((ft4.d) obj);
        return oh5.f0.f319900a;
    }
}
