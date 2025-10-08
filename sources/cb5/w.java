package cb5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f21994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bb5.g f21995e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f21996f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(bb5.g gVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f21995e = gVar;
        this.f21996f = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f21995e, this.f21996f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f21994d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = this.f21996f;
            this.f21994d = 1;
            if (this.f21995e.f14109c.h(j16, true, null, this) == aVar) {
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
