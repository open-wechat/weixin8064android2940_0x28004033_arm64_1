package w0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f387890d;

    /* renamed from: e */
    public final /* synthetic */ boolean f387891e;

    /* renamed from: f */
    public final /* synthetic */ j1.u2 f387892f;

    /* renamed from: g */
    public final /* synthetic */ y0.o f387893g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(boolean z16, j1.u2 u2Var, y0.o oVar, Continuation continuation) {
        super(2, continuation);
        this.f387891e = z16;
        this.f387892f = u2Var;
        this.f387893g = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g1(this.f387891e, this.f387892f, this.f387893g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f387890d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.f387891e) {
                this.f387890d = 1;
                if (l1.d(this.f387892f, this.f387893g, this) == aVar) {
                    return aVar;
                }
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
