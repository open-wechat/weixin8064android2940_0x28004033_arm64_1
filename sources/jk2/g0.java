package jk2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f280557d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f280558e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f280559f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(boolean z16, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f280558e = z16;
        this.f280559f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f280558e, this.f280559f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f280557d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = this.f280558e ? 3000L : 1600L;
            this.f280557d = 1;
            if (j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f280559f.invoke();
        return oh5.f0.f319900a;
    }
}
