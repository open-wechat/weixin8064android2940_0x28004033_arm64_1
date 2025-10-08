package w2;

import java.util.List;

/* loaded from: classes10.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final w0 f388615d = new w0();

    public w0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        List list = (List) it;
        return new h3.m(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
    }
}
