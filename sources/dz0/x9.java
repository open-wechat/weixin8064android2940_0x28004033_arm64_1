package dz0;

import com.tencent.pigeon.mm_foundation.FlutterCgiRequest;
import com.tencent.pigeon.mm_foundation.FlutterCgiResponse;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class x9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f217512d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlutterCgiRequest f217513e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f217514f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9(FlutterCgiRequest flutterCgiRequest, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f217513e = flutterCgiRequest;
        this.f217514f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x9(this.f217513e, this.f217514f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f217512d;
        di5.l lVar = this.f217514f;
        oh5.f0 f0Var = oh5.f0.f319900a;
        try {
        } catch (Exception e16) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            w9 w9Var = new w9(lVar, e16, null);
            this.f217512d = 2;
            if (kotlinx.coroutines.l.g(f3Var, w9Var, this) == aVar) {
                return aVar;
            }
        }
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o9 o9Var = new o9(this.f217513e);
            this.f217512d = 1;
            obj = o9Var.p(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                    return f0Var;
                }
                if (i16 == 3) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        FlutterCgiResponse flutterCgiResponse = (FlutterCgiResponse) obj;
        kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
        v9 v9Var = new v9(lVar, flutterCgiResponse, null);
        this.f217512d = 3;
        return kotlinx.coroutines.l.g(f3Var2, v9Var, this) == aVar ? aVar : f0Var;
    }
}
