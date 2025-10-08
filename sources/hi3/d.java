package hi3;

import bv4.n0;
import com.tencent.maas.analytics.MJAssetInfoStatistics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l2;
import oh5.f0;

/* loaded from: classes6.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f261930d;

    public d(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new d((Continuation) obj2).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261930d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bv4.m mVarC = n0.c(zj0.n0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            this.f261930d = 1;
            obj = l2.f299782a.a(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        f0 f0Var = f0.f319900a;
        if (zBooleanValue && k.f261944b == null) {
            k.f261944b = new MJAssetInfoStatistics();
        }
        return f0Var;
    }
}
