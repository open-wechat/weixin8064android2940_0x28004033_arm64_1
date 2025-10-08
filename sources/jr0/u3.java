package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282930d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f282931e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(z7 z7Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f282930d = z7Var;
        this.f282931e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u3(this.f282930d, this.f282931e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "notifySwitchCamera", null);
        zj0.p0 p0Var = this.f282930d.H;
        if (p0Var == null) {
            return null;
        }
        p0Var.s(this.f282931e);
        return oh5.f0.f319900a;
    }
}
