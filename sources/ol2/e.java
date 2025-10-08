package ol2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import yg.c1;

/* loaded from: classes11.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f320465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f320466e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Map map, Continuation continuation) {
        super(2, continuation);
        this.f320465d = fVar;
        this.f320466e = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f320465d, this.f320466e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e eVar = (e) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        c1 c1VarC;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        f fVar = this.f320465d;
        fVar.f320469c = true;
        try {
            ug.c cVar = fVar.f320470d;
            if (cVar != null && (c1VarC = cVar.c()) != null) {
                c1VarC.u(bh.g.class, new d(fVar, c1VarC, this.f320466e));
            }
        } catch (Exception e16) {
            m2.e("AvgPowerConsumeCollector", e16.toString(), null);
        }
        return f0.f319900a;
    }
}
