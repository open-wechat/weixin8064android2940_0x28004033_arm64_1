package rq0;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348139d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f348140e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n5 f348141f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(n5 n5Var, Continuation continuation) {
        super(2, continuation);
        this.f348141f = n5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m5 m5Var = new m5(this.f348141f, continuation);
        m5Var.f348140e = obj;
        return m5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348139d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f348140e;
            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.q7.b("MaasCache") + "/MovieComposing/", "materials");
            if (!r6Var.m()) {
                r6Var.H();
            }
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            n5 n5Var = this.f348141f;
            List listI = ph5.c0.i(kotlinx.coroutines.l.b(x0Var, o0Var, null, new j5(n5Var, r6Var, null), 2, null), kotlinx.coroutines.l.b(x0Var, o0Var, null, new k5(n5Var, r6Var, null), 2, null), kotlinx.coroutines.l.b(x0Var, o0Var, null, new l5(n5Var, r6Var, null), 2, null));
            this.f348139d = 1;
            if (kotlinx.coroutines.h.a(listI, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
