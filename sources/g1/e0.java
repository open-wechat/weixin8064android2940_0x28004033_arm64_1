package g1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import v0.o1;

/* loaded from: classes12.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f234814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0.d f234815e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f234816f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(v0.d dVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f234815e = dVar;
        this.f234816f = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f234815e, this.f234816f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f234814d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            v0.d dVar = this.f234815e;
            z1.e eVar = new z1.e(this.f234816f);
            o1 o1Var = h0.f234843d;
            this.f234814d = 1;
            if (v0.d.b(dVar, eVar, o1Var, null, null, this, 12, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
