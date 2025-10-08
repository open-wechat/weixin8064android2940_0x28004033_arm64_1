package oc4;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import gl.p0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f317885d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f317886e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f317887f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, x xVar, Continuation continuation) {
        super(2, continuation);
        this.f317886e = str;
        this.f317887f = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f317886e, this.f317887f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f317885d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            rc4.e eVar = rc4.e.f344350a;
            String str = this.f317886e;
            p0 p0VarD = eVar.d(str);
            if (p0VarD == null) {
                m2.e(this.f317887f.f317919d, "deleteWork get info is null " + str, null);
                return f0Var;
            }
            u5.w.c(a3.f181960a).b(str);
            sc4.a.f354773a.a(p0VarD.field_work_id);
            eVar.f(str, 4002);
            o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            k kVar = new k(str, p0VarD, null);
            this.f317885d = 1;
            if (kotlinx.coroutines.l.g(f3Var, kVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
