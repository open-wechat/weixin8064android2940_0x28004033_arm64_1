package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes12.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f293143a = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_next");

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f293144b = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_prev");
    private volatile /* synthetic */ Object _next = null;
    private volatile /* synthetic */ Object _prev;

    public g(g gVar) {
        this._prev = gVar;
    }

    public static final Object a(g gVar) {
        return gVar._next;
    }

    public abstract boolean b();

    public final boolean c() {
        Object obj = this._next;
        return (obj == f.f293141a ? null : (g) obj) == null;
    }

    public final void d() {
        while (true) {
            g gVar = (g) this._prev;
            while (gVar != null && gVar.b()) {
                gVar = (g) gVar._prev;
            }
            Object obj = this._next;
            l0 l0Var = f.f293141a;
            g gVar2 = obj == l0Var ? null : (g) obj;
            kotlin.jvm.internal.o.d(gVar2);
            while (gVar2.b()) {
                Object obj2 = gVar2._next;
                gVar2 = obj2 == l0Var ? null : (g) obj2;
                kotlin.jvm.internal.o.d(gVar2);
            }
            gVar2._prev = gVar;
            if (gVar != null) {
                gVar._next = gVar2;
            }
            if (!gVar2.b() && (gVar == null || !gVar.b())) {
                return;
            }
        }
    }
}
