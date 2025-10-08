package f1;

/* loaded from: classes12.dex */
public final class s4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public static final s4 f225305d = new s4();

    public s4() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s1.c0 listSaver = (s1.c0) obj;
        u4 it = (u4) obj2;
        kotlin.jvm.internal.o.g(listSaver, "$this$listSaver");
        kotlin.jvm.internal.o.g(it, "it");
        Object[] objArr = new Object[2];
        objArr[0] = Float.valueOf(it.a());
        objArr[1] = Boolean.valueOf(((x0.y1) ((j1.p4) it.f225326e).getValue()) == x0.y1.Vertical);
        return ph5.c0.i(objArr);
    }
}
