package ol2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import yg.c1;

/* loaded from: classes11.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f320501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f320502e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, Map map, Continuation continuation) {
        super(2, continuation);
        this.f320501d = oVar;
        this.f320502e = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f320501d, this.f320502e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n nVar = (n) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        nVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        c1 c1VarC;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        o oVar = this.f320501d;
        oVar.f320505c = true;
        try {
            ug.c cVar = oVar.f320506d;
            if (cVar != null && (c1VarC = cVar.c()) != null) {
                c1VarC.u(bh.g.class, new m(oVar, this.f320502e, c1VarC));
            }
        } catch (Exception e16) {
            m2.e("PowerConsumptionEasyCollector", e16.toString(), null);
        }
        return f0.f319900a;
    }
}
