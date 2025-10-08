package eo5;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Table;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.kc;
import oh5.f0;

/* loaded from: classes2.dex */
public final class e extends vh5.l implements di5.p {
    public e(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e eVar = new e((Continuation) obj2);
        f0 f0Var = f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            int iE = kc.e();
            p pVar = p.f222559a;
            ((Table) ((oh5.n) p.f222568j).getValue()).deleteObjects(ad0.c.f2473e.le(iE - p.f222560b));
        } catch (Exception unused) {
            p pVar2 = p.f222559a;
            m2.e("Finder.WCFinderWCDB", "cleanExpiredLocalBackupCache fail", null);
        }
        return f0.f319900a;
    }
}
