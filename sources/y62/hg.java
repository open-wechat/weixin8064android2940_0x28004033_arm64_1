package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class hg extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430822d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sg f430823e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg(sg sgVar, Continuation continuation) {
        super(2, continuation);
        this.f430823e = sgVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new hg(this.f430823e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((hg) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430822d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f430822d = 1;
            if (kotlinx.coroutines.j1.b(1000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        sg.N3(this.f430823e);
        return oh5.f0.f319900a;
    }
}
