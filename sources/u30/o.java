package u30;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f369240d;

    /* renamed from: e */
    public final /* synthetic */ s f369241e;

    /* renamed from: f */
    public final /* synthetic */ h30.h f369242f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(s sVar, h30.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f369241e = sVar;
        this.f369242f = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f369241e, this.f369242f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f369240d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f369240d = 1;
            if (this.f369241e.cb(this.f369242f, true, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
