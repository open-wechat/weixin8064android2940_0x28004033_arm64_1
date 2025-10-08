package kotlinx.coroutines;

/* loaded from: classes12.dex */
public final class b4 implements th5.i, th5.j {

    /* renamed from: d, reason: collision with root package name */
    public static final b4 f292798d = new b4();

    @Override // th5.l
    public Object fold(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // th5.l
    public th5.i get(th5.j jVar) {
        return th5.h.a(this, jVar);
    }

    @Override // th5.i
    public th5.j getKey() {
        return this;
    }

    @Override // th5.l
    public th5.l minusKey(th5.j jVar) {
        return th5.h.b(this, jVar);
    }

    @Override // th5.l
    public th5.l plus(th5.l context) {
        kotlin.jvm.internal.o.g(context, "context");
        return th5.g.a(this, context);
    }
}
