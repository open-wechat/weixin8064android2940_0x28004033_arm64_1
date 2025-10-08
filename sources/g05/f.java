package g05;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class f extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f234762d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f234763e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h2 f234764f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f234763e = hVar;
        this.f234764f = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f234763e, this.f234764f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f234762d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f234762d = 1;
            if (this.f234763e.b(this.f234764f, this) == aVar) {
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
