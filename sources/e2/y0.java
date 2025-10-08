package e2;

/* loaded from: classes12.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final y0 f218001d = new y0();

    public y0() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g set = (g) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        kotlin.jvm.internal.o.g(set, "$this$set");
        if (!(set.f217830l == fFloatValue)) {
            set.f217830l = fFloatValue;
            set.f217834p = true;
            set.c();
        }
        return oh5.f0.f319900a;
    }
}
