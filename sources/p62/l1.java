package p62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class l1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f324907d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p1 f324908e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f324909f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(p1 p1Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f324908e = p1Var;
        this.f324909f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l1(this.f324908e, this.f324909f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324907d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f324907d = 1;
            if (kotlinx.coroutines.j1.b(1000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        p1 p1Var = this.f324908e;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarX0 = p1Var.f325034g.X0();
        if (k0VarX0 != null) {
            ld2.u.o(k0VarX0, null, null, new k1(p1Var, this.f324909f, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
