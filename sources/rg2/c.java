package rg2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;

/* loaded from: classes3.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f345668d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f345669e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(long j16, Continuation continuation) {
        super(2, continuation);
        this.f345669e = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f345669e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f345668d;
        long j16 = this.f345669e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("checkRedDotEnterLive: clear preload live play core, liveId=");
            sb6.append(ah0.v.t(j16));
            sb6.append(", playerPreloadJob=");
            int i17 = bc.n.f14143g0;
            sb6.append(bc.m.f14142a);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSquareNewEntranceUI", sb6.toString(), null);
            kotlinx.coroutines.q2 q2Var = bc.m.f14142a;
            if (q2Var != null) {
                this.f345668d = 1;
                if (((b3) q2Var).S(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ni0.b.T1.d(j16, true);
        return oh5.f0.f319900a;
    }
}
