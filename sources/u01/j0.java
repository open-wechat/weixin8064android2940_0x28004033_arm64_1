package u01;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f368719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gf5.k f368720e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f368721f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(long j16, gf5.k kVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f368719d = j16;
        this.f368720e = kVar;
        this.f368721f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f368719d, this.f368720e, this.f368721f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j0 j0Var = (j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("response ");
        sb6.append(this.f368719d);
        sb6.append(", resp ");
        gf5.k kVar = this.f368720e;
        sb6.append((kVar.f241472i[4] ? kVar.f241470g : com.tencent.mm.protobuf.g.f181695b).f181696a.length);
        m2.j("MicroMsg.NativeCgi", sb6.toString(), null);
        this.f368721f.invoke(kVar);
        return oh5.f0.f319900a;
    }
}
