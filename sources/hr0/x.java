package hr0;

import jr0.z7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import yq0.j2;

/* loaded from: classes6.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f264519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f264520e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f264521f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(c0 c0Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f264520e = c0Var;
        this.f264521f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f264520e, this.f264521f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264519d;
        c0 c0Var = this.f264520e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c0Var.d().setOnDismissListener(new v(this.f264521f));
            c0Var.d().setOnFilterSwitch(new w(c0Var, null));
            z7 z7Var = c0Var.f264416g;
            this.f264519d = 1;
            obj = z7Var.I(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        j2 j2Var = (j2) obj;
        if (c0Var.f264416g.X != jr0.n.f282739e || j2Var != c0Var.d().getF65519m()) {
            c0Var.d().setFilterModel(j2Var);
        }
        c0Var.d().c();
        return oh5.f0.f319900a;
    }
}
