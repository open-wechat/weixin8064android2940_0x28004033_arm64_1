package oi5;

import java.lang.reflect.Method;
import java.util.Arrays;

/* loaded from: classes14.dex */
public final class l0 extends n0 implements i {

    /* renamed from: d, reason: collision with root package name */
    public final Object f320122d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(Method unboxMethod, Object obj) {
        super(unboxMethod, ph5.p0.f327427d, null);
        kotlin.jvm.internal.o.g(unboxMethod, "unboxMethod");
        this.f320122d = obj;
    }

    @Override // oi5.k
    public Object call(Object[] args) {
        kotlin.jvm.internal.o.g(args, "args");
        j.a(this, args);
        return this.f320124a.invoke(this.f320122d, Arrays.copyOf(args, args.length));
    }
}
