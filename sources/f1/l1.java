package f1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f225163d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f225164e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l3 f225165f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(l3 l3Var, Continuation continuation) {
        super(2, continuation);
        this.f225165f = l3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        l1 l1Var = new l1(this.f225165f, continuation);
        l1Var.f225164e = obj;
        return l1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l1) create((l2.a0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f225163d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.a0 a0Var = (l2.a0) this.f225164e;
            this.f225163d = 1;
            Object objF = kotlinx.coroutines.y0.f(new m2(a0Var, this.f225165f, null), this);
            if (objF != aVar) {
                objF = f0Var;
            }
            if (objF == aVar) {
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
