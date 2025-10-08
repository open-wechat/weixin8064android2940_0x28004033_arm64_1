package of5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes8.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f319407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f319408e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f319409f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(String str, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f319408e = str;
        this.f319409f = obj;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f319408e, this.f319409f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f319407d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (s.f319413b.h()) {
                this.f319407d = 1;
                if (kotlinx.coroutines.l.g(s.f319421j, new r(this.f319408e, this.f319409f, null), this) == aVar) {
                    return aVar;
                }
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
