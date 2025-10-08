package k6;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f286555d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r6.g f286556e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v6.j f286557f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r6.g gVar, v6.j jVar, Continuation continuation) {
        super(2, continuation);
        this.f286556e = gVar;
        this.f286557f = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f286556e, this.f286557f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f286555d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f286555d = 1;
            obj = this.f286556e.b(this.f286557f, this);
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
