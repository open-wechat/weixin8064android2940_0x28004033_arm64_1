package pv;

import android.content.Context;
import com.tencent.pigeon.biz.BizPOIInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f330967d;

    /* renamed from: e */
    public Object f330968e;

    /* renamed from: f */
    public Object f330969f;

    /* renamed from: g */
    public int f330970g;

    /* renamed from: h */
    public /* synthetic */ Object f330971h;

    /* renamed from: i */
    public final /* synthetic */ r0 f330972i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(r0 r0Var, Continuation continuation) {
        super(2, continuation);
        this.f330972i = r0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        q0 q0Var = new q0(this.f330972i, continuation);
        q0Var.f330971h = obj;
        return q0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        r0 r0Var;
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f330970g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f330971h;
            r0 r0Var2 = this.f330972i;
            try {
                Result.Companion companion = Result.INSTANCE;
                this.f330971h = r0Var2;
                this.f330967d = x0Var;
                this.f330968e = this;
                this.f330969f = r0Var2;
                this.f330970g = 1;
                kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
                rVar.j();
                r0Var2.getClass();
                h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                ((g70.f) jVar).getClass();
                if (pp4.u.d(context, "android.permission.ACCESS_FINE_LOCATION", false)) {
                    r0Var2.f330983c = new n0(rVar, x0Var);
                    ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
                    ru0.p.d().j(r0Var2.f330985e, true, false, false);
                    rVar.l(new p0(r0Var2));
                } else {
                    rVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("No Location Permission"))));
                }
                obj = rVar.i();
                if (obj == aVar) {
                    return aVar;
                }
                r0Var = r0Var2;
            } catch (Throwable th6) {
                th = th6;
                r0Var = r0Var2;
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th));
                r0Var.f330982b = Result.m310boximpl(objM311constructorimpl);
                return oh5.f0.f319900a;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r0Var = (r0) this.f330969f;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th7) {
                th = th7;
                Result.Companion companion22 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th));
                r0Var.f330982b = Result.m310boximpl(objM311constructorimpl);
                return oh5.f0.f319900a;
            }
        }
        objM311constructorimpl = Result.m311constructorimpl((BizPOIInfo) obj);
        r0Var.f330982b = Result.m310boximpl(objM311constructorimpl);
        return oh5.f0.f319900a;
    }
}
