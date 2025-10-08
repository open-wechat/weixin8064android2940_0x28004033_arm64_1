package fm3;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ v f231824d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(v vVar, Continuation continuation) {
        super(2, continuation);
        this.f231824d = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f231824d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l lVar = (l) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        lVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v vVar = this.f231824d;
        if (vVar.f231867q != null) {
            m2.e("MicroMsg.RingtoneServiceHelper", "old vibrate has not release", null);
            sa4.b bVar = vVar.f231867q;
            if (bVar != null) {
                bVar.c();
            }
            vVar.f231867q = null;
        }
        vVar.f231867q = new sa4.b();
        m2.j("MicroMsg.RingtoneServiceHelper", "init vibrate player in do shake only " + vVar.f231867q, null);
        cm3.i iVar = vVar.f231852b;
        if (iVar != null) {
            lm3.a aVarI = iVar.i();
            m2.j("MicroMsg.RingtoneServiceHelper", "do shake only " + aVarI, null);
            sa4.b bVar2 = vVar.f231867q;
            if (bVar2 != null) {
                bVar2.a(aVarI, null);
            }
            sa4.b bVar3 = vVar.f231867q;
            if (bVar3 != null) {
                bVar3.b();
            }
            vVar.C = true;
        }
        return f0.f319900a;
    }
}
