package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282982d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282983e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f282984f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7(z7 z7Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f282983e = z7Var;
        this.f282984f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v7(this.f282983e, this.f282984f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282982d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z7 z7Var = this.f282983e;
            boolean z16 = this.f282984f;
            z7Var.f283122x0 = z16;
            this.f282982d = 1;
            if (z7Var.q0(z16, this) == aVar) {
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
