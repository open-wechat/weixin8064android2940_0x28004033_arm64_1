package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class el extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f430541d;

    /* renamed from: e */
    public final /* synthetic */ fl f430542e;

    /* renamed from: f */
    public final /* synthetic */ String f430543f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el(fl flVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f430542e = flVar;
        this.f430543f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new el(this.f430542e, this.f430543f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((el) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430541d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f430541d = 1;
            if (this.f430542e.O3(this.f430543f, false, this) == aVar) {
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
