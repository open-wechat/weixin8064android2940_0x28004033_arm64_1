package c72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class n0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f20114d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f20115e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(y0 y0Var, Continuation continuation) {
        super(2, continuation);
        this.f20115e = y0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n0(this.f20115e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f20114d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            this.f20114d = 1;
            if (kotlinx.coroutines.j1.b(60000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        y0 y0Var = this.f20115e;
        l0 l0Var = y0Var.f20202j;
        if (l0Var != null) {
            l0Var.a("release_job");
        }
        y0Var.f20202j = null;
        return oh5.f0.f319900a;
    }
}
