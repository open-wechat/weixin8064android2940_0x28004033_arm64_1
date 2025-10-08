package xq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426203d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f426204e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f426205f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f426206g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(e1 e1Var, boolean z16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f426204e = e1Var;
        this.f426205f = z16;
        this.f426206g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f426204e, this.f426205f, this.f426206g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426203d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zj0.p0 p0Var = this.f426204e.f426316a;
            this.f426203d = 1;
            obj = p0Var.B(this.f426205f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        z0 z0Var = new z0(this.f426206g, zBooleanValue, null);
        this.f426203d = 2;
        if (kotlinx.coroutines.l.g(f3Var, z0Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
