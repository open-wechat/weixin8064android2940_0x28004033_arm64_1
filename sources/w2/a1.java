package w2;

import java.util.List;

/* loaded from: classes12.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final a1 f388464d = new a1();

    public a1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        List list = (List) it;
        Object obj = list.get(0);
        Integer num = obj != null ? (Integer) obj : null;
        kotlin.jvm.internal.o.d(num);
        int iIntValue = num.intValue();
        Object obj2 = list.get(1);
        Integer num2 = obj2 != null ? (Integer) obj2 : null;
        kotlin.jvm.internal.o.d(num2);
        return new m1(n1.a(iIntValue, num2.intValue()));
    }
}
