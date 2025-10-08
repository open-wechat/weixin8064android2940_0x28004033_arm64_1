package gt0;

import java.util.List;

/* loaded from: classes7.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final a0 f255640d = new a0();

    public a0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Object obj2 = it.get(0);
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.Int");
        return new d0(((Integer) obj2).intValue());
    }
}
