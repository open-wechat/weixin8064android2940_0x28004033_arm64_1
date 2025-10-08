package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f282871e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(z7 z7Var, float f16, Continuation continuation) {
        super(2, continuation);
        this.f282870d = z7Var;
        this.f282871e = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r3(this.f282870d, this.f282871e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "notifyHorizontalFOV", null);
        zj0.p0 p0Var = this.f282870d.H;
        if (p0Var == null) {
            return null;
        }
        p0Var.u(this.f282871e);
        return oh5.f0.f319900a;
    }
}
