package on0;

import java.util.Set;

/* loaded from: classes10.dex */
public abstract class f implements rj.j {

    /* renamed from: a */
    public final a f321073a;

    /* renamed from: b */
    public rj.j f321074b;

    /* renamed from: c */
    public c f321075c;

    /* renamed from: d */
    public final int f321076d;

    /* renamed from: e */
    public final rj.h f321077e;

    public f(int i16) {
        this.f321074b = null;
        this.f321075c = null;
        this.f321077e = null;
        this.f321076d = i16;
        p();
    }

    @Override // rj.j
    public int a() {
        int iA = this.f321074b.a();
        c cVar = this.f321075c;
        if (cVar != null) {
            ((i) cVar).f321080a.a();
        }
        return iA;
    }

    @Override // rj.j
    public int b() {
        int iB = this.f321074b.b();
        c cVar = this.f321075c;
        if (cVar != null) {
            ((i) cVar).f321080a.b();
        }
        return iB;
    }

    @Override // rj.j
    public void c(int i16) {
        this.f321074b.c(i16);
    }

    @Override // rj.j
    public void clear() {
        this.f321074b.clear();
    }

    @Override // rj.j
    public int d() {
        int iD = this.f321074b.d();
        c cVar = this.f321075c;
        if (cVar != null) {
            ((i) cVar).f321080a.d();
        }
        return iD;
    }

    @Override // rj.j
    public void e(rj.g gVar) {
        this.f321074b.e(new e(this, gVar));
    }

    @Override // rj.j
    public int f() {
        int iF = this.f321074b.f();
        c cVar = this.f321075c;
        if (cVar != null) {
            ((i) cVar).f321080a.f();
        }
        return iF;
    }

    @Override // rj.j
    public int g(Object obj, Object obj2) {
        return this.f321074b.g(obj, q(obj, obj2));
    }

    @Override // rj.j
    public Object get(Object obj) {
        Object objS = s(this.f321074b.get(obj));
        c cVar = this.f321075c;
        if (cVar != null) {
            i iVar = (i) cVar;
        }
        return objS;
    }

    @Override // rj.j
    public int h() {
        int iH = this.f321074b.h();
        c cVar = this.f321075c;
        if (cVar != null) {
            ((i) cVar).f321080a.h();
        }
        return iH;
    }

    @Override // rj.j
    public Object i(Object obj) {
        Object objS = s(this.f321074b.i(obj));
        c cVar = this.f321075c;
        if (cVar != null) {
            i iVar = (i) cVar;
        }
        return objS;
    }

    @Override // rj.j
    public void j(Object obj, Object obj2) {
        this.f321074b.j(obj, q(obj, obj2));
        if (this.f321075c != null) {
            Object objM = m();
            c cVar = this.f321075c;
            Object objR = r(obj, obj2);
            i iVar = (i) cVar;
            iVar.getClass();
            a aVar = a.f321069c;
            Object objB = iVar.b(objM, obj);
            iVar.f321080a.j(objB, (b) objR);
        }
    }

    @Override // rj.j
    public boolean k(Object obj) {
        boolean zK = this.f321074b.k(obj);
        c cVar = this.f321075c;
        if (cVar != null) {
            i iVar = (i) cVar;
            iVar.f321080a.k(iVar.b(m(), obj));
        }
        return zK;
    }

    @Override // rj.j
    public Set keySet() {
        return this.f321074b.keySet();
    }

    public abstract Object m();

    public rj.j n() {
        return new rj.l(this.f321076d, new d(this));
    }

    public c o(a aVar) {
        return null;
    }

    public void p() {
        this.f321074b = n();
        this.f321075c = o(this.f321073a);
    }

    @Override // rj.j
    public Object put(Object obj, Object obj2) {
        Object objS = s(this.f321074b.put(obj, q(obj, obj2)));
        if (this.f321075c != null) {
            Object objM = m();
            c cVar = this.f321075c;
            Object objR = r(obj, obj2);
            i iVar = (i) cVar;
            iVar.getClass();
            a aVar = a.f321069c;
            Object objB = iVar.b(objM, obj);
        }
        return objS;
    }

    public abstract Object q(Object obj, Object obj2);

    public abstract Object r(Object obj, Object obj2);

    @Override // rj.j
    public Object remove(Object obj) {
        Object objS = s(this.f321074b.remove(obj));
        c cVar = this.f321075c;
        if (cVar != null) {
            i iVar = (i) cVar;
        }
        return objS;
    }

    public abstract Object s(Object obj);

    @Override // rj.j
    public int size() {
        int size = this.f321074b.size();
        c cVar = this.f321075c;
        if (cVar != null) {
            ((i) cVar).f321080a.size();
        }
        return size;
    }

    public f(int i16, rj.h hVar) {
        this.f321074b = null;
        this.f321075c = null;
        this.f321077e = null;
        this.f321077e = hVar;
        this.f321076d = i16;
        p();
    }

    public f(int i16, rj.h hVar, a aVar) {
        this.f321074b = null;
        this.f321075c = null;
        this.f321077e = null;
        this.f321077e = hVar;
        this.f321076d = i16;
        this.f321073a = aVar;
        p();
    }
}
