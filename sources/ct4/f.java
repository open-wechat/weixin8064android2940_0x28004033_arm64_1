package ct4;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import wk5.n0;

/* loaded from: classes7.dex */
public abstract class f extends t {

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f205963c = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f205964b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
        this.f205964b = oh5.h.a(a.f205947d);
    }

    public static /* synthetic */ void k(f fVar, ft4.b bVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleReturnAction");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        fVar.j(bVar, z16);
    }

    @Override // ct4.t
    public void c() {
        f(new d(this));
        b(new e(this));
    }

    @Override // ct4.t
    public void d() {
        ft4.b bVarL = l(h());
        if ((bVarL instanceof a0) || (bVarL instanceof v)) {
            j(bVarL, true);
            return;
        }
        String strI = i();
        if (!(!n0.K(strI))) {
            k(this, new w(bVarL), false, 2, null);
            return;
        }
        ConcurrentHashMap concurrentHashMap = f205963c;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) concurrentHashMap.get(strI);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
        }
        if (true ^ copyOnWriteArrayList.isEmpty()) {
            copyOnWriteArrayList.add(new WeakReference(this));
            concurrentHashMap.put(strI, copyOnWriteArrayList);
            i();
            hashCode();
            return;
        }
        copyOnWriteArrayList.add(new WeakReference(this));
        concurrentHashMap.put(strI, copyOnWriteArrayList);
        i();
        hashCode();
        k(this, new w(bVarL), false, 2, null);
    }

    public String i() {
        return "";
    }

    public final void j(ft4.b bVar, boolean z16) {
        i();
        hashCode();
        bVar.getClass();
        String strI = i();
        boolean z17 = bVar instanceof a0;
        r rVar = this.f206001a;
        if (z17) {
            if ((!n0.K(strI)) && !z16) {
                g(new b(this, bVar));
                return;
            }
            z data = ((a0) bVar).f205948b;
            kotlin.jvm.internal.o.g(data, "data");
            rVar.e(0, data);
            rVar.c();
            return;
        }
        if (!(bVar instanceof v)) {
            a(bVar);
            return;
        }
        if ((!n0.K(strI)) && !z16) {
            g(new c(this, bVar));
            return;
        }
        z data2 = ((v) bVar).f206002b;
        kotlin.jvm.internal.o.g(data2, "data");
        rVar.e(-1, data2);
        rVar.c();
    }

    public abstract ft4.b l(z zVar);
}
