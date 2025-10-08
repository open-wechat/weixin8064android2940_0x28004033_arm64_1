package pj0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import oh5.f0;

/* loaded from: classes7.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f327737d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f327738e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f327739f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(o oVar, d dVar, u uVar) {
        super(0);
        this.f327737d = oVar;
        this.f327738e = dVar;
        this.f327739f = uVar;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        d work;
        Object next;
        o oVar = this.f327737d;
        Iterator it = oVar.f327758f.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            work = this.f327738e;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((d) ((q) next).f327759a).d(), work.d())) {
                break;
            }
        }
        q qVar = (q) next;
        u status = this.f327739f;
        if (qVar != null) {
            oVar.f327758f.remove(qVar);
            for (p pVar : qVar.f327760b) {
                if (pVar != null) {
                    kotlin.jvm.internal.o.e(work, "null cannot be cast to non-null type T of com.tencent.mm.loader.loader.LoaderCore.callPrepareInUI.<no name provided>.onTaskStatusCallback.<no name provided>.invoke$lambda$2$lambda$1");
                    kotlin.jvm.internal.o.d(status);
                    pVar.a(work, status);
                }
            }
        }
        kotlin.jvm.internal.o.f(work, "$work");
        kotlin.jvm.internal.o.f(status, "$status");
        ah0.v.V(new j(oVar, work, status));
        if (f.f327736a[status.ordinal()] == 1) {
            m2.j("MicroMsg.Loader.DefaultTaskLoader", oVar.f() + "workStat wait", null);
        } else {
            oVar.c();
        }
        return f0.f319900a;
    }
}
