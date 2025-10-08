package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import yc2.i4;
import zd2.d4;

/* loaded from: classes.dex */
public final class u3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f267961d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v3 f267962e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(v3 v3Var, Continuation continuation) {
        super(2, continuation);
        this.f267962e = v3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u3(this.f267962e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f267961d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f267961d = 1;
            if (kotlinx.coroutines.j1.b(10000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
        }
        v3 v3Var = this.f267962e;
        if (!((zd2.x0) v3Var.business(zd2.x0.class)).O3()) {
            return f0Var;
        }
        if (!v3Var.N3()) {
            v3Var.O3(134217728, false, null);
        }
        if (((d4) v3Var.business(d4.class)).F) {
            bv4.m mVarC = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            i4 i4Var = i4.W1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", 1);
            jSONObject.put("type", 1);
            qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
        } else {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            t3 t3Var = new t3(v3Var, null);
            this.f267961d = 2;
            if (kotlinx.coroutines.l.g(f3Var, t3Var, this) == aVar) {
                return aVar;
            }
        }
        return f0Var;
    }
}
