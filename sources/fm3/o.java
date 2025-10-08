package fm3;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ v f231827d;

    /* renamed from: e */
    public final /* synthetic */ lm3.a f231828e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(v vVar, lm3.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f231827d = vVar;
        this.f231828e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f231827d, this.f231828e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o oVar = (o) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        oVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("do vibrate ");
        v vVar = this.f231827d;
        sb6.append(vVar.f231852b);
        m2.j("MicroMsg.RingtoneServiceHelper", sb6.toString(), null);
        sa4.b bVar = vVar.f231867q;
        if (bVar != null) {
            bVar.a(this.f231828e, new n(vVar));
        }
        sa4.b bVar2 = vVar.f231867q;
        if (bVar2 != null) {
            bVar2.b();
        }
        return f0.f319900a;
    }
}
