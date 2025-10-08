package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431511d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f431512e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t1 f431513f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(long j16, t1 t1Var, Continuation continuation) {
        super(2, continuation);
        this.f431512e = j16;
        this.f431513f = t1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q1(this.f431512e, this.f431513f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431511d;
        long j16 = this.f431512e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("FinderCreateLiveGuideController", "dismissJob start", null);
            this.f431511d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderCreateLiveGuideController", "dismiss after delay " + j16, null);
        this.f431513f.Y3("delayDismissAfterClickJob", false);
        return oh5.f0.f319900a;
    }
}
