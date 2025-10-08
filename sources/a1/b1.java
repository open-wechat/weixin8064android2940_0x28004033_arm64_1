package a1;

import java.util.List;

/* loaded from: classes12.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final b1 f129d = new b1();

    public b1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return new f1(((Number) it.get(0)).intValue(), ((Number) it.get(1)).intValue());
    }
}
