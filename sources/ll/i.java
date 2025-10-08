package ll;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f298656d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i73.m f298657e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f298658f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(i73.m mVar, o oVar, Continuation continuation) {
        super(2, continuation);
        this.f298657e = mVar;
        this.f298658f = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        i iVar = new i(this.f298657e, this.f298658f, continuation);
        iVar.f298656d = obj;
        return iVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        i73.m mVar = this.f298657e;
        g73.a aVar2 = mVar.f268057f;
        o oVar = this.f298658f;
        if (aVar2 != null && mVar.f268058g > 0.0d) {
            ((HashMap) ((oh5.n) oVar.f298667o).getValue()).put(aVar2.toString(), new Float(mVar.f268058g));
        }
        Iterator it = ((HashSet) ((oh5.n) oVar.f298666n).getValue()).iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            i73.j jVar = (i73.j) ((zs4.c) next).get();
            if (jVar != null) {
                jVar.t3(mVar);
            } else {
                jVar = null;
            }
            if (jVar == null) {
                it.remove();
            }
        }
        return f0.f319900a;
    }
}
