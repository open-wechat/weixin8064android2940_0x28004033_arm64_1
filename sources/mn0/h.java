package mn0;

import android.graphics.Bitmap;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import rj.j;
import rj.l;

/* loaded from: classes10.dex */
public final class h extends a {

    /* renamed from: j */
    public static final ConcurrentHashMap f305940j;

    /* renamed from: f */
    public String f305941f;

    /* renamed from: g */
    public j f305942g;

    /* renamed from: h */
    public final rj.h f305943h;

    /* renamed from: i */
    public final rj.i f305944i;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f305940j = concurrentHashMap;
        concurrentHashMap.put(Bitmap.class, new b());
        concurrentHashMap.put(WeakReference.class, new c());
    }

    public h(int i16, rj.h hVar, Class cls) {
        this(i16, hVar, on0.a.f321069c, cls);
        v(cls);
    }

    @Override // on0.f, rj.j
    public Object i(Object obj) {
        j jVar;
        String str = (String) obj;
        Object objI = this.f321074b.i(str);
        if (objI == null && (jVar = this.f305942g) != null) {
            objI = ((on0.f) jVar).get(str);
        }
        on0.c cVar = this.f321075c;
        if (cVar != null) {
            on0.i iVar = (on0.i) cVar;
            on0.b bVar = (on0.b) iVar.f321080a.get(iVar.b(this.f305941f, str));
            if (bVar == null) {
                bVar = null;
            }
        }
        on0.a aVar = on0.a.f321069c;
        return objI;
    }

    @Override // on0.f, rj.j
    public void j(Object obj, Object obj2) {
        j jVar;
        String str = (String) obj;
        if (!t(obj2) || (jVar = this.f305942g) == null) {
            super.j(str, obj2);
        } else {
            ((on0.f) jVar).put(str, obj2);
        }
    }

    @Override // rj.j
    public Map l() {
        return this.f321074b.l();
    }

    @Override // on0.f
    public Object m() {
        return this.f305941f;
    }

    @Override // on0.f
    public j n() {
        return new l(this.f321076d, new d(this));
    }

    @Override // on0.f
    public on0.c o(on0.a aVar) {
        return nn0.g.a(aVar);
    }

    @Override // on0.f
    public void p() {
        super.p();
    }

    @Override // on0.f
    public Object q(Object obj, Object obj2) {
        return obj2;
    }

    @Override // on0.f
    public Object r(Object obj, Object obj2) {
        return new nn0.a((String) obj, this.f305941f, obj2, y(obj2), this.f305943h, this.f305944i);
    }

    @Override // on0.f
    public Object s(Object obj) {
        return obj;
    }

    public final boolean t(Object obj) {
        int i16;
        int iY = y(obj) * 2;
        nn0.g gVar = nn0.g.f312821c;
        on0.a aVar = this.f321073a;
        if (aVar == null || aVar.equals("")) {
            i16 = Integer.MAX_VALUE;
        } else if (nn0.g.f312822d.equals(aVar)) {
            i16 = ((nn0.e) nn0.g.b().f312823a).f312820c.f321070a;
        } else {
            nn0.g.b().getClass();
            i16 = ((nn0.e) ((nn0.f) nn0.g.b().f312824b.get(aVar.f321071b))).f312820c.f321070a;
        }
        return iY >= i16;
    }

    @Override // on0.f, rj.j
    /* renamed from: u */
    public Object get(String str) {
        j jVar;
        Object obj = this.f321074b.get(str);
        if (obj == null && (jVar = this.f305942g) != null) {
            obj = ((on0.f) jVar).get(str);
        }
        on0.c cVar = this.f321075c;
        if (cVar != null) {
            on0.i iVar = (on0.i) cVar;
        }
        on0.a aVar = on0.a.f321069c;
        return obj;
    }

    public final void v(Class cls) {
        on0.l lVar;
        this.f305941f = cls.getName();
        nn0.g gVar = nn0.g.f312821c;
        on0.a aVar = this.f321073a;
        if (aVar == null || aVar.equals("")) {
            lVar = null;
        } else if (nn0.g.f312822d.equals(aVar)) {
            lVar = ((nn0.e) nn0.g.b().f312823a).f312819b;
        } else {
            nn0.g.b().getClass();
            lVar = ((nn0.e) ((nn0.f) nn0.g.b().f312824b.get(aVar.f321071b))).f312819b;
        }
        this.f305942g = lVar;
    }

    @Override // rj.j
    public Collection values() {
        return this.f321074b.values();
    }

    @Override // on0.f, rj.j
    /* renamed from: w */
    public Object put(String str, Object obj) {
        j jVar;
        if (!t(obj) || (jVar = this.f305942g) == null) {
            return super.put(str, obj);
        }
        ((on0.f) jVar).put(str, obj);
        return null;
    }

    @Override // on0.f, rj.j
    /* renamed from: x */
    public Object remove(String str) {
        j jVar = this.f305942g;
        if (jVar != null) {
            ((on0.f) jVar).remove(str);
        }
        return super.remove(str);
    }

    public final int y(Object obj) {
        g gVar;
        return (obj == null || (gVar = (g) f305940j.get(obj.getClass())) == null) ? this.f321074b.g("", obj) : gVar.a(obj);
    }

    public h(int i16, Class cls) {
        this(i16, null, cls);
        v(cls);
    }

    public h(int i16, rj.h hVar, on0.a aVar, Class cls) {
        super(i16, hVar, aVar);
        this.f305941f = "";
        this.f305942g = null;
        this.f305943h = new e(this);
        this.f305944i = new f(this);
        v(cls);
    }
}
