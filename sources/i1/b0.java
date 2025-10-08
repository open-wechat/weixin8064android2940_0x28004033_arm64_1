package i1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f266088d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f266089e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f266090f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0.o f266091g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d0 d0Var, float f16, v0.o oVar, Continuation continuation) {
        super(2, continuation);
        this.f266089e = d0Var;
        this.f266090f = f16;
        this.f266091g = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f266089e, this.f266090f, this.f266091g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f266088d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            v0.d dVar = this.f266089e.f266106c;
            Float f16 = new Float(this.f266090f);
            v0.o oVar = this.f266091g;
            this.f266088d = 1;
            if (v0.d.b(dVar, f16, oVar, null, null, this, 12, null) == aVar) {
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
