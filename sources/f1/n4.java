package f1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class n4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f225203d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f225204e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f225205f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f225206g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0.o f225207h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ j1.d5 f225208i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(kotlinx.coroutines.x0 x0Var, j1.u2 u2Var, y0.o oVar, j1.d5 d5Var, Continuation continuation) {
        super(2, continuation);
        this.f225205f = x0Var;
        this.f225206g = u2Var;
        this.f225207h = oVar;
        this.f225208i = d5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n4 n4Var = new n4(this.f225205f, this.f225206g, this.f225207h, this.f225208i, continuation);
        n4Var.f225204e = obj;
        return n4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n4) create((l2.a0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f225203d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.a0 a0Var = (l2.a0) this.f225204e;
            l4 l4Var = new l4(this.f225205f, this.f225206g, this.f225207h, null);
            m4 m4Var = new m4(this.f225208i);
            this.f225203d = 1;
            if (x0.d4.c(a0Var, l4Var, m4Var, this) == aVar) {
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
