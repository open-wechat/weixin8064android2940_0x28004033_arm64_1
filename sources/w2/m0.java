package w2;

import java.util.List;

/* loaded from: classes12.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final m0 f388577d = new m0();

    public m0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        if (kotlin.jvm.internal.o.b(it, Boolean.FALSE)) {
            return new z1.e(z1.e.f441009d);
        }
        List list = (List) it;
        Object obj = list.get(0);
        Float f16 = obj != null ? (Float) obj : null;
        kotlin.jvm.internal.o.d(f16);
        float fFloatValue = f16.floatValue();
        Object obj2 = list.get(1);
        Float f17 = obj2 != null ? (Float) obj2 : null;
        kotlin.jvm.internal.o.d(f17);
        return new z1.e(z1.f.a(fFloatValue, f17.floatValue()));
    }
}
