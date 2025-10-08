package wb;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public class k extends s implements Map {

    /* renamed from: p, reason: collision with root package name */
    public transient Object[] f390293p;

    @Override // wb.b, java.util.Map
    public void clear() {
        if (this.f390277d == 0) {
            return;
        }
        super.clear();
        Object[] objArr = this.f390305i;
        Object[] objArr2 = this.f390293p;
        int length = objArr.length;
        while (true) {
            int i16 = length - 1;
            if (length <= 0) {
                return;
            }
            objArr[i16] = null;
            objArr2[i16] = null;
            length = i16;
        }
    }

    @Override // wb.s, wb.b
    public Object clone() {
        k kVar = (k) super.clone();
        kVar.f390293p = (Object[]) this.f390293p.clone();
        return kVar;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Object obj2;
        Object[] objArr = this.f390305i;
        Object[] objArr2 = this.f390293p;
        Object obj3 = s.f390303n;
        if (obj != null) {
            int length = objArr2.length;
            while (true) {
                int i16 = length - 1;
                if (length <= 0) {
                    return false;
                }
                Object obj4 = objArr[i16];
                if (obj4 != null && obj4 != obj3 && (obj == (obj2 = objArr2[i16]) || obj.equals(obj2))) {
                    break;
                }
                length = i16;
            }
            return true;
        }
        int length2 = objArr2.length;
        while (true) {
            int i17 = length2 - 1;
            if (length2 <= 0) {
                return false;
            }
            Object obj5 = objArr[i17];
            if (obj5 != null && obj5 != obj3 && obj == objArr2[i17]) {
                return true;
            }
            length2 = i17;
        }
    }

    @Override // java.util.Map
    public Set entrySet() {
        return new f(this);
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (map.size() != this.f390277d) {
            return false;
        }
        Object[] objArr = this.f390305i;
        Object[] objArr2 = this.f390293p;
        int length = objArr.length;
        while (true) {
            int i16 = length - 1;
            boolean z16 = true;
            if (length <= 0) {
                return true;
            }
            Object obj2 = objArr[i16];
            if (obj2 != null && obj2 != s.f390303n) {
                Object obj3 = objArr2[i16];
                Object obj4 = map.get(obj2);
                if (obj4 != obj3 && (obj4 == null || !obj4.equals(obj3))) {
                    z16 = false;
                }
                if (!z16) {
                    return false;
                }
            }
            length = i16;
        }
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        int iS = s(obj);
        if (iS < 0) {
            return null;
        }
        return this.f390293p[iS];
    }

    @Override // java.util.Map
    public int hashCode() {
        Object[] objArr = this.f390305i;
        Object[] objArr2 = this.f390293p;
        int length = objArr.length;
        int iP = 0;
        while (true) {
            int i16 = length - 1;
            if (length <= 0) {
                return iP;
            }
            Object obj = objArr[i16];
            if (obj != null && obj != s.f390303n) {
                Object obj2 = objArr2[i16];
                iP += ((s) this.f390306m).p(obj) ^ (obj2 == null ? 0 : obj2.hashCode());
            }
            length = i16;
        }
    }

    @Override // wb.b
    public void k(int i16) {
        Object[] objArr = this.f390305i;
        int length = objArr.length;
        Object[] objArr2 = this.f390293p;
        this.f390305i = new Object[i16];
        this.f390293p = new Object[i16];
        while (true) {
            int i17 = length - 1;
            if (length <= 0) {
                return;
            }
            Object obj = objArr[i17];
            if (obj != null && obj != s.f390303n) {
                int iW = w(obj);
                if (iW < 0) {
                    x(this.f390305i[(-iW) - 1], obj);
                    throw null;
                }
                this.f390305i[iW] = obj;
                this.f390293p[iW] = objArr2[i17];
            }
            length = i17;
        }
    }

    @Override // java.util.Map
    public Set keySet() {
        return new g(this);
    }

    @Override // wb.s, wb.b
    public void l(int i16) {
        this.f390293p[i16] = null;
        super.l(i16);
    }

    @Override // wb.s, wb.b
    public int m(int i16) {
        int iM = super.m(i16);
        this.f390293p = new Object[iM];
        return iM;
    }

    @Override // wb.s
    /* renamed from: o */
    public s clone() {
        k kVar = (k) super.clone();
        kVar.f390293p = (Object[]) this.f390293p.clone();
        return kVar;
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        Object obj3;
        if (obj == null) {
            throw new NullPointerException("null keys not supported");
        }
        int iW = w(obj);
        boolean z16 = iW < 0;
        if (z16) {
            iW = (-iW) - 1;
            obj3 = this.f390293p[iW];
        } else {
            obj3 = null;
        }
        Object[] objArr = this.f390305i;
        Object obj4 = objArr[iW];
        objArr[iW] = obj;
        this.f390293p[iW] = obj2;
        if (!z16) {
            j(obj4 == null);
        }
        return obj3;
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        h(map.size());
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        int iS = s(obj);
        if (iS < 0) {
            return null;
        }
        Object obj2 = this.f390293p[iS];
        l(iS);
        return obj2;
    }

    @Override // java.util.Map
    public Collection values() {
        return new j(this);
    }
}
