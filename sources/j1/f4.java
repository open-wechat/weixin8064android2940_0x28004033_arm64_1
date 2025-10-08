package j1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f275608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f275609e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f275609e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f4(this.f275609e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f275608d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f275608d = 1;
            if (kotlinx.coroutines.j1.b(16L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return this.f275609e.invoke(new Long(System.nanoTime()));
    }
}
