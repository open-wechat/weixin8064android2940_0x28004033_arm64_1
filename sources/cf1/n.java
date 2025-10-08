package cf1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y3;

/* loaded from: classes3.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f23341d;

    /* renamed from: e */
    public final /* synthetic */ long f23342e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f23343f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(long j16, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f23342e = j16;
        this.f23343f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f23342e, this.f23343f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f23341d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m mVar = new m(this.f23343f, null);
            this.f23341d = 1;
            if (y3.b(this.f23342e, mVar, this) == aVar) {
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
