package sd5;

import di5.p;
import kotlin.jvm.internal.o;
import th5.i;
import th5.j;
import th5.l;

/* loaded from: classes12.dex */
public final class f implements i {

    /* renamed from: e, reason: collision with root package name */
    public static final j f354960e = new e();

    /* renamed from: d, reason: collision with root package name */
    public final boolean f354961d;

    public f(boolean z16) {
        this.f354961d = z16;
    }

    @Override // th5.l
    public Object fold(Object obj, p operation) {
        o.h(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // th5.l
    public i get(j key) {
        o.h(key, "key");
        return th5.h.a(this, key);
    }

    @Override // th5.i
    public j getKey() {
        return f354960e;
    }

    @Override // th5.l
    public l minusKey(j key) {
        o.h(key, "key");
        return th5.h.b(this, key);
    }

    @Override // th5.l
    public l plus(l context) {
        o.h(context, "context");
        return th5.g.a(this, context);
    }
}
