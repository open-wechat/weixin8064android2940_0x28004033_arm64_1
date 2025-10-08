package bd0;

import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class o1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f14361d;

    /* renamed from: e, reason: collision with root package name */
    public Object f14362e;

    /* renamed from: f, reason: collision with root package name */
    public Object f14363f;

    /* renamed from: g, reason: collision with root package name */
    public int f14364g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f14365h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f14366i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p1 f14367m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(kotlin.jvm.internal.h0 h0Var, ViewGroup viewGroup, p1 p1Var, Continuation continuation) {
        super(2, continuation);
        this.f14365h = h0Var;
        this.f14366i = viewGroup;
        this.f14367m = p1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o1(this.f14365h, this.f14366i, this.f14367m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.h0 h0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f14364g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ViewGroup viewGroup = this.f14366i;
            this.f14361d = viewGroup;
            p1 p1Var = this.f14367m;
            this.f14362e = p1Var;
            kotlin.jvm.internal.h0 h0Var2 = this.f14365h;
            this.f14363f = h0Var2;
            this.f14364g = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            viewGroup.post(new n1(viewGroup, p1Var, rVar));
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
            h0Var = h0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h0Var = (kotlin.jvm.internal.h0) this.f14363f;
            ResultKt.throwOnFailure(obj);
        }
        h0Var.f292782d = obj;
        return oh5.f0.f319900a;
    }
}
