package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431457d;

    /* renamed from: e */
    public final /* synthetic */ String f431458e;

    /* renamed from: f */
    public final /* synthetic */ long f431459f;

    /* renamed from: g */
    public final /* synthetic */ u3 f431460g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(String str, long j16, u3 u3Var, Continuation continuation) {
        super(2, continuation);
        this.f431458e = str;
        this.f431459f = j16;
        this.f431460g = u3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p3(this.f431458e, this.f431459f, this.f431460g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431457d;
        long j16 = this.f431459f;
        String str = this.f431458e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSubscribeNextLiveGuideController", "dismissDelay " + str + " start delay " + j16, null);
            this.f431457d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSubscribeNextLiveGuideController", "dismissDelay " + str + " after delay " + j16, null);
        this.f431460g.Y3(str, false);
        return oh5.f0.f319900a;
    }
}
