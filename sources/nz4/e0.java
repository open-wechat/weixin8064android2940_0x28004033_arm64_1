package nz4;

import com.tencent.mm.storage.i8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f315656d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f315657e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(i8 i8Var, i0 i0Var, Continuation continuation) {
        super(2, continuation);
        this.f315656d = i8Var;
        this.f315657e = i0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f315656d, this.f315657e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e0 e0Var = (e0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        i8 i8Var = this.f315656d;
        String strV0 = i8Var.V0();
        kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
        h00.f fVar = new h00.f(strV0, i8Var.P0());
        fVar.f257211c = this.f315657e.f315681d;
        fVar.f257214f = h00.b.f257190f;
        ((d00.e) ((e00.i) bv4.n0.c(e00.i.class))).Fa(fVar);
        return oh5.f0.f319900a;
    }
}
