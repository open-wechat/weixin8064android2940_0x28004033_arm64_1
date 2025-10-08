package qe0;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f335908d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f335909e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(u0 u0Var, Continuation continuation) {
        super(2, continuation);
        this.f335909e = u0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f335909e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f335908d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            u0 u0Var = this.f335909e;
            arrayList.add(u0Var.I3());
            this.f335908d = 1;
            u0.B3(u0Var, arrayList, this);
            if (f0Var == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
