package re2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import qb2.nc;
import qe2.z2;
import tw4.u7;
import wq4.ue1;

/* loaded from: classes.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f344562d;

    /* renamed from: e */
    public final /* synthetic */ Integer f344563e;

    /* renamed from: f */
    public final /* synthetic */ f f344564f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Integer num, f fVar, Continuation continuation) {
        super(2, continuation);
        this.f344563e = num;
        this.f344564f = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f344563e, this.f344564f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        vh0.p pVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f344562d;
        f0 f0Var = f0.f319900a;
        f fVar = this.f344564f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                int iIntValue = this.f344563e.intValue();
                long j16 = ((zd2.x0) fVar.P0(zd2.x0.class)).f444313m;
                tb2.e eVar = tb2.e.f363001m;
                com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(eVar != null ? ((zd2.x0) eVar.a(zd2.x0.class)).f444314n : null);
                Context context = fVar.f3734d.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                rb2.a0 a0Var = new rb2.a0(iIntValue, j16, gVarB, np2.c.e(context));
                this.f344562d = 1;
                objA = ch0.h.a(a0Var, 0L, null, this, 3, null);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objA = obj;
            }
            ue1 ue1Var = (ue1) objA;
            m2.j("FinderLiveLotteryBubblePlugin", "#finallyRequestAttendLotteryWithFollowOrReserveCondition resp " + ue1Var.getInteger(1), null);
            boolean zJ3 = ((z2) fVar.P0(z2.class)).J3();
            ni0.s sVarQ0 = nc.f334681a.q0();
            boolean z16 = (sVarQ0 == null || (pVar = sVarQ0.D) == null || !pVar.i()) ? false : true;
            m2.j("FinderLiveLotteryBubblePlugin", "finallyRequestAttendLotteryWithFollowOrReserveCondition isRunning:" + zJ3 + ",normalMode:" + z16, null);
            if (zJ3) {
                if (ue1Var.getInteger(1) == 1) {
                    if (z16) {
                        fVar.u1();
                    } else {
                        z2 z2Var = (z2) fVar.P0(z2.class);
                        z2Var.f336345s = z2Var.f336339m;
                        m2.j("MMFinder.LiveLotterySlice", "cacheLotteryInfo:" + z2Var.f336345s, null);
                    }
                } else if (ah0.v.y(ue1Var.getInteger(2), 4)) {
                    Context context2 = a3.f181960a;
                    u7.makeText(context2, context2.getResources().getString(R.string.dzd), 0).show();
                }
            }
            return f0Var;
        } catch (ch0.j e16) {
            m2.j("FinderLiveLotteryBubblePlugin", "#finallyRequestAttendLotteryWithFollowOrReserveCondition errorCode=" + e16.f23798f + " errorType=" + e16.f23797e + " error.message " + e16.f23799g, null);
            return f0Var;
        }
    }
}
