package k6;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f286552d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f286553e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v6.j f286554f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, v6.j jVar, Continuation continuation) {
        super(2, continuation);
        this.f286553e = pVar;
        this.f286554f = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f286553e, this.f286554f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f286552d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f286552d = 1;
            obj = p.a(this.f286553e, this.f286554f, 1, this);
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
