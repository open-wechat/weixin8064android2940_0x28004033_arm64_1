package oi5;

import java.lang.reflect.Field;

/* loaded from: classes14.dex */
public final class p extends u implements i {

    /* renamed from: e, reason: collision with root package name */
    public final Object f320128e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Field field, Object obj) {
        super(field, false, null);
        kotlin.jvm.internal.o.g(field, "field");
        this.f320128e = obj;
    }

    @Override // oi5.u, oi5.k
    public Object call(Object[] args) {
        kotlin.jvm.internal.o.g(args, "args");
        j.a(this, args);
        return ((Field) this.f320117a).get(this.f320128e);
    }
}
