package j2;

import android.view.KeyEvent;
import di5.l;
import k1.i;
import kotlin.jvm.internal.o;
import o2.g1;
import o2.z;
import q2.c1;
import q2.w;
import v1.q;
import v1.r;
import v1.t;
import y1.p;

/* loaded from: classes12.dex */
public final class d implements p2.b, p2.d, g1 {

    /* renamed from: d, reason: collision with root package name */
    public final l f276118d;

    /* renamed from: e, reason: collision with root package name */
    public final l f276119e;

    /* renamed from: f, reason: collision with root package name */
    public p f276120f;

    /* renamed from: g, reason: collision with root package name */
    public d f276121g;

    /* renamed from: h, reason: collision with root package name */
    public w f276122h;

    public d(l lVar, l lVar2) {
        this.f276118d = lVar;
        this.f276119e = lVar2;
    }

    @Override // p2.b
    public void N(p2.e scope) {
        i iVar;
        i iVar2;
        o.g(scope, "scope");
        p pVar = this.f276120f;
        if (pVar != null && (iVar2 = pVar.f428685t) != null) {
            iVar2.k(this);
        }
        p pVar2 = (p) scope.a(y1.w.f428689a);
        this.f276120f = pVar2;
        if (pVar2 != null && (iVar = pVar2.f428685t) != null) {
            iVar.b(this);
        }
        this.f276121g = (d) scope.a(f.f276124a);
    }

    public final boolean a(KeyEvent keyEvent) {
        o.g(keyEvent, "keyEvent");
        l lVar = this.f276118d;
        Boolean bool = lVar != null ? (Boolean) lVar.invoke(new b(keyEvent)) : null;
        if (o.b(bool, Boolean.TRUE)) {
            return bool.booleanValue();
        }
        d dVar = this.f276121g;
        if (dVar != null) {
            return dVar.a(keyEvent);
        }
        return false;
    }

    public final boolean b(KeyEvent keyEvent) {
        o.g(keyEvent, "keyEvent");
        d dVar = this.f276121g;
        Boolean boolValueOf = dVar != null ? Boolean.valueOf(dVar.b(keyEvent)) : null;
        if (o.b(boolValueOf, Boolean.TRUE)) {
            return boolValueOf.booleanValue();
        }
        l lVar = this.f276119e;
        if (lVar != null) {
            return ((Boolean) lVar.invoke(new b(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // p2.d
    public p2.f getKey() {
        return f.f276124a;
    }

    @Override // p2.d
    public Object getValue() {
        return this;
    }

    @Override // o2.g1
    public void h(z coordinates) {
        o.g(coordinates, "coordinates");
        this.f276122h = ((c1) coordinates).f332354h;
    }

    @Override // v1.t
    public boolean m(l predicate) {
        o.g(predicate, "predicate");
        return r.a(this, predicate);
    }

    @Override // v1.t
    public t p(t other) {
        o.g(other, "other");
        return q.a(this, other);
    }

    @Override // v1.t
    public Object w(Object obj, di5.p operation) {
        o.g(operation, "operation");
        return operation.invoke(this, obj);
    }

    @Override // v1.t
    public Object x(Object obj, di5.p operation) {
        o.g(operation, "operation");
        return operation.invoke(obj, this);
    }
}
