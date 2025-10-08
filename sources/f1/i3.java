package f1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class i3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f225085d;

    /* renamed from: e */
    public /* synthetic */ Object f225086e;

    /* renamed from: f */
    public final /* synthetic */ j3 f225087f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(j3 j3Var, Continuation continuation) {
        super(2, continuation);
        this.f225087f = j3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        i3 i3Var = new i3(this.f225087f, continuation);
        i3Var.f225086e = obj;
        return i3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i3) create((l2.a0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f225085d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.a0 a0Var = (l2.a0) this.f225086e;
            l3 l3Var = this.f225087f.f225123e;
            if (l3Var == null) {
                kotlin.jvm.internal.o.o("longPressDragObserver");
                throw null;
            }
            this.f225085d = 1;
            if (x2.a(a0Var, l3Var, this) == aVar) {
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
