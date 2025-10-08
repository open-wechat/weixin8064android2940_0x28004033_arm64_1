package kotlinx.coroutines;

/* loaded from: classes12.dex */
public abstract class o0 extends th5.a implements th5.f {

    /* renamed from: d */
    public static final n0 f293209d = new n0(null);

    public o0() {
        super(th5.e.f364636d);
    }

    @Override // th5.a, th5.l
    public th5.i get(th5.j key) {
        kotlin.jvm.internal.o.g(key, "key");
        if (key instanceof th5.b) {
            th5.b bVar = (th5.b) key;
            th5.j key2 = getKey();
            kotlin.jvm.internal.o.g(key2, "key");
            if (key2 == bVar || bVar.f364632e == key2) {
                th5.i iVar = (th5.i) bVar.f364631d.invoke(this);
                if (iVar instanceof th5.i) {
                    return iVar;
                }
            }
        } else if (th5.e.f364636d == key) {
            return this;
        }
        return null;
    }

    @Override // th5.a, th5.l
    public th5.l minusKey(th5.j key) {
        kotlin.jvm.internal.o.g(key, "key");
        boolean z16 = key instanceof th5.b;
        th5.m mVar = th5.m.f364638d;
        if (z16) {
            th5.b bVar = (th5.b) key;
            th5.j key2 = getKey();
            kotlin.jvm.internal.o.g(key2, "key");
            if ((key2 == bVar || bVar.f364632e == key2) && ((th5.i) bVar.f364631d.invoke(this)) != null) {
                return mVar;
            }
        } else if (th5.e.f364636d == key) {
            return mVar;
        }
        return this;
    }

    public abstract void t(th5.l lVar, Runnable runnable);

    public String toString() {
        return getClass().getSimpleName() + '@' + b1.a(this);
    }

    public void u(th5.l lVar, Runnable runnable) {
        t(lVar, runnable);
    }

    public boolean v(th5.l lVar) {
        return !(this instanceof z3);
    }

    public o0 y(int i16) {
        kotlinx.coroutines.internal.l.a(i16);
        return new kotlinx.coroutines.internal.k(this, i16);
    }
}
