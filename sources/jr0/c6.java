package jr0;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282498d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282499e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zj0.p0 f282500f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ yq0.w f282501g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(z7 z7Var, zj0.p0 p0Var, yq0.w wVar, Continuation continuation) {
        super(2, continuation);
        this.f282499e = z7Var;
        this.f282500f = p0Var;
        this.f282501g = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c6(this.f282499e, this.f282500f, this.f282501g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282498d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f282498d = 1;
            ReentrantLock reentrantLock = z7.P1;
            if (this.f282499e.z(this.f282500f, this.f282501g, this) == aVar) {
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
