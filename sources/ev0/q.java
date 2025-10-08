package ev0;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.e2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes11.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f224114d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f224115e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e2 f224116f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar, e2 e2Var, Continuation continuation) {
        super(2, continuation);
        this.f224115e = tVar;
        this.f224116f = e2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f224115e, this.f224116f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        boolean zBooleanValue;
        StringBuilder sb6;
        Object objF;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f224114d;
        e2 e2Var = this.f224116f;
        t tVar = this.f224115e;
        boolean z16 = true;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                v53.p pVar = new v53.p(10);
                m2.j("MicroMsg.NetSceneInit.dkInit", "tryBatchGetContact() called launch begin name:" + Thread.currentThread().getName(), null);
                n nVar = new n(tVar);
                o oVar = new o(tVar);
                p pVar2 = new p(tVar);
                this.f224114d = 1;
                objF = y0.f(new v53.o(pVar, nVar, oVar, pVar2, null), this);
                if (objF == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objF = obj;
            }
            zBooleanValue = ((Boolean) objF).booleanValue();
        } catch (Throwable th6) {
            th = th6;
            zBooleanValue = false;
        }
        try {
            StringBuilder sb7 = new StringBuilder("tryBatchGetContact() called launch end requestResult:");
            if (!zBooleanValue) {
                z16 = false;
            }
            sb7.append(z16);
            m2.j("MicroMsg.NetSceneInit.dkInit", sb7.toString(), null);
            sb6 = new StringBuilder("tryBatchGetContact() called finally end requestResult:");
        } catch (Throwable th7) {
            th = th7;
            try {
                m2.n("MicroMsg.NetSceneInit.dkInit", th, "tryBatchGetContact err", new Object[0]);
                sb6 = new StringBuilder("tryBatchGetContact() called finally end requestResult:");
                sb6.append(zBooleanValue);
                m2.j("MicroMsg.NetSceneInit.dkInit", sb6.toString(), null);
                g gVar = t.A;
                tVar.d(zBooleanValue);
                e2Var.close();
                return f0.f319900a;
            } catch (Throwable th8) {
                m2.j("MicroMsg.NetSceneInit.dkInit", "tryBatchGetContact() called finally end requestResult:" + zBooleanValue, null);
                g gVar2 = t.A;
                tVar.d(zBooleanValue);
                e2Var.close();
                throw th8;
            }
        }
        sb6.append(zBooleanValue);
        m2.j("MicroMsg.NetSceneInit.dkInit", sb6.toString(), null);
        g gVar3 = t.A;
        tVar.d(zBooleanValue);
        e2Var.close();
        return f0.f319900a;
    }
}
