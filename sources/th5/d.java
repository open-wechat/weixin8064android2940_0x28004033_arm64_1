package th5;

import di5.p;
import java.io.Serializable;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class d implements l, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final l f364634d;

    /* renamed from: e, reason: collision with root package name */
    public final i f364635e;

    public d(l left, i element) {
        o.g(left, "left");
        o.g(element, "element");
        this.f364634d = left;
        this.f364635e = element;
    }

    public boolean equals(Object obj) {
        boolean zB;
        if (this != obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            dVar.getClass();
            int i16 = 2;
            d dVar2 = dVar;
            int i17 = 2;
            while (true) {
                l lVar = dVar2.f364634d;
                dVar2 = lVar instanceof d ? (d) lVar : null;
                if (dVar2 == null) {
                    break;
                }
                i17++;
            }
            d dVar3 = this;
            while (true) {
                l lVar2 = dVar3.f364634d;
                dVar3 = lVar2 instanceof d ? (d) lVar2 : null;
                if (dVar3 == null) {
                    break;
                }
                i16++;
            }
            if (i17 != i16) {
                return false;
            }
            d dVar4 = this;
            while (true) {
                i iVar = dVar4.f364635e;
                if (!o.b(dVar.get(iVar.getKey()), iVar)) {
                    zB = false;
                    break;
                }
                l lVar3 = dVar4.f364634d;
                if (!(lVar3 instanceof d)) {
                    o.e(lVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    i iVar2 = (i) lVar3;
                    zB = o.b(dVar.get(iVar2.getKey()), iVar2);
                    break;
                }
                dVar4 = (d) lVar3;
            }
            if (!zB) {
                return false;
            }
        }
        return true;
    }

    @Override // th5.l
    public Object fold(Object obj, p operation) {
        o.g(operation, "operation");
        return operation.invoke(this.f364634d.fold(obj, operation), this.f364635e);
    }

    @Override // th5.l
    public i get(j key) {
        o.g(key, "key");
        d dVar = this;
        while (true) {
            i iVar = dVar.f364635e.get(key);
            if (iVar != null) {
                return iVar;
            }
            l lVar = dVar.f364634d;
            if (!(lVar instanceof d)) {
                return lVar.get(key);
            }
            dVar = (d) lVar;
        }
    }

    public int hashCode() {
        return this.f364634d.hashCode() + this.f364635e.hashCode();
    }

    @Override // th5.l
    public l minusKey(j key) {
        o.g(key, "key");
        i iVar = this.f364635e;
        i iVar2 = iVar.get(key);
        l lVar = this.f364634d;
        if (iVar2 != null) {
            return lVar;
        }
        l lVarMinusKey = lVar.minusKey(key);
        return lVarMinusKey == lVar ? this : lVarMinusKey == m.f364638d ? iVar : new d(lVarMinusKey, iVar);
    }

    @Override // th5.l
    public l plus(l lVar) {
        return g.a(this, lVar);
    }

    public String toString() {
        return "[" + ((String) fold("", c.f364633d)) + ']';
    }
}
