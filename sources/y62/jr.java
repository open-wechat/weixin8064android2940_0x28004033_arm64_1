package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jr extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431032d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f431033e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pr f431034f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr(long j16, pr prVar, Continuation continuation) {
        super(2, continuation);
        this.f431033e = j16;
        this.f431034f = prVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new jr(this.f431033e, this.f431034f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((jr) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431032d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("checkDismissAfterReserve: dismiss after click, delay=");
            long j16 = this.f431033e;
            sb6.append(j16);
            com.tencent.mm.sdk.platformtools.m2.j("LiveReserveNoticeGuideController", sb6.toString(), null);
            this.f431032d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        pr prVar = this.f431034f;
        prVar.a4("dismissAfterReserve", false);
        prVar.f431497s = null;
        return oh5.f0.f319900a;
    }
}
