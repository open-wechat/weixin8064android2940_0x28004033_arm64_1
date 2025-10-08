package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282693d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f282694e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(z7 z7Var, float f16, Continuation continuation) {
        super(2, continuation);
        this.f282693d = z7Var;
        this.f282694e = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l5(this.f282693d, this.f282694e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v vVar = this.f282693d.f283111s;
        v vVar2 = v.f282944f;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (vVar == vVar2) {
            kotlinx.coroutines.l.f(null, new k5(this.f282693d, this.f282694e, null), 1, null);
            return f0Var;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "setMusicVolume >> but state is " + this.f282693d.f283111s, null);
        return f0Var;
    }
}
