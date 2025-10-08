package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public abstract class j {
    public static final Object a(String str, di5.l lVar, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        lVar.invoke(new f(nVar, str, System.currentTimeMillis()));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public static final Object b(String str, di5.l lVar, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        lVar.invoke(new h(nVar, str, System.currentTimeMillis()));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }
}
