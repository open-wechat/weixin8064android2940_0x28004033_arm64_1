package te2;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.aj1;
import wq4.fs1;

/* loaded from: classes.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f364128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f364129e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(m82.h hVar, Continuation continuation, Context context) {
        super(2, continuation);
        this.f364128d = hVar;
        this.f364129e = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f364128d, continuation, this.f364129e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y yVar = (y) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        yVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f364128d).f303333b;
        StringBuilder sb6 = new StringBuilder("[FinderMakePackageOrderRequest] failed, pb = ");
        ch0.j jVar = aVar2.f303331a;
        Boolean boolValueOf = null;
        sb6.append((jVar == null || (fVar = jVar.f23800h) == null) ? null : ah0.b0.g(fVar));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryGiftCreate", sb6.toString(), null);
        ch0.j jVar2 = aVar2.f303331a;
        com.tencent.mm.protobuf.f fVar2 = jVar2 != null ? jVar2.f23800h : null;
        fs1 fs1Var = fVar2 instanceof fs1 ? (fs1) fVar2 : null;
        if (fs1Var != null) {
            aj1 aj1Var = (aj1) fs1Var.getCustom(3);
            Integer num = jVar2 != null ? new Integer(jVar2.f23797e) : null;
            Integer num2 = jVar2 != null ? new Integer(jVar2.f23798f) : null;
            if (aj1Var != null && num != null && num2 != null) {
                boolValueOf = Boolean.valueOf(xp2.d.f425846a.j(num.intValue(), num2.intValue(), aj1Var));
            }
            if (boolValueOf == null) {
                ah0.v.V(new b0(this.f364129e));
            }
        }
        return oh5.f0.f319900a;
    }
}
