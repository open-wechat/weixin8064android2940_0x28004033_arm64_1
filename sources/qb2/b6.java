package qb2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.rf4;
import wq4.wf5;

/* loaded from: classes3.dex */
public final class b6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f334191d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rf4 f334192e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(rf4 rf4Var, Continuation continuation) {
        super(2, continuation);
        this.f334192e = rf4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b6(this.f334192e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f334191d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bv4.m mVarC = bv4.n0.c(rw.u.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            rw.w wVarE5 = rw.u.e5((rw.u) mVarC, null, 1, null);
            rf4 rf4Var = this.f334192e;
            wf5 wf5Var = (wf5) rf4Var.getCustom(1);
            String string = wf5Var != null ? wf5Var.getString(0) : null;
            wf5 wf5Var2 = (wf5) rf4Var.getCustom(1);
            String string2 = wf5Var2 != null ? wf5Var2.getString(1) : null;
            this.f334191d = 1;
            if (rw.w.u9(wVarE5, string, true, string2, 0, 0, null, null, this, 120, null) == aVar) {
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
