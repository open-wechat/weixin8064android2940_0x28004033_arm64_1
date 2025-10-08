package x61;

/* loaded from: classes8.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final q1 f420965d = new q1();

    public q1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = f0.f420933i.get();
        return ph5.c1.j(new oh5.l("bluetoothEnabled", m1.f420954d), new oh5.l("deviceOrientation", n1.f420956d), new oh5.l("locationEnabled", new o1(z16)), new oh5.l("wifiEnabled", new p1(z16)));
    }
}
