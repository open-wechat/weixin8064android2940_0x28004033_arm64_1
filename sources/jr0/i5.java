package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ z7 f282636d;

    /* renamed from: e */
    public final /* synthetic */ qf.d f282637e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(z7 z7Var, qf.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f282636d = z7Var;
        this.f282637e = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i5(this.f282636d, this.f282637e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v vVar = this.f282636d.f283111s;
        v vVar2 = v.f282944f;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (vVar == vVar2) {
            kotlinx.coroutines.l.f(null, new h5(this.f282636d, this.f282637e, null), 1, null);
            return f0Var;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "setFaceGender >> but state is " + this.f282636d.f283111s, null);
        return f0Var;
    }
}
