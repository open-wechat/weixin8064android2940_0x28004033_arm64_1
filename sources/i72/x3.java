package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import y62.at;

/* loaded from: classes3.dex */
public final class x3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ y3 f268001d;

    /* renamed from: e */
    public final /* synthetic */ boolean f268002e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(y3 y3Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f268001d = y3Var;
        this.f268002e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x3(this.f268001d, this.f268002e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x3 x3Var = (x3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        at atVar = (at) this.f268001d.controller(at.class);
        if (atVar != null) {
            at.N3(atVar, this.f268002e, atVar.O3(), false, 4, null);
        }
        return oh5.f0.f319900a;
    }
}
