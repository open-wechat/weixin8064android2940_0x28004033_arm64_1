package hr0;

import jr0.z7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import yq0.s1;

/* loaded from: classes6.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f264506d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f264507e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f264508f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(c0 c0Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f264507e = c0Var;
        this.f264508f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f264507e, this.f264508f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264506d;
        c0 c0Var = this.f264507e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c0Var.c().setOnDismissListener(new s(this.f264508f));
            c0Var.c().setOnFaceEffectSwitch(new t(c0Var, null));
            z7 z7Var = c0Var.f264416g;
            this.f264506d = 1;
            obj = z7Var.H(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        s1 s1Var = (s1) obj;
        if (c0Var.f264416g.X != jr0.n.f282741g || s1Var != c0Var.c().getF65511i()) {
            c0Var.c().setFaceEffectModel(s1Var);
        }
        c0Var.c().b();
        return oh5.f0.f319900a;
    }
}
