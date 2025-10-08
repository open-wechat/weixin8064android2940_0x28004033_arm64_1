package eo5;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Table;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.kc;
import oh5.f0;

/* loaded from: classes2.dex */
public final class d extends vh5.l implements di5.p {
    public d(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = new d((Continuation) obj2);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            int iE = kc.e();
            p pVar = p.f222559a;
            int i16 = iE - p.f222561c;
            m2.j("Finder.WCFinderWCDB", "cleanFindTabKaraInfo expireBeforeTime=" + i16, null);
            ((Table) ((oh5.n) p.f222570l).getValue()).deleteObjects(ad0.e.f2487e.le(i16));
        } catch (Exception unused) {
            p pVar2 = p.f222559a;
            m2.e("Finder.WCFinderWCDB", "cleanFindTabKaraInfo fail", null);
        }
        return f0.f319900a;
    }
}
