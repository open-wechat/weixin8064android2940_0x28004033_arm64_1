package cp0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.gb;

/* loaded from: classes12.dex */
public final class r5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f205015d;

    /* renamed from: e */
    public final /* synthetic */ q6 f205016e;

    /* renamed from: f */
    public final /* synthetic */ float f205017f;

    /* renamed from: g */
    public final /* synthetic */ pq0.a0 f205018g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(q6 q6Var, float f16, pq0.a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f205016e = q6Var;
        this.f205017f = f16;
        this.f205018g = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r5(this.f205016e, this.f205017f, this.f205018g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f205015d;
        q6 q6Var = this.f205016e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MJTime mJTimeL4 = q6Var.l4(new Double(this.f205017f));
            this.f205015d = 1;
            if (q6.h4(q6Var, mJTimeL4, false, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        pq0.r rVarN = this.f205018g.n();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (rVarN != null) {
            MJTime mJTimeAdd = rVarN.h().add(q6Var.m4());
            MJTime mJTime = (MJTime) q6Var.G3().D.getValue();
            if (mJTime == null) {
                mJTime = MJTime.InvalidTime;
            }
            if (mJTime.isValid()) {
                gb gbVarM3 = q6Var.M3();
                kotlin.jvm.internal.o.d(mJTimeAdd);
                gbVarM3.Y3(mJTimeAdd, mJTime);
            }
        }
        return f0Var;
    }
}
