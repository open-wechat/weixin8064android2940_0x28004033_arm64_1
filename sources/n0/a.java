package n0;

import java.util.HashMap;

/* loaded from: classes11.dex */
public class a extends h {

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f307887h = new HashMap();

    @Override // n0.h
    public d d(Object obj) {
        return (d) this.f307887h.get(obj);
    }

    @Override // n0.h
    public Object e(Object obj, Object obj2) {
        d dVarD = d(obj);
        if (dVarD != null) {
            return dVarD.f307889e;
        }
        HashMap map = this.f307887h;
        d dVar = new d(obj, obj2);
        this.f307900g++;
        d dVar2 = this.f307898e;
        if (dVar2 == null) {
            this.f307897d = dVar;
            this.f307898e = dVar;
        } else {
            dVar2.f307890f = dVar;
            dVar.f307891g = dVar2;
            this.f307898e = dVar;
        }
        map.put(obj, dVar);
        return null;
    }

    @Override // n0.h
    public Object g(Object obj) {
        Object objG = super.g(obj);
        this.f307887h.remove(obj);
        return objG;
    }
}
