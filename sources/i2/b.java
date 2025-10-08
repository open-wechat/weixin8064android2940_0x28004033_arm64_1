package i2;

import di5.l;
import di5.p;
import kotlin.jvm.internal.o;
import p2.d;
import p2.e;
import p2.f;
import v1.q;
import v1.r;
import v1.t;

/* loaded from: classes12.dex */
public class b implements p2.b, d {

    /* renamed from: d, reason: collision with root package name */
    public final l f266277d;

    /* renamed from: e, reason: collision with root package name */
    public final l f266278e;

    /* renamed from: f, reason: collision with root package name */
    public final f f266279f;

    /* renamed from: g, reason: collision with root package name */
    public b f266280g;

    public b(l lVar, l lVar2, f key) {
        o.g(key, "key");
        this.f266277d = lVar;
        this.f266278e = lVar2;
        this.f266279f = key;
    }

    @Override // p2.b
    public void N(e scope) {
        o.g(scope, "scope");
        this.f266280g = (b) scope.a(this.f266279f);
    }

    public final boolean a(a aVar) {
        l lVar = this.f266277d;
        if (lVar != null && ((Boolean) lVar.invoke(aVar)).booleanValue()) {
            return true;
        }
        b bVar = this.f266280g;
        if (bVar != null) {
            return bVar.a(aVar);
        }
        return false;
    }

    public final boolean b(a aVar) {
        b bVar = this.f266280g;
        if (bVar != null && bVar.b(aVar)) {
            return true;
        }
        l lVar = this.f266278e;
        if (lVar != null) {
            return ((Boolean) lVar.invoke(aVar)).booleanValue();
        }
        return false;
    }

    @Override // p2.d
    public f getKey() {
        return this.f266279f;
    }

    @Override // p2.d
    public Object getValue() {
        return this;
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
    public Object w(Object obj, p operation) {
        o.g(operation, "operation");
        return operation.invoke(this, obj);
    }

    @Override // v1.t
    public Object x(Object obj, p operation) {
        o.g(operation, "operation");
        return operation.invoke(obj, this);
    }
}
