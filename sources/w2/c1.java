package w2;

import java.util.List;

/* loaded from: classes12.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final c1 f388477d = new c1();

    public c1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        List list = (List) it;
        Object obj = list.get(0);
        Float f16 = obj != null ? (Float) obj : null;
        kotlin.jvm.internal.o.d(f16);
        float fFloatValue = f16.floatValue();
        Object obj2 = list.get(1);
        i3.v vVar = obj2 != null ? (i3.v) obj2 : null;
        kotlin.jvm.internal.o.d(vVar);
        return new i3.t(i3.u.d(vVar.f266519a, fFloatValue));
    }
}
