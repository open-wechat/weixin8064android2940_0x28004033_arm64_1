package hi3;

import com.tencent.maas.analytics.MJAssetInfoStatistics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.y0;
import oh5.f0;
import zk5.w;
import zk5.x0;

/* loaded from: classes6.dex */
public final class e extends vh5.l implements di5.l {
    public e(Continuation continuation) {
        super(1, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new e(continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        e eVar = new e((Continuation) obj);
        f0 f0Var = f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Finally extract failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            q2 q2Var = k.f261947e;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            k.f261947e = null;
            MJAssetInfoStatistics mJAssetInfoStatistics = k.f261944b;
            if (mJAssetInfoStatistics != null) {
                mJAssetInfoStatistics.b();
            }
            k.f261944b = null;
            q2 q2Var2 = k.f261946d;
            if (q2Var2 != null) {
                o2.a(q2Var2, null, 1, null);
            }
            k.f261946d = null;
            w wVar = k.f261945c;
            if (wVar != null) {
                x0.a(wVar, null, 1, null);
            }
            k.f261945c = null;
            y0.e(k.f261948f, null, 1, null);
            return f0.f319900a;
        } catch (Throwable th6) {
            q2 q2Var3 = k.f261946d;
            if (q2Var3 != null) {
                o2.a(q2Var3, null, 1, null);
            }
            k.f261946d = null;
            w wVar2 = k.f261945c;
            if (wVar2 != null) {
                x0.a(wVar2, null, 1, null);
            }
            k.f261945c = null;
            y0.e(k.f261948f, null, 1, null);
            throw th6;
        }
    }
}
