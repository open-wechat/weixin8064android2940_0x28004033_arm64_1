package dz0;

import com.tencent.pigeon.mm_foundation.FlutterCgiFinderExtInfo;
import com.tencent.pigeon.mm_foundation.FlutterCgiRequest;
import com.tencent.pigeon.mm_foundation.FlutterCgiResponse;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class aa extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f217064d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlutterCgiRequest f217065e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FlutterCgiFinderExtInfo f217066f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f217067g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(FlutterCgiRequest flutterCgiRequest, FlutterCgiFinderExtInfo flutterCgiFinderExtInfo, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f217065e = flutterCgiRequest;
        this.f217066f = flutterCgiFinderExtInfo;
        this.f217067g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new aa(this.f217065e, this.f217066f, this.f217067g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((aa) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f217064d;
        di5.l lVar = this.f217067g;
        oh5.f0 f0Var = oh5.f0.f319900a;
        try {
        } catch (Exception e16) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            z9 z9Var = new z9(lVar, e16, null);
            this.f217064d = 2;
            if (kotlinx.coroutines.l.g(f3Var, z9Var, this) == aVar) {
                return aVar;
            }
        }
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r9 r9Var = new r9(this.f217065e, this.f217066f);
            this.f217064d = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            ma5.g gVarJ = r9Var.j();
            gVarJ.K(new q9(rVar));
            rVar.l(new p9(gVarJ));
            obj = rVar.i();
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
        y9 y9Var = new y9(lVar, flutterCgiResponse, null);
        this.f217064d = 3;
        return kotlinx.coroutines.l.g(f3Var2, y9Var, this) == aVar ? aVar : f0Var;
    }
}
