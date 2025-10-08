package xq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f426656d;

    /* renamed from: e, reason: collision with root package name */
    public int f426657e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s3 f426658f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(s3 s3Var, Continuation continuation) {
        super(2, continuation);
        this.f426658f = s3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q3(this.f426658f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426657e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s3 s3Var = this.f426658f;
            this.f426656d = s3Var;
            this.f426657e = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            po0.c0 c0Var = s3Var.f426698b;
            p3 p3Var = new p3(rVar);
            c0Var.getClass();
            kotlinx.coroutines.l.d(c0Var.f329121a, null, null, new po0.z(c0Var, p3Var, null), 3, null);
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
