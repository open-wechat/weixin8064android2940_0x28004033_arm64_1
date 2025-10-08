package cc2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f22243d;

    /* renamed from: e, reason: collision with root package name */
    public int f22244e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ boolean f22245f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p8 f22246g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22246g = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f5 f5Var = new f5(this.f22246g, continuation);
        f5Var.f22245f = ((Boolean) obj).booleanValue();
        return f5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f5) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22244e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f22245f;
            p8 p8Var = this.f22246g;
            this.f22243d = p8Var;
            this.f22245f = z16;
            this.f22244e = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            p8Var.i(2097152, !z16, true, new e5(z16, p8Var, new us4.n(rVar)));
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
