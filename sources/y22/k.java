package y22;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.b51;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class k extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f428797d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f428798e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f428799f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(com.tencent.mm.modelbase.f fVar, c0 c0Var, n nVar, Continuation continuation) {
        super(2, continuation);
        this.f428797d = fVar;
        this.f428798e = c0Var;
        this.f428799f = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f428797d, this.f428798e, this.f428799f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k kVar = (k) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        kVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        b51 b51Var;
        vr2 vr2Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("MicroMsg.FinderTopicTabUIC", "[request] launch ui", null);
        com.tencent.mm.modelbase.f fVar = this.f428797d;
        int i16 = fVar.f66520a;
        n nVar = this.f428799f;
        c0 c0Var = this.f428798e;
        if (i16 == 0 && fVar.f66521b == 0 && (b51Var = (b51) fVar.f66523d) != null && (vr2Var = (vr2) b51Var.getCustom(1)) != null) {
            nVar.f11280w = vr2Var;
            nVar.s4(vr2Var);
            c0Var.f292771d = nVar.K4(vr2Var);
        }
        if (!c0Var.f292771d) {
            nVar.q4(fVar.f66521b, fVar.f66522c);
        }
        return f0.f319900a;
    }
}
