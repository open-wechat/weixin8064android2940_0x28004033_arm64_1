package nb4;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f309716d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f309717e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(b bVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f309716d = bVar;
        this.f309717e = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f309716d, this.f309717e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q qVar = (q) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        qVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("doPreloadMaterials, play: ");
        b bVar = this.f309716d;
        sb6.append(bVar.f309651d.f165638c);
        sb6.append(", texture:");
        sb6.append(bVar.f309648a);
        sb6.append(", pts:");
        sb6.append(this.f309717e);
        sb6.append(", startTime:");
        sb6.append(bVar.f309651d.f165636a);
        m2.j("MicroMsg.VLogScriptReader", sb6.toString(), null);
        if (!bVar.f309662o) {
            bVar.c();
        }
        bVar.d(0L);
        bVar.b(0L, false);
        return f0.f319900a;
    }
}
