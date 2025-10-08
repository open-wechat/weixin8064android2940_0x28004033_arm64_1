package e2;

/* loaded from: classes12.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final x0 f217997d = new x0();

    public x0() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g set = (g) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        kotlin.jvm.internal.o.g(set, "$this$set");
        if (!(set.f217829k == fFloatValue)) {
            set.f217829k = fFloatValue;
            set.f217834p = true;
            set.c();
        }
        return oh5.f0.f319900a;
    }
}
