package pv;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f330950d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(r0 r0Var, Continuation continuation) {
        super(2, continuation);
        this.f330950d = r0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o0(this.f330950d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o0 o0Var = (o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ru0.p pVarD;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            if (((o20.g) bv4.n0.c(o20.g.class)) != null && (pVarD = ru0.p.d()) != null) {
                pVarD.k(this.f330950d.f330985e);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FlutterBizGetPOIHelper", "stop locationGeo failed: " + e16.getMessage(), null);
        }
        return oh5.f0.f319900a;
    }
}
