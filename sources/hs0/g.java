package hs0;

import di5.p;
import j1.u2;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class g extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f264668d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f264669e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(List list, u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f264668d = list;
        this.f264669e = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f264668d, this.f264669e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Throwable {
        g gVar = (g) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        gVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Iterator it = this.f264668d.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fC = m.c((String) it.next());
        while (it.hasNext()) {
            fC = Math.max(fC, m.c((String) it.next()));
        }
        this.f264669e.setValue(Float.valueOf(fC));
        return f0.f319900a;
    }
}
