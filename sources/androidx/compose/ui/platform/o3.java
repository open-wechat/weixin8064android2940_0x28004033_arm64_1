package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public final class o3 implements v1.v {

    /* renamed from: d, reason: collision with root package name */
    public final j1.u2 f6363d = j1.r4.c(Float.valueOf(1.0f), null, 2, null);

    @Override // th5.l
    public Object fold(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // th5.l
    public th5.i get(th5.j key) {
        kotlin.jvm.internal.o.g(key, "key");
        return th5.h.a(this, key);
    }

    @Override // th5.i
    public th5.j getKey() {
        return v1.u.f377780d;
    }

    @Override // th5.l
    public th5.l minusKey(th5.j key) {
        kotlin.jvm.internal.o.g(key, "key");
        return th5.h.b(this, key);
    }

    @Override // th5.l
    public th5.l plus(th5.l context) {
        kotlin.jvm.internal.o.g(context, "context");
        return th5.g.a(this, context);
    }
}
