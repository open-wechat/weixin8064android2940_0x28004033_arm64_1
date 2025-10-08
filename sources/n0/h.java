package n0;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes11.dex */
public class h implements Iterable {

    /* renamed from: d, reason: collision with root package name */
    public d f307897d;

    /* renamed from: e, reason: collision with root package name */
    public d f307898e;

    /* renamed from: f, reason: collision with root package name */
    public final WeakHashMap f307899f = new WeakHashMap();

    /* renamed from: g, reason: collision with root package name */
    public int f307900g = 0;

    public d d(Object obj) {
        d dVar = this.f307897d;
        while (dVar != null && !dVar.f307888d.equals(obj)) {
            dVar = dVar.f307890f;
        }
        return dVar;
    }

    public Object e(Object obj, Object obj2) {
        d dVarD = d(obj);
        if (dVarD != null) {
            return dVarD.f307889e;
        }
        d dVar = new d(obj, obj2);
        this.f307900g++;
        d dVar2 = this.f307898e;
        if (dVar2 == null) {
            this.f307897d = dVar;
            this.f307898e = dVar;
            return null;
        }
        dVar2.f307890f = dVar;
        dVar.f307891g = dVar2;
        this.f307898e = dVar;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
    
        if (((n0.f) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof n0.h
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            n0.h r7 = (n0.h) r7
            int r1 = r6.f307900g
            int r3 = r7.f307900g
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L1b:
            r3 = r1
            n0.f r3 = (n0.f) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            r4 = r7
            n0.f r4 = (n0.f) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L44
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L3b
            if (r4 != 0) goto L43
        L3b:
            if (r3 == 0) goto L1b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L53
            n0.f r7 = (n0.f) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L53
            goto L54
        L53:
            r0 = r2
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.h.equals(java.lang.Object):boolean");
    }

    public Object g(Object obj) {
        d dVarD = d(obj);
        if (dVarD == null) {
            return null;
        }
        this.f307900g--;
        WeakHashMap weakHashMap = this.f307899f;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((g) it.next()).a(dVarD);
            }
        }
        d dVar = dVarD.f307891g;
        if (dVar != null) {
            dVar.f307890f = dVarD.f307890f;
        } else {
            this.f307897d = dVarD.f307890f;
        }
        d dVar2 = dVarD.f307890f;
        if (dVar2 != null) {
            dVar2.f307891g = dVar;
        } else {
            this.f307898e = dVar;
        }
        dVarD.f307890f = null;
        dVarD.f307891g = null;
        return dVarD.f307889e;
    }

    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            f fVar = (f) it;
            if (!fVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) fVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        b bVar = new b(this.f307897d, this.f307898e);
        this.f307899f.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            f fVar = (f) it;
            if (!fVar.hasNext()) {
                sb6.append("]");
                return sb6.toString();
            }
            sb6.append(((Map.Entry) fVar.next()).toString());
            if (fVar.hasNext()) {
                sb6.append(", ");
            }
        }
    }
}
