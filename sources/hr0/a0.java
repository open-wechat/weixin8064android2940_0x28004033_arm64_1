package hr0;

import jr0.z7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import yq0.c3;

/* loaded from: classes6.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f264408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f264409e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f264410f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(c0 c0Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f264409e = c0Var;
        this.f264410f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f264409e, this.f264410f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264408d;
        c0 c0Var = this.f264409e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c0Var.e().setOnDismissListener(new y(this.f264410f));
            c0Var.e().setOnMakeupSwitch(new z(c0Var, null));
            z7 z7Var = c0Var.f264416g;
            this.f264408d = 1;
            obj = z7Var.J(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        c3 c3Var = (c3) obj;
        if (c0Var.f264416g.X != jr0.n.f282740f || c3Var != c0Var.e().getF65527i()) {
            c0Var.e().setMakeupModel(c3Var);
        }
        c0Var.e().b();
        return oh5.f0.f319900a;
    }
}
