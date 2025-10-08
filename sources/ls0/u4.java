package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class u4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f300044d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f300045e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f300045e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u4(this.f300045e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f300044d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f300044d = 1;
            obj = this.f300045e.invoke(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
