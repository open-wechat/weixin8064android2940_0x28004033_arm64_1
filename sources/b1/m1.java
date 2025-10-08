package b1;

import java.util.List;

/* loaded from: classes6.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final m1 f10742d = new m1();

    public m1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return new r1(((Number) it.get(0)).intValue(), ((Number) it.get(1)).intValue());
    }
}
