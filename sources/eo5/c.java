package eo5;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.kc;
import oh5.f0;

/* loaded from: classes2.dex */
public final class c extends vh5.l implements di5.p {
    public c(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c cVar = new c((Continuation) obj2);
        f0 f0Var = f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            p.f222559a.e().deleteObjects(ad0.d.f2480g.le(kc.e()));
        } catch (Exception unused) {
            p pVar = p.f222559a;
            m2.e("Finder.WCFinderWCDB", "cleanExpiredLocalBackupCache fail", null);
        }
        return f0.f319900a;
    }
}
