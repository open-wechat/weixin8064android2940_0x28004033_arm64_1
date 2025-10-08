package fv0;

import dv0.t1;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f233798d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t1 f233799e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f233800f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f233801g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(t1 t1Var, long j16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f233799e = t1Var;
        this.f233800f = j16;
        this.f233801g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f233799e, this.f233800f, this.f233801g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f233798d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ct4.k kVar = ct4.r.f205992o;
            List listI = ph5.c0.i(r.class, o.class, q.class, k.class, n.class);
            t1 t1Var = this.f233799e;
            t1Var.getClass();
            ct4.z zVar = new ct4.z();
            zVar.l("PPCKey_Params", t1Var);
            zVar.l("PPCKey_InitCreateTime", new Long(this.f233800f));
            this.f233798d = 1;
            obj = ct4.k.b(kVar, listI, zVar, "SendMsgMgr", 0L, this, 8, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Long l16 = (Long) ((ct4.x) obj).f206005b.d("PPCKey_LocalMsgId");
        if (l16 != null) {
            this.f233801g.invoke(new Long(l16.longValue()));
        }
        return f0.f319900a;
    }
}
