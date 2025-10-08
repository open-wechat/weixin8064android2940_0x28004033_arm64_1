package th5;

import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class a implements i {
    private final j key;

    public a(j key) {
        o.g(key, "key");
        this.key = key;
    }

    @Override // th5.l
    public <R> R fold(R r16, p operation) {
        o.g(operation, "operation");
        return (R) operation.invoke(r16, this);
    }

    @Override // th5.l
    public <E extends i> E get(j jVar) {
        return (E) h.a(this, jVar);
    }

    @Override // th5.i
    public j getKey() {
        return this.key;
    }

    @Override // th5.l
    public l minusKey(j jVar) {
        return h.b(this, jVar);
    }

    @Override // th5.l
    public l plus(l context) {
        o.g(context, "context");
        return g.a(this, context);
    }
}
