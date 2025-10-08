package md2;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.iz3;

/* loaded from: classes.dex */
public final class w3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f304269d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f304270e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tb2.e f304271f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ iz3 f304272g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f304273h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f304274i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(tb2.e eVar, iz3 iz3Var, Context context, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f304271f = eVar;
        this.f304272g = iz3Var;
        this.f304273h = context;
        this.f304274i = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        w3 w3Var = new w3(this.f304271f, this.f304272g, this.f304273h, this.f304274i, continuation);
        w3Var.f304270e = obj;
        return w3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.x0 x0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f304269d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0Var = (kotlinx.coroutines.x0) this.f304270e;
            th5.l f7257e = x0Var.getF7257e();
            v3 v3Var = new v3(this.f304271f, this.f304272g, null);
            this.f304270e = x0Var;
            this.f304269d = 1;
            obj = kotlinx.coroutines.l.g(f7257e, v3Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                if (i16 == 3) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (kotlinx.coroutines.x0) this.f304270e;
            ResultKt.throwOnFailure(obj);
        }
        oh5.l lVar = (oh5.l) obj;
        iz3 iz3Var = (iz3) lVar.f319908e;
        boolean zBooleanValue = ((Boolean) lVar.f319907d).booleanValue();
        if (iz3Var == null) {
            th5.l f7257e2 = x0Var.getF7257e();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            th5.l lVarPlus = f7257e2.plus(kotlinx.coroutines.internal.b0.f293133a);
            s3 s3Var = new s3(this.f304273h, null);
            this.f304270e = null;
            this.f304269d = 2;
            return kotlinx.coroutines.l.g(lVarPlus, s3Var, this) == aVar ? aVar : f0Var;
        }
        th5.l f7257e3 = x0Var.getF7257e();
        kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
        th5.l lVarPlus2 = f7257e3.plus(kotlinx.coroutines.internal.b0.f293133a);
        u3 u3Var = new u3(zBooleanValue, iz3Var, this.f304273h, this.f304274i, this.f304271f, null);
        this.f304270e = null;
        this.f304269d = 3;
        return kotlinx.coroutines.l.g(lVarPlus2, u3Var, this) == aVar ? aVar : f0Var;
    }
}
