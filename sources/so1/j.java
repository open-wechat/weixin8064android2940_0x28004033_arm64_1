package so1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f357707d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f357708e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ uo1.b f357709f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(di5.p pVar, uo1.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f357708e = pVar;
        this.f357709f = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f357708e, this.f357709f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357707d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f357707d = 1;
            obj = this.f357708e.invoke(this.f357709f, this);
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
