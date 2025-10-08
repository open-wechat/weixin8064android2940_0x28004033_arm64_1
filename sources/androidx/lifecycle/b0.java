package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class b0 extends o {

    /* renamed from: d */
    public final WeakReference f7281d;

    /* renamed from: b */
    public final n0.a f7279b = new n0.a();

    /* renamed from: e */
    public int f7282e = 0;

    /* renamed from: f */
    public boolean f7283f = false;

    /* renamed from: g */
    public boolean f7284g = false;

    /* renamed from: h */
    public final ArrayList f7285h = new ArrayList();

    /* renamed from: c */
    public n f7280c = n.INITIALIZED;

    /* renamed from: i */
    public final boolean f7286i = true;

    public b0(y yVar) {
        this.f7281d = new WeakReference(yVar);
    }

    @Override // androidx.lifecycle.o
    public void a(x xVar) {
        y yVar;
        e("addObserver");
        n nVar = this.f7280c;
        n nVar2 = n.DESTROYED;
        if (nVar != nVar2) {
            nVar2 = n.INITIALIZED;
        }
        a0 a0Var = new a0(xVar, nVar2);
        n0.a aVar = this.f7279b;
        if (((a0) aVar.e(xVar, a0Var)) == null && (yVar = (y) this.f7281d.get()) != null) {
            boolean z16 = this.f7282e != 0 || this.f7283f;
            n nVarD = d(xVar);
            this.f7282e++;
            while (a0Var.f7273a.compareTo(nVarD) < 0 && aVar.f307887h.containsKey(xVar)) {
                n nVar3 = a0Var.f7273a;
                ArrayList arrayList = this.f7285h;
                arrayList.add(nVar3);
                int i16 = l.f7309a[a0Var.f7273a.ordinal()];
                m mVar = i16 != 1 ? i16 != 2 ? i16 != 5 ? null : m.ON_CREATE : m.ON_RESUME : m.ON_START;
                if (mVar == null) {
                    throw new IllegalStateException("no event up from " + a0Var.f7273a);
                }
                a0Var.a(yVar, mVar);
                arrayList.remove(arrayList.size() - 1);
                nVarD = d(xVar);
            }
            if (!z16) {
                j();
            }
            this.f7282e--;
        }
    }

    @Override // androidx.lifecycle.o
    public n b() {
        return this.f7280c;
    }

    @Override // androidx.lifecycle.o
    public void c(x xVar) {
        e("removeObserver");
        this.f7279b.g(xVar);
    }

    public final n d(x xVar) {
        n0.a aVar = this.f7279b;
        n0.d dVar = aVar.f307887h.containsKey(xVar) ? ((n0.d) aVar.f307887h.get(xVar)).f307891g : null;
        n nVar = dVar != null ? ((a0) dVar.f307889e).f7273a : null;
        ArrayList arrayList = this.f7285h;
        n nVar2 = arrayList.isEmpty() ? null : (n) arrayList.get(arrayList.size() - 1);
        n nVar3 = this.f7280c;
        if (nVar == null || nVar.compareTo(nVar3) >= 0) {
            nVar = nVar3;
        }
        return (nVar2 == null || nVar2.compareTo(nVar) >= 0) ? nVar : nVar2;
    }

    public final void e(String str) {
        if (this.f7286i) {
            ((m0.d) m0.b.a().f301584a).getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            throw new IllegalStateException("Method " + str + " must be called on the main thread");
        }
    }

    public void f(m mVar) {
        e("handleLifecycleEvent");
        h(mVar.h());
    }

    public void g(n nVar) {
        e("markState");
        i(nVar);
    }

    public final void h(n nVar) {
        if (this.f7280c == nVar) {
            return;
        }
        this.f7280c = nVar;
        if (this.f7283f || this.f7282e != 0) {
            this.f7284g = true;
            return;
        }
        this.f7283f = true;
        j();
        this.f7283f = false;
    }

    public void i(n nVar) {
        e("setCurrentState");
        h(nVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j() {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.b0.j():void");
    }
}
